package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.StudentInfoDao;
import com.example.back_system.entity.StudentInfoEntity;
import com.example.back_system.service.StudentInfoService;
import org.springframework.stereotype.Service;

@Service("studentInfoService")
public class StudentInfoServiceImpl extends ServiceImpl<StudentInfoDao, StudentInfoEntity> implements StudentInfoService {

}
