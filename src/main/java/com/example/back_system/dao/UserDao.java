package com.example.back_system.dao;

import com.example.back_system.entity.UserEntity;
import com.github.yulichang.base.MPJBaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserDao extends MPJBaseMapper<UserEntity> {

}

