package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.back_system.dao.PermissionDao;
import com.example.back_system.dao.UserDao;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.LoginUser;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Resource
    private UserDao userDao;
    @Resource
    private PermissionDao permissionDao;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 根据电话号码查询用户信息
        UserEntity user = userDao.selectOne(new QueryWrapper<UserEntity>()
                .ne("status","2")
                .eq("del_flag","0")
                .eq("tel",username)
        );

        if (ObjectUtils.isEmpty(user)){
            throw new RuntimeException("用户不存在，或该用户已停用");
        }
        // 根据用户ID查询权限信息
        List<Object> list = permissionDao.selectObjs(new MPJLambdaWrapper<PermissionEntity>()
                .select("path")
                .leftJoin(RolePermissionEntity.class, "rp", RolePermissionEntity::getPermissionId, PermissionEntity::getPermissionId)
                .leftJoin(RoleEntity.class, "r", RoleEntity::getRoleId, RolePermissionEntity::getRoleId)
                .leftJoin(UserRoleEntity.class, "ur", UserRoleEntity::getRoleId, RoleEntity::getRoleId)
                .and(
                        sql -> sql.eq(UserRoleEntity::getUserId, user.getUserId())
                                .eq(RoleEntity::getStatus, "0")
                                .eq(RoleEntity::getDelFlag, "0")
                                .eq(PermissionEntity::getStatus, "0")
                                .eq(PermissionEntity::getDelFlag, "0"))
        );
        List<String> pathList = list.stream()
                .map(Object::toString)
                .collect(Collectors.toList());

        return new LoginUser(user,pathList);
    }
}
