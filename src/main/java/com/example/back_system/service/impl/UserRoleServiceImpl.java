package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.UserRoleDao;
import com.example.back_system.entity.UserRoleEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.UserRoleService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.List;

@Service("userRoleService")
public class UserRoleServiceImpl extends ServiceImpl<UserRoleDao, UserRoleEntity> implements UserRoleService {

    @Resource
    private UserRoleDao userRoleDao;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, UserRoleEntity userRole) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<UserRoleEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<UserRoleEntity> userRolePage = userRoleDao.selectPage(page, new QueryWrapper<>(userRole));
            return new ApiResponse<>(200, "查询成功", userRolePage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(UserRoleEntity userRole) {
        try {
            List<UserRoleEntity> userRoleList = userRoleDao.selectList(new QueryWrapper<>(userRole));
            return new ApiResponse<>(200, "查询成功", userRoleList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(UserRoleEntity userRole) {
        try {
            userRoleDao.insert(userRole);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteByUserId(List<String> userIdList) {
        for (String userId : userIdList) {
            try {
                userRoleDao.delete(new QueryWrapper<UserRoleEntity>().eq("user_id", userId));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常");
            }
        }
        return new ApiResponse<>(200, "删除成功");
    }

    @Override
    public ApiResponse<?> deleteByRoleId(List<String> roleIdList) {
        for (String roleId : roleIdList) {
            try {
                userRoleDao.delete(new QueryWrapper<UserRoleEntity>().eq("role_id", roleId));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常");
            }
        }
        return new ApiResponse<>(200, "删除成功");
    }

    @Override
    public ApiResponse<?> deleteByIds(List<UserRoleEntity> ids) {
        for (UserRoleEntity userRole : ids) {
            try {
                userRoleDao.delete(new QueryWrapper<UserRoleEntity>()
                        .and(
                                sql -> sql.eq("user_id", userRole.getUserId())
                                        .eq("role_id", userRole.getRoleId())
                        ));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常");
            }
        }
        return new ApiResponse<>(200, "删除成功");
    }

    @Override
    public ApiResponse<?> getCurrentUserRole() {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            UserRoleEntity userRole = userRoleDao.selectById(userId);
            return new ApiResponse<>(200, "查询成功", userRole.getRoleId());
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }
}
