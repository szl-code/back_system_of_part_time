package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.NotificationDao;
import com.example.back_system.entity.NotificationEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.NotificationService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("notificationService")
public class NotificationServiceImpl extends ServiceImpl<NotificationDao, NotificationEntity> implements NotificationService {

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private NotificationDao notificationDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, NotificationEntity notification) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<NotificationEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<NotificationEntity> notificationPage = notificationDao.selectPage(page,new QueryWrapper<>(notification));
            return new ApiResponse<>(200, "查询成功", notificationPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(NotificationEntity notification) {
        try {
            List<NotificationEntity> notificationList = notificationDao.selectList(new QueryWrapper<>(notification));
            return new ApiResponse<>(200, "查询成功", notificationList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable notificationId) {
        try {
            NotificationEntity notification = notificationDao.selectById(notificationId);
            return new ApiResponse<>(200, "查询成功", notification);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(NotificationEntity notification) {
        // 生成ID
        notification.setNotificationId(snowflakeIdGenerator.generateId());
        try {
            notificationDao.insert(notification);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(NotificationEntity notification) {
        try {
            notificationDao.updateById(notification);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(List<String> ids) {
        NotificationEntity notification = new NotificationEntity();
        notification.setDelFlag("1");
        for (String id : ids) {
            notification.setNotificationId(id);
            try {
                notificationDao.updateById(notification);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids) {
        NotificationEntity notification = new NotificationEntity();
        notification.setDelFlag("0");
        for (String id : ids) {
            notification.setNotificationId(id);
            try {
                notificationDao.updateById(notification);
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
                notificationDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }
}
