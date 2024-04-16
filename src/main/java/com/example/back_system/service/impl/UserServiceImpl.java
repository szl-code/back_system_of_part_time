package com.example.back_system.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.UserDao;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.UserService;
import com.example.back_system.utils.ImageUtil;
import com.example.back_system.utils.RandomNickname;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("userService")
public class UserServiceImpl extends ServiceImpl<UserDao, UserEntity> implements UserService {

    @Resource
    private UserDao userDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Resource
    private PasswordEncoder passwordEncoder;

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
    public ApiResponse<?> addOne(String userJson, MultipartFile file) {
        UserEntity user = JSON.parseObject(userJson, UserEntity.class);
        // 生成ID
        user.setUserId(snowflakeIdGenerator.generateId());
        if (ObjectUtils.isEmpty(user.getNickname())) {
            user.setNickname(RandomNickname.generateRandomNickname());
        }
        // 密码加密
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // 若 file 文件不为空
        if (!file.isEmpty()) {
            String avatar = ImageUtil.imageHandler(file, user.getUserId(), "user");
            user.setAvatar(avatar);
        } else {
            user.setAvatar("default.jpg");
        }
        try {
            userDao.insert(user);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(String userJson, MultipartFile file) {
        UserEntity user = JSON.parseObject(userJson, UserEntity.class);
        System.out.println("user = " + user);
        if (!file.isEmpty()) {
            String avatar = ImageUtil.imageHandler(file, user.getUserId(), "user");
            user.setAvatar(avatar);
        }
        if(!ObjectUtils.isEmpty(user.getPassword())) {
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

    @Override
    public ApiResponse<?> deleteCompletely(List<String> ids) {
        for (String id : ids) {
            try {
                userDao.deleteById(id);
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
    public ApiResponse<?> updateImage(MultipartFile multipartFile, String userId) {
        try {
//            if (ObjectUtils.isEmpty(userId)) {
//                userId = userInformationUtils.userInformationId();
//            }
            UserEntity user = new UserEntity();
            user.setUserId(userId);
            String avatarPath = ImageUtil.imageHandler(multipartFile, userId, "user");
            user.setAvatar(avatarPath);
            userDao.updateById(user);
            return new ApiResponse<>(200, ImageUtil.imagePathAccessible(avatarPath, "user"));
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常，头像修改失败");
        }
    }

}
