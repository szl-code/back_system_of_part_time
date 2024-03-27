package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.PositionTypeDao;
import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.service.PositionTypeService;
import org.springframework.stereotype.Service;

@Service("positionTypeService")
public class PositionTypeServiceImpl extends ServiceImpl<PositionTypeDao, PositionTypeEntity> implements PositionTypeService {

}
