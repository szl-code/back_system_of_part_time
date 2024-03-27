package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.ResumeFavoritesDao;
import com.example.back_system.entity.ResumeFavoritesEntity;
import com.example.back_system.service.ResumeFavoritesService;
import org.springframework.stereotype.Service;

@Service("resumeFavoritesService")
public class ResumeFavoritesServiceImpl extends ServiceImpl<ResumeFavoritesDao, ResumeFavoritesEntity> implements ResumeFavoritesService {

}
