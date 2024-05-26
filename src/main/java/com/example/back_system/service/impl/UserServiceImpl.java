package com.example.back_system.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.*;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.ChatListDTO;
import com.example.back_system.pojo.LoginUser;
import com.example.back_system.service.UserService;
import com.example.back_system.utils.ImageUtil;
import com.example.back_system.utils.RandomNickname;
import com.example.back_system.utils.RedisCache;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service("userService")
public class UserServiceImpl extends ServiceImpl<UserDao, UserEntity> implements UserService {

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private UserDao userDao;
    @Resource
    private UserRoleDao userRoleDao;

    @Resource
    private ResumeDao resumeDao;
    @Resource
    private ResumeFavoritesDao resumeFavoritesDao;

    @Resource
    private StudentInfoDao studentInfoDao;

    @Resource
    private PositionDao positionDao;
    @Resource
    private PositionFavoritesDao positionFavoritesDao;

    @Resource
    private EmployerInfoDao employerInfoDao;
    @Resource
    private EmployerFavoritesDao employerFavoritesDao;

    @Resource
    RedisCache redisCache;
    @Value("${token.expired:7}")
    private Integer expireTime;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, UserEntity user) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<UserEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<UserEntity> userPage = userDao.selectPage(page, new QueryWrapper<>(user));
            if (!userPage.getRecords().isEmpty()) {
                for (UserEntity record : userPage.getRecords()) {
                    record.setAvatar(ImageUtil.imagePathAccessible(record.getAvatar(), "user"));
                }
            }
            return new ApiResponse<>(200, "查询成功", userPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(UserEntity user) {
        try {
            List<UserEntity> userList = userDao.selectList(new QueryWrapper<>(user));
            if (!userList.isEmpty()) {
                for (UserEntity user1 : userList) {
                    user1.setAvatar(ImageUtil.imagePathAccessible(user1.getAvatar(), "user"));
                }
            }
            return new ApiResponse<>(200, "查询成功", userList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable userId) {
        try {
            UserEntity user = userDao.selectById(userId);
            if (!ObjectUtils.isEmpty(user)) {
                user.setAvatar(ImageUtil.imagePathAccessible(user.getAvatar(), "user"));
            }
            return new ApiResponse<>(200, "查询成功", user);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> unverifiedUserAdd(String userJson, MultipartFile file) {
        UserEntity user = JSON.parseObject(userJson, UserEntity.class);
        user.setCreateBy(UserInformationUtil.userInformation().getUser().getUserId());
        // 生成ID
        user.setUserId(snowflakeIdGenerator.generateId());
        if (ObjectUtils.isEmpty(user.getNickname())) {
            user.setNickname(RandomNickname.generateRandomNickname());
        }
        // 密码加密
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setStatus("0");
        user.setUserType("0");
        // 若 file 文件不为空
        if (!file.isEmpty()) {
            String avatar = ImageUtil.imageHandler(file, user.getUserId(), "user");
            user.setAvatar(avatar);
        } else {
            user.setAvatar("default.jpg");
        }
        try {
            userDao.insert(user);
            UserRoleEntity userRole = new UserRoleEntity();
            userRole.setUserId(user.getUserId());
            userRole.setRoleId("1");
            userRoleDao.insert(userRole);
            return new ApiResponse<>(200, "添加成功", user.getUserId());
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "手机号已存在");
        }
    }

    @Override
    public ApiResponse<?> auditorUserAdd(String userJson, MultipartFile file) {
        UserEntity user = JSON.parseObject(userJson, UserEntity.class);
        user.setCreateBy(UserInformationUtil.userInformation().getUser().getUserId());
        // 生成ID
        user.setUserId(snowflakeIdGenerator.generateId());
        if (ObjectUtils.isEmpty(user.getNickname())) {
            user.setNickname(RandomNickname.generateRandomNickname());
        }
        // 密码加密
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setStatus("1");
        user.setUserType("4");
        // 若 file 文件不为空
        if (!file.isEmpty()) {
            String avatar = ImageUtil.imageHandler(file, user.getUserId(), "user");
            user.setAvatar(avatar);
        } else {
            user.setAvatar("default.jpg");
        }
        try {
            userDao.insert(user);
            UserRoleEntity userRole = new UserRoleEntity();
            userRole.setUserId(user.getUserId());
            userRole.setRoleId("5");
            userRoleDao.insert(userRole);
            return new ApiResponse<>(200, "添加成功", user.getUserId());
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "手机号已存在");
        }
    }

    @Override
    public ApiResponse<?> updateOne(String userJson, MultipartFile file) {
        UserEntity user = JSON.parseObject(userJson, UserEntity.class);
        user.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        if (!file.isEmpty()) {
            String avatar = ImageUtil.imageHandler(file, user.getUserId(), "user");
            user.setAvatar(avatar);
        }
        if (!ObjectUtils.isEmpty(user.getPassword())) {
            // 密码加密
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        try {
            userDao.updateById(user);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(String delTime, List<String> ids) {
        UserEntity user = new UserEntity();
        user.setDelFlag("1");
        user.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        user.setUpdateTime(LocalDateTime.parse(delTime));
        for (String id : ids) {
            user.setUserId(id);
            try {
                userDao.updateById(user);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Resource
    private ChatListDao chatListDao;
    @Resource ChatRecordsDao chatRecordsDao;
    @Override
    public ApiResponse<?> deleteCompletely(List<String> ids) {
        for (String id : ids) {
            try {
                // 删除用户
                userDao.deleteById(id);
                // 删除user_role表中对应的信息
                userRoleDao.delete(new QueryWrapper<UserRoleEntity>().eq("user_id", id));
                // 删除简历信息
                resumeDao.delete(new QueryWrapper<ResumeEntity>().eq("user_id", id));
                // 删除兼职岗位信息
                positionDao.delete(new QueryWrapper<PositionEntity>().eq("user_id", id));
                // 删除收藏简历信息
                resumeFavoritesDao.delete(new QueryWrapper<ResumeFavoritesEntity>().eq("user_id", id));
                // 删除收藏兼职岗位信息
                positionFavoritesDao.delete(new QueryWrapper<PositionFavoritesEntity>().eq("user_id", id));
                // 删除收藏雇主信息
                employerFavoritesDao.delete(new QueryWrapper<EmployerFavoritesEntity>().eq("user_id", id));
                // 删除雇主信息
                employerInfoDao.delete(new QueryWrapper<EmployerInfoEntity>().eq("user_id", id));
                // 删除学生信息
                studentInfoDao.delete(new QueryWrapper<StudentInfoEntity>().eq("user_id", id));
                // 删除聊天信息
                chatListDao.delete(new QueryWrapper<ChatListEntity>().eq("my_id", id)
                        .or().eq("opposite_id", id));
                chatRecordsDao.delete(new QueryWrapper<ChatRecordsEntity>().eq("sender_id", id)
                        .or().eq("receiver_id", id));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }

    @Override
    public ApiResponse<?> lockOrNot(List<String> ids, String status, String updateTime) {
        UserEntity user = new UserEntity();
        user.setStatus(status);
        user.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        user.setUpdateTime(LocalDateTime.parse(updateTime));
        for (String id : ids) {
            user.setUserId(id);
            try {
                userDao.updateById(user);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，操作未全部完成");
            }
        }
        return new ApiResponse<>(200, "操作成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids, String updateTime) {
        UserEntity user = new UserEntity();
        user.setDelFlag("0");
        user.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        user.setUpdateTime(LocalDateTime.parse(updateTime));
        for (String id : ids) {
            user.setUserId(id);
            try {
                userDao.updateById(user);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，还原未全部完成");
            }
        }
        return new ApiResponse<>(200, "还原成功");
    }

    @Override
    public ApiResponse<?> updateImage(MultipartFile multipartFile, String updateTime) {
        try {
            UserEntity user = new UserEntity();
            LoginUser loginUser = UserInformationUtil.userInformation();
            String userId = loginUser.getUser().getUserId();
            user.setUserId(userId);
            String avatarPath = ImageUtil.imageHandler(multipartFile, userId, "user");
            user.setAvatar(avatarPath);
            user.setUpdateBy(userId);
            user.setUpdateTime(LocalDateTime.parse(updateTime));
            userDao.updateById(user);
            return new ApiResponse<>(200, ImageUtil.imagePathAccessible(avatarPath, "user"));
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常，头像修改失败");
        }
    }

    @Override
    public ApiResponse<?> updateCurrentUserInfo(UserEntity user) {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            user.setUserId(userId);
            user.setUpdateBy(userId);
            userDao.updateById(user);
            return new ApiResponse<>(200, "用户信息修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常，用户信息修改失败");
        }
    }

    @Override
    public ApiResponse<?> updatePassword(String password, String newPassword, String updateTime) {
        try {
            UserEntity user = UserInformationUtil.userInformation().getUser();
            if (passwordEncoder.matches(password, user.getPassword())) {
                String encodePassword = passwordEncoder.encode(newPassword);
                userDao.update(null, new LambdaUpdateWrapper<UserEntity>()
                        .set(UserEntity::getPassword, encodePassword)
                        .set(UserEntity::getUpdateBy, user.getUserId())
                        .set(UserEntity::getUpdateTime, LocalDateTime.parse(updateTime))
                        .eq(UserEntity::getUserId, user.getUserId()));
                return new ApiResponse<>(200, "密码修改成功");
            } else {
                return new ApiResponse<>(300, "原密码错误");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常，密码修改失败");
        }
    }

    @Resource
    private PermissionDao permissionDao;

    @Override
    public ApiResponse<?> refresh() {
        try {
            LoginUser loginUser = UserInformationUtil.userInformation();
            String userId = loginUser.getUser().getUserId();
            UserEntity user = userDao.selectById(userId);
            user.setAvatar(ImageUtil.imagePathAccessible(user.getAvatar(),"user"));
            // 根据用户ID查询权限信息
            List<Object> list = permissionDao.selectObjs(new MPJLambdaWrapper<PermissionEntity>()
                    .select("path")
                    .leftJoin(RolePermissionEntity.class, "rp", RolePermissionEntity::getPermissionId, PermissionEntity::getPermissionId)
                    .leftJoin(RoleEntity.class, "r", RoleEntity::getRoleId, RolePermissionEntity::getRoleId)
                    .leftJoin(UserRoleEntity.class, "ur", UserRoleEntity::getRoleId, RoleEntity::getRoleId)
                    .and(
                            sql -> sql.eq(UserRoleEntity::getUserId, userId)
                                    .eq(RoleEntity::getStatus, "0")
                                    .eq(RoleEntity::getDelFlag, "0")
                                    .eq(PermissionEntity::getStatus, "0")
                                    .eq(PermissionEntity::getDelFlag, "0"))
            );
            List<String> pathList = list.stream()
                    .map(Object::toString)
                    .collect(Collectors.toList());
            loginUser.setUser(user);
            loginUser.setPathList(pathList);
            // 将新的用户信息存入redis并设置过期时间
            redisCache.setCacheObject(user.getUserId(), loginUser, expireTime, TimeUnit.DAYS);
            return new ApiResponse<>(200, "刷新成功", user);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "刷新失败");
        }
    }

    @Override
    public ApiResponse<?> getSimpleUser(String userId) {
        try {
            ChatListDTO simpleUser = userDao.selectJoinOne(ChatListDTO.class,
                    new MPJLambdaWrapper<UserEntity>()
                            .selectAs(UserEntity::getUserId, ChatListDTO::getOppositeId)
                            .selectAs(UserEntity::getAvatar, ChatListDTO::getOppositeAvatar)
                            .selectAs(UserEntity::getNickname, ChatListDTO::getOppositeNickname)
                            .eq(UserEntity::getUserId, userId));
            simpleUser.setOppositeAvatar(ImageUtil.imagePathAccessible(simpleUser.getOppositeAvatar(), "user"));
            return new ApiResponse<>(200, "查询成功", simpleUser);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

}
