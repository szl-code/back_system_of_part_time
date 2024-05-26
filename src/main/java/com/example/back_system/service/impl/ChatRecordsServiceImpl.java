package com.example.back_system.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.controller.WebSocketServer;
import com.example.back_system.dao.ChatListDao;
import com.example.back_system.dao.ChatRecordsDao;
import com.example.back_system.entity.ChatListEntity;
import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.ChatRecordsService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("chatRecordsService")
public class ChatRecordsServiceImpl extends ServiceImpl<ChatRecordsDao, ChatRecordsEntity> implements ChatRecordsService {

    @Resource
    private ChatRecordsDao chatRecordsDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, ChatRecordsEntity chatRecords) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<ChatRecordsEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<ChatRecordsEntity> chatRecordPage = chatRecordsDao.selectPage(page, new QueryWrapper<>(chatRecords));
            return new ApiResponse<>(200, "查询成功", chatRecordPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(ChatRecordsEntity chatRecords) {
        try {
            List<ChatRecordsEntity> chatRecordsList = chatRecordsDao.selectList(new QueryWrapper<>(chatRecords));
            return new ApiResponse<>(200, "查询成功", chatRecordsList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable recordId) {
        try {
            ChatRecordsEntity chatRecord = chatRecordsDao.selectById(recordId);
            return new ApiResponse<>(200, "查询成功", chatRecord);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(ChatRecordsEntity record) {
        // 生成ID
        record.setRecordId(snowflakeIdGenerator.generateId());
        try {
            chatRecordsDao.insert(record);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(ChatRecordsEntity record) {
        try {
            chatRecordsDao.updateById(record);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(List<String> ids) {
        ChatRecordsEntity record = new ChatRecordsEntity();
        record.setDelFlag("1");
        for (String id : ids) {
            record.setRecordId(id);
            try {
                chatRecordsDao.updateById(record);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids) {
        ChatRecordsEntity record = new ChatRecordsEntity();
        record.setDelFlag("0");
        for (String id : ids) {
            record.setRecordId(id);
            try {
                chatRecordsDao.updateById(record);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，还原未全部完成");
            }
        }
        return new ApiResponse<>(200, "还原成功");
    }

    @Override
    public ApiResponse<?> deleteCompletely(List<String> ids) {
        for (String id : ids) {
            try {
                chatRecordsDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }

    @Resource
    private ChatListDao chatListDao;

    @Override
    public ApiResponse<?> sendMessage(ChatRecordsEntity record) {
        String senderId = UserInformationUtil.userInformation().getUser().getUserId();
        record.setRecordId(snowflakeIdGenerator.generateId());
        record.setSenderId(senderId);
        record.setDelFlag("0");
        String receiverId = record.getReceiverId();
        // 判断是否为第一次聊天
        ChatListEntity myChat = chatListDao.selectOne(new LambdaQueryWrapper<ChatListEntity>()
                .eq(ChatListEntity::getMyId, senderId)
                .eq(ChatListEntity::getOppositeId, receiverId));
        ChatListEntity oppositeChat = chatListDao.selectOne(new LambdaQueryWrapper<ChatListEntity>()
                .eq(ChatListEntity::getMyId, receiverId)
                .eq(ChatListEntity::getOppositeId, senderId));
        try {
            // 聊天列表不存在，新增记录
            // 新增自己的
            if (myChat == null) {
                myChat = new ChatListEntity();
                myChat.setUnread(0);
                myChat.setId(snowflakeIdGenerator.generateId());
                myChat.setMyId(senderId);
                myChat.setOppositeId(receiverId);
                chatListDao.insert(myChat);
            } else {
                // 自己的聊天列表已被删除，恢复
                if ("1".equals(myChat.getDelFlag())) {
                    myChat.setDelFlag("0");
                    chatListDao.updateById(myChat);
                }
            }
            // 新增对方的
            if(oppositeChat == null) {
                oppositeChat = new ChatListEntity();
                oppositeChat.setUnread(0);
                oppositeChat.setId(snowflakeIdGenerator.generateId());
                oppositeChat.setMyId(receiverId);
                oppositeChat.setOppositeId(senderId);
                chatListDao.insert(oppositeChat);
            } else {
                // 对方的聊天列表已被删除，恢复
                if ("1".equals(oppositeChat.getDelFlag())) {
                    oppositeChat.setDelFlag("0");
                    chatListDao.updateById(oppositeChat);
                }
            }
            // 插入聊天记录
            chatRecordsDao.insert(record);
            // 推送消息
            WebSocketServer.sendInfo(JSON.toJSONString(record), receiverId);
            // 增加未读消息数量
            ChatListEntity chatListOpposite = chatListDao.selectOne(new LambdaQueryWrapper<ChatListEntity>()
                    .eq(ChatListEntity::getMyId, receiverId)
                    .eq(ChatListEntity::getOppositeId, senderId));
            chatListOpposite.setUnread(chatListOpposite.getUnread() + 1);
            chatListDao.updateById(chatListOpposite);
            return new ApiResponse<>(200, "发送成功", record);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "发送失败");
        }
    }

    @Override
    public ApiResponse<?> getMessageWithAnotherUser(String oppositeId) {
        String senderId = UserInformationUtil.userInformation().getUser().getUserId();
        try {
            List<ChatRecordsEntity> recordList = chatRecordsDao.selectList(new QueryWrapper<ChatRecordsEntity>()
                    .eq("del_flag", "0")
                    .eq("sender_id", senderId)
                    .eq("receiver_id", oppositeId)
                    .or()
                    .eq("del_flag", "0")
                    .eq("sender_id", oppositeId)
                    .eq("receiver_id", senderId)
                    .orderByAsc("create_time")
            );
            return new ApiResponse<>(200, "查询成功", recordList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

}
