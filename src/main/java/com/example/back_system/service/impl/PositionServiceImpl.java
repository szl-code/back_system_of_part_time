package com.example.back_system.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.PositionDao;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.PositionService;
import com.example.back_system.utils.ImageUtil;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("positionService")
public class PositionServiceImpl extends ServiceImpl<PositionDao, PositionEntity> implements PositionService {

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private PositionDao positionDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, PositionEntity position) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<PositionEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<PositionEntity> positionPage = positionDao.selectPage(page, new QueryWrapper<>(position));
            return new ApiResponse<>(200, "查询成功", positionPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getPageByRange(Integer pageNum, Integer pageSize, String field,
                                         List<String> range, String position) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<PositionEntity> page = new Page<>(pageNum, pageSize);
        try {
            PositionEntity info = JSON.parseObject(position, PositionEntity.class);
            Page<PositionEntity> positionPage = positionDao.selectPage(page, new QueryWrapper<>(info).in(field,range));
            return new ApiResponse<>(200, "查询成功", positionPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(PositionEntity position) {
        try {
            List<PositionEntity> positionList = positionDao.selectList(new QueryWrapper<>(position));
            return new ApiResponse<>(200, "查询成功", positionList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable positionId) {
        try {
            PositionEntity position = positionDao.selectById(positionId);
            return new ApiResponse<>(200, "查询成功", position);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(PositionEntity position) {
        // 生成ID
        position.setPositionId(snowflakeIdGenerator.generateId());
        position.setCreateBy(UserInformationUtil.userInformation().getUser().getUserId());
        try {
            positionDao.insert(position);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(PositionEntity position) {
        position.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        try {
            positionDao.updateById(position);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(String delTime, List<String> ids) {
        PositionEntity position = new PositionEntity();
        position.setDelFlag("1");
        position.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        position.setUpdateTime(LocalDateTime.parse(delTime));
        for (String id : ids) {
            position.setPositionId(id);
            try {
                positionDao.updateById(position);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids, String updateTime) {
        PositionEntity position = new PositionEntity();
        position.setDelFlag("0");
        position.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        position.setUpdateTime(LocalDateTime.parse(updateTime));
        for (String id : ids) {
            position.setPositionId(id);
            try {
                positionDao.updateById(position);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，还原未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> deleteCompletely(List<String> ids) {
        for (String id : ids) {
            try {
                positionDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }
}
