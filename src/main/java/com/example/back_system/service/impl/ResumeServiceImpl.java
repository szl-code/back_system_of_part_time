package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.ResumeDao;
import com.example.back_system.entity.ResumeEntity;
import com.example.back_system.service.ResumeService;
import org.springframework.stereotype.Service;

@Service("resumeService")
public class ResumeServiceImpl extends ServiceImpl<ResumeDao, ResumeEntity> implements ResumeService {

}
