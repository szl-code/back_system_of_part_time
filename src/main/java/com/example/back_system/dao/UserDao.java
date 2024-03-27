package com.example.back_system.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.back_system.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserDao extends BaseMapper<UserEntity> {

}

