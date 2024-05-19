package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.NotificationDao;
import com.example.back_system.dao.UserDao;
import com.example.back_system.entity.NotificationEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.NotificationDTO;
import com.example.back_system.service.NotificationService;
import com.example.back_system.utils.ImageUtil;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("notificationService")
public class NotificationServiceImpl extends ServiceImpl<NotificationDao, NotificationEntity> implements NotificationService {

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

    @Resource
    private UserDao userDao;
    @Override
    public ApiResponse<?> addOne(NotificationEntity notification) {
        try {
            notification.setSenderId(UserInformationUtil.userInformation().getUser().getUserId());
            if("all".equals(notification.getReceiverId())) {
                List<Object> list = userDao.selectObjs(new LambdaQueryWrapper<UserEntity>()
                        .select(UserEntity::getUserId));
                for (Object item : list) {
                    // 生成ID
                    notification.setNotificationId(snowflakeIdGenerator.generateId());
                    notification.setReceiverId(item.toString());
                    notificationDao.insert(notification);
                }
            } else {
                // 生成ID
                notification.setNotificationId(snowflakeIdGenerator.generateId());
                notificationDao.insert(notification);
            }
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
    public ApiResponse<?> read(List<String> ids) {
        NotificationEntity notification = new NotificationEntity();
        notification.setIsRead("1");
        for (String id : ids) {
            notification.setNotificationId(id);
            try {
                notificationDao.updateById(notification);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，操作未全部完成");
            }
        }
        return new ApiResponse<>(200, "操作成功");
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

    @Override
    public ApiResponse<?> currentUserNotification() {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            List<NotificationEntity> notificationList = notificationDao.selectList(new LambdaQueryWrapper<NotificationEntity>()
                    .eq(NotificationEntity::getReceiverId,userId));
            return new ApiResponse<>(200, "查询成功", notificationList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> unreadNumber() {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            Integer num = notificationDao.selectCount(new LambdaQueryWrapper<NotificationEntity>()
                    .eq(NotificationEntity::getReceiverId, userId)
                    .eq(NotificationEntity::getIsRead, "0"));
            return new ApiResponse<>(200, "查询成功", num);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Override
    public ApiResponse<?> getNotificationBoxedById(String notificationId) {
        try {
            NotificationDTO notification = notificationDao.selectJoinOne(NotificationDTO.class,
                    new MPJLambdaWrapper<NotificationEntity>()
                            .selectAll(NotificationEntity.class)
                            .selectAs(UserEntity::getNickname,NotificationDTO::getSenderNickname)
                            .selectAs(UserEntity::getAvatar,NotificationDTO::getSenderAvatar)
                            .leftJoin(UserEntity.class,UserEntity::getUserId, NotificationEntity::getSenderId)
                            .eq(NotificationEntity::getNotificationId,notificationId)
                            .eq(NotificationEntity::getReceiverId,UserInformationUtil.userInformation().getUser().getUserId()));
            String senderAvatar = notification.getSenderAvatar();
            notification.setSenderAvatar(ImageUtil.imagePathAccessible(senderAvatar, "user"));
            return new ApiResponse<>(200, "查询成功", notification);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Override
    public ApiResponse<?> markNotificationRead(String notificationId) {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            notificationDao.update(null,new LambdaUpdateWrapper<NotificationEntity>()
                    .set(NotificationEntity::getIsRead,"1")
                    .eq(NotificationEntity::getNotificationId,notificationId)
                    .eq(NotificationEntity::getReceiverId,userId));
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "修改失败");
        }
    }
}
