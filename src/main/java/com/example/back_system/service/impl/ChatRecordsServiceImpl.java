package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.ChatRecordsDao;
import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.ChatRecordsService;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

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

}
