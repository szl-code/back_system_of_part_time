package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.EmployerInfoDao;
import com.example.back_system.entity.EmployerInfoEntity;
import com.example.back_system.service.EmployerInfoService;
import org.springframework.stereotype.Service;

@Service("employerInfoService")
public class EmployerInfoServiceImpl extends ServiceImpl<EmployerInfoDao, EmployerInfoEntity> implements EmployerInfoService {

}
