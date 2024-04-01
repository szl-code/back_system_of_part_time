package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.RoleDao;
import com.example.back_system.dao.RolePermissionDao;
import com.example.back_system.entity.RoleEntity;
import com.example.back_system.entity.RolePermissionEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.RolePermissionService;
import com.github.yulichang.wrapper.DeleteJoinWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.List;

@Service("rolePermissionService")
public class RolePermissionServiceImpl extends ServiceImpl<RolePermissionDao, RolePermissionEntity> implements RolePermissionService {


    @Resource
    private RolePermissionDao rolePermissionDao;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, RolePermissionEntity rolePermission) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<RolePermissionEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<RolePermissionEntity> rolePermissionPage = rolePermissionDao.selectPage(page,new QueryWrapper<>(rolePermission));
            return new ApiResponse<>(200, "查询成功", rolePermissionPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(RolePermissionEntity rolePermission) {
        try {
            List<RolePermissionEntity> rolePermissionList = rolePermissionDao.selectList(new QueryWrapper<>(rolePermission));
            return new ApiResponse<>(200, "查询成功", rolePermissionList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(RolePermissionEntity rolePermission) {
        try {
            rolePermissionDao.insert(rolePermission);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

//    @Override
//    public ApiResponse<?> updateOne(RolePermissionEntity rolePermission) {
//        try {
//            rolePermissionDao.update(rolePermission);
//            return new ApiResponse<>(200, "修改成功");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return new ApiResponse<>(300, "服务器异常");
//        }
//    }

    @Override
    public ApiResponse<?> deleteByRoleId(List<String> roleIdList) {
        for (String roleId : roleIdList) {
            try {
                rolePermissionDao.delete(new QueryWrapper<RolePermissionEntity>().eq("role_id", roleId));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常");
            }
        }
        return new ApiResponse<>(200, "删除成功");
    }

    @Override
    public ApiResponse<?> deleteByPermissionId(List<String> permissionIdList) {
        for (String permissionId : permissionIdList) {
            try {
                rolePermissionDao.delete(new QueryWrapper<RolePermissionEntity>().eq("permission_id", permissionId));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常");
            }
        }
        return new ApiResponse<>(200, "删除成功");
    }

    @Override
    public ApiResponse<?> deleteByIds(List<RolePermissionEntity> ids) {
        for (RolePermissionEntity rolePermission : ids) {
            try {
                rolePermissionDao.delete(new QueryWrapper<RolePermissionEntity>()
                                .and(
                                        sql -> sql.eq("permission_id", rolePermission.getPermissionId())
                                        .eq("role_id", rolePermission.getRoleId())
                                ));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常");
            }
        }
        return new ApiResponse<>(200, "删除成功");
    }
}
