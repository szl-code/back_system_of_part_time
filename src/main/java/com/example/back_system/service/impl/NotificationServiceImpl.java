package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.NotificationDao;
import com.example.back_system.entity.NotificationEntity;
import com.example.back_system.service.NotificationService;
import org.springframework.stereotype.Service;

@Service("notificationService")
public class NotificationServiceImpl extends ServiceImpl<NotificationDao, NotificationEntity> implements NotificationService {

}
