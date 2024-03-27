package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.PositionDao;
import com.example.back_system.entity.PositionEntity;
import com.example.back_system.service.PositionService;
import org.springframework.stereotype.Service;

@Service("positionService")
public class PositionServiceImpl extends ServiceImpl<PositionDao, PositionEntity> implements PositionService {

}
