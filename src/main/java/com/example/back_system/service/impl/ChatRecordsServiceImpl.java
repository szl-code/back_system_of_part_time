package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.ChatRecordsDao;
import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.ChatRecordsDTO;
import com.example.back_system.service.ChatRecordsService;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("chatRecordsService")
public class ChatRecordsServiceImpl extends ServiceImpl<ChatRecordsDao, ChatRecordsEntity> implements ChatRecordsService {

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private ChatRecordsDao chatRecordsDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(ChatRecordsDTO chatRecordsDTO) {
        ChatRecordsEntity map = modelMapper.map(chatRecordsDTO, ChatRecordsEntity.class);
        Page<ChatRecordsDTO> page = new Page<>(chatRecordsDTO.getPageNum(), chatRecordsDTO.getPageSize());
        try {
            Page<ChatRecordsDTO> chatRecordsDTOPage = chatRecordsDao.selectJoinPage(page, ChatRecordsDTO.class,
                    new MPJLambdaWrapper<>(map)
                            .selectAll(ChatRecordsEntity.class)
                            .selectAs("user1", UserEntity::getNickname, ChatRecordsDTO::getSenderNickname)
                            .selectAs("user1", UserEntity::getAvatar, ChatRecordsDTO::getSenderAvatar)
                            .selectAs("user2", UserEntity::getNickname, ChatRecordsDTO::getReceiverNickname)
                            .selectAs("user2", UserEntity::getAvatar, ChatRecordsDTO::getReceiverAvatar)
                            .leftJoin(UserEntity.class, "user1", UserEntity::getUserId, ChatRecordsEntity::getSenderId)
                            .leftJoin(UserEntity.class, "user2", UserEntity::getUserId, ChatRecordsEntity::getReceiverId));
            return new ApiResponse<>(200, "查询成功", chatRecordsDTOPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(ChatRecordsDTO chatRecordsDTO) {
        ChatRecordsEntity map = modelMapper.map(chatRecordsDTO, ChatRecordsEntity.class);
        try {
            List<ChatRecordsDTO> chatRecordsDTOList = chatRecordsDao.selectJoinList(ChatRecordsDTO.class,
                    new MPJLambdaWrapper<>(map)
                            .selectAll(ChatRecordsEntity.class)
                            .selectAs("a", UserEntity::getNickname, ChatRecordsDTO::getSenderNickname)
                            .selectAs("a", UserEntity::getAvatar, ChatRecordsDTO::getSenderAvatar)
                            .selectAs("b", UserEntity::getNickname, ChatRecordsDTO::getReceiverNickname)
                            .selectAs("b", UserEntity::getAvatar, ChatRecordsDTO::getReceiverAvatar)
                            .leftJoin(UserEntity.class, "a", UserEntity::getUserId, ChatRecordsEntity::getSenderId)
                            .leftJoin(UserEntity.class, "b", UserEntity::getUserId, ChatRecordsEntity::getReceiverId));
            return new ApiResponse<>(200, "查询成功", chatRecordsDTOList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable recordId) {
        try {
            ChatRecordsDTO chatRecordsDTO = chatRecordsDao.selectJoinOne(ChatRecordsDTO.class,
                    new MPJLambdaWrapper<ChatRecordsEntity>()
                            .selectAll(ChatRecordsEntity.class)
                            .selectAs("a", UserEntity::getNickname, ChatRecordsDTO::getSenderNickname)
                            .selectAs("a", UserEntity::getAvatar, ChatRecordsDTO::getSenderAvatar)
                            .selectAs("b", UserEntity::getNickname, ChatRecordsDTO::getReceiverNickname)
                            .selectAs("b", UserEntity::getAvatar, ChatRecordsDTO::getReceiverAvatar)
                            .leftJoin(UserEntity.class, "a", UserEntity::getUserId, ChatRecordsEntity::getSenderId)
                            .leftJoin(UserEntity.class, "b", UserEntity::getUserId, ChatRecordsEntity::getReceiverId)
                            .eq("record_id", recordId));
            return new ApiResponse<>(200, "查询成功", chatRecordsDTO);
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

}
