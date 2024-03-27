package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.ChatRecordsDao;
import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.service.ChatRecordsService;
import org.springframework.stereotype.Service;

@Service("chatRecordsService")
public class ChatRecordsServiceImpl extends ServiceImpl<ChatRecordsDao, ChatRecordsEntity> implements ChatRecordsService {

}
