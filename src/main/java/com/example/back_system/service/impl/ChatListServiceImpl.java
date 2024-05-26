package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.ChatListDao;
import com.example.back_system.dao.ChatRecordsDao;
import com.example.back_system.entity.ChatListEntity;
import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.ChatListDTO;
import com.example.back_system.service.ChatListService;
import com.example.back_system.utils.ImageUtil;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("chatListService")
public class ChatListServiceImpl extends ServiceImpl<ChatListDao, ChatListEntity> implements ChatListService {

    @Resource
    private ChatListDao chatListDao;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, String id, String delFlag) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        if("null".equals(delFlag)) {
            delFlag = null;
        }
        if("null".equals(id)) {
            id = null;
        }
        Page<ChatListEntity> page = new Page<>(pageNum, pageSize);
        try {
            String finalId = id;
            Page<ChatListEntity> chatListPage = chatListDao.selectPage(page, new QueryWrapper<ChatListEntity>()
                    .eq(delFlag!=null, "del_flag", delFlag)
                    .and(finalId !=null,wrapper -> wrapper.eq("id", finalId).or()
                            .eq("my_id", finalId).or()
                            .eq("opposite_id", finalId))
            );
            return new ApiResponse<>(200, "查询成功", chatListPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Override
    public ApiResponse<?> getListById(Serializable id) {
        try {
            List<ChatListEntity> chatList = chatListDao.selectList(new QueryWrapper<ChatListEntity>()
                    .eq("id", id).or().eq("my_id", id).or().eq("opposite_id", id)
            );
            return new ApiResponse<>(200, "查询成功", chatList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(List<String> ids) {
        ChatListEntity list = new ChatListEntity();
        list.setDelFlag("1");
        for (String id : ids) {
            list.setId(id);
            try {
                chatListDao.updateById(list);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids) {
        ChatListEntity list = new ChatListEntity();
        list.setDelFlag("0");
        for (String id : ids) {
            list.setId(id);
            try {
                chatListDao.updateById(list);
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
                chatListDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }

    @Resource
    private ChatRecordsDao chatRecordsDao;

    @Override
    public ApiResponse<?> getMyChatList() {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        try {
            List<ChatListDTO> chatList = chatListDao.selectJoinList(ChatListDTO.class, new MPJLambdaWrapper<ChatListEntity>()
                    .selectAll(ChatListEntity.class)
                    .selectAs(UserEntity::getAvatar, ChatListDTO::getOppositeAvatar)
                    .selectAs(UserEntity::getNickname, ChatListDTO::getOppositeNickname)
                    .leftJoin(UserEntity.class, UserEntity::getUserId, ChatListEntity::getOppositeId)
                    .eq(ChatListEntity::getMyId, userId)
                    .eq(ChatListEntity::getDelFlag, "0"));
            for (ChatListDTO dto : chatList) {
                dto.setOppositeAvatar(ImageUtil.imagePathAccessible(dto.getOppositeAvatar(), "user"));
                // 查询聊天的最近一条消息
                ChatRecordsEntity record = chatRecordsDao.selectOne(new QueryWrapper<ChatRecordsEntity>()
                        .eq("sender_id", userId)
                        .eq("receiver_id", dto.getOppositeId())
                        .or()
                        .eq("sender_id", dto.getOppositeId())
                        .eq("receiver_id", userId)
                        .orderByDesc("create_time")
                        .last("limit 1")
                );
                if (ObjectUtils.isEmpty(record)) {
                    record = new ChatRecordsEntity();
                    record.setContent("");
                    record.setCreateTime(null);
                }
                dto.setLatestMessage(record.getContent());
                dto.setTime(record.getCreateTime());
            }
            return new ApiResponse<>(200, "聊天列表获取成功", chatList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "聊天列表获取失败");
        }
    }

    @Override
    public ApiResponse<?> resetUnread(String oppositeId) {
        try {
            String myId = UserInformationUtil.userInformation().getUser().getUserId();
            chatListDao.update(null, new LambdaUpdateWrapper<ChatListEntity>()
                    .set(ChatListEntity::getUnread, 0)
                    .eq(ChatListEntity::getOppositeId, oppositeId)
                    .eq(ChatListEntity::getMyId, myId)
            );
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "修改失败");
        }
    }
}
