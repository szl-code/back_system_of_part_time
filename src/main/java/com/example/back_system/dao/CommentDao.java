package com.example.back_system.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.back_system.entity.CommentEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CommentDao extends BaseMapper<CommentEntity> {

}

