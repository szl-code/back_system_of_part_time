package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.NotificationDao;
import com.example.back_system.dao.PermissionDao;
import com.example.back_system.entity.NotificationEntity;
import com.example.back_system.entity.PermissionEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.PermissionService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("permissionService")
public class PermissionServiceImpl extends ServiceImpl<PermissionDao, PermissionEntity> implements PermissionService {

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private PermissionDao permissionDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, PermissionEntity permission) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<PermissionEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<PermissionEntity> permissionPage = permissionDao.selectPage(page,new QueryWrapper<>(permission));
            return new ApiResponse<>(200, "查询成功", permissionPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(PermissionEntity permission) {
        try {
            List<PermissionEntity> permissionList = permissionDao.selectList(new QueryWrapper<>(permission));
            return new ApiResponse<>(200, "查询成功", permissionList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable permissionId) {
        try {
            PermissionEntity permission = permissionDao.selectById(permissionId);
            return new ApiResponse<>(200, "查询成功", permission);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(PermissionEntity permission) {
        // 生成ID
        permission.setPermissionId(snowflakeIdGenerator.generateId());
        try {
            permissionDao.insert(permission);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(PermissionEntity permission) {
        try {
            permissionDao.updateById(permission);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(List<String> ids) {
        PermissionEntity permission = new PermissionEntity();
        permission.setDelFlag("1");
        for (String id : ids) {
            permission.setPermissionId(id);
            try {
                permissionDao.updateById(permission);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> deleteCompletely(List<String> ids) {
        for (String id : ids) {
            try {
                permissionDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }
}
