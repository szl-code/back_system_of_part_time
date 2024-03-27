package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.PositionFavoritesDao;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.service.PositionFavoritesService;
import org.springframework.stereotype.Service;

@Service("positionFavoritesService")
public class PositionFavoritesServiceImpl extends ServiceImpl<PositionFavoritesDao, PositionFavoritesEntity> implements PositionFavoritesService {

}
