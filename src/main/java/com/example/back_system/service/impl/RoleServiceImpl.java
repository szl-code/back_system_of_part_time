package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.RoleDao;
import com.example.back_system.dao.RolePermissionDao;
import com.example.back_system.dao.UserRoleDao;
import com.example.back_system.entity.RoleEntity;
import com.example.back_system.entity.RolePermissionEntity;
import com.example.back_system.entity.UserRoleEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.RoleService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("roleService")
public class RoleServiceImpl extends ServiceImpl<RoleDao, RoleEntity> implements RoleService {

    @Resource
    private RoleDao roleDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Resource
    private RolePermissionDao rolePermissionDao;

    @Resource
    private UserRoleDao userRoleDao;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, RoleEntity role) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<RoleEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<RoleEntity> rolePage = roleDao.selectPage(page,new QueryWrapper<>(role));
            return new ApiResponse<>(200, "查询成功", rolePage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(RoleEntity role) {
        try {
            List<RoleEntity> roleList = roleDao.selectList(new QueryWrapper<>(role));
            return new ApiResponse<>(200, "查询成功", roleList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable roleId) {
        try {
            RoleEntity role = roleDao.selectById(roleId);
            return new ApiResponse<>(200, "查询成功", role);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(RoleEntity role) {
        // 生成ID
        role.setRoleId(snowflakeIdGenerator.generateId());
        role.setCreateBy(UserInformationUtil.userInformation().getUser().getUserId());
        try {
            roleDao.insert(role);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(RoleEntity role) {
        try {
            role.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
            roleDao.updateById(role);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(String delTime, List<String> ids) {
        RoleEntity role = new RoleEntity();
        role.setDelFlag("1");
        role.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        role.setUpdateTime(LocalDateTime.parse(delTime));
        for (String id : ids) {
            role.setRoleId(id);
            try {
                roleDao.updateById(role);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids, String updateTime) {
        RoleEntity role = new RoleEntity();
        role.setDelFlag("0");
        role.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        role.setUpdateTime(LocalDateTime.parse(updateTime));
        for (String id : ids) {
            role.setRoleId(id);
            try {
                roleDao.updateById(role);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，还原未全部完成");
            }
        }
        return new ApiResponse<>(200, "还原成功");
    }

    @Override
    public ApiResponse<?> deleteCompletely(List<String> ids) {
        for (String id : ids) {
            try {
                roleDao.deleteById(id);
                rolePermissionDao.delete(new LambdaQueryWrapper<RolePermissionEntity>()
                        .eq(RolePermissionEntity::getRoleId,id));
                userRoleDao.delete(new LambdaQueryWrapper<UserRoleEntity>()
                        .eq(UserRoleEntity::getRoleId,id));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }

    @Override
    public ApiResponse<?> lockOrNot(List<String> ids, String status, String updateTime) {
        RoleEntity role = new RoleEntity();
        role.setStatus(status);
        role.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        role.setUpdateTime(LocalDateTime.parse(updateTime));
        for (String id : ids) {
            role.setRoleId(id);
            try {
                roleDao.updateById(role);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，操作未全部完成");
            }
        }
        return new ApiResponse<>(200, "操作成功");
    }
}
