package com.example.back_system.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.StudentInfoDao;
import com.example.back_system.dao.UserDao;
import com.example.back_system.dao.UserRoleDao;
import com.example.back_system.entity.StudentInfoEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.entity.UserRoleEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.StudentInfoService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("studentInfoService")
public class StudentInfoServiceImpl extends ServiceImpl<StudentInfoDao, StudentInfoEntity> implements StudentInfoService {

    @Resource
    private StudentInfoDao studentInfoDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Resource
    private UserDao userDao;

    @Resource
    private UserRoleDao userRoleDao;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, StudentInfoEntity studentInfo) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<StudentInfoEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<StudentInfoEntity> studentInfoPage = studentInfoDao.selectPage(page, new QueryWrapper<>(studentInfo));
            return new ApiResponse<>(200, "查询成功", studentInfoPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getPageByRange(Integer pageNum, Integer pageSize, String field,
                                         List<String> range, String studentInfo) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<StudentInfoEntity> page = new Page<>(pageNum, pageSize);
        try {
            StudentInfoEntity info = JSON.parseObject(studentInfo, StudentInfoEntity.class);
            Page<StudentInfoEntity> studentInfoPage = studentInfoDao.selectPage(page,
                    new QueryWrapper<>(info).in(field, range));
            return new ApiResponse<>(200, "查询成功", studentInfoPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(StudentInfoEntity studentInfo) {
        try {
            List<StudentInfoEntity> studentInfoList = studentInfoDao.selectList(new QueryWrapper<>(studentInfo));
            return new ApiResponse<>(200, "查询成功", studentInfoList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getListByRange(String field, List<String> range) {
        try {
            List<StudentInfoEntity> studentInfoList = studentInfoDao.selectList(
                    new QueryWrapper<StudentInfoEntity>().in(field, range));
            return new ApiResponse<>(200, "查询成功", studentInfoList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable studentInfoId) {
        try {
            StudentInfoEntity studentInfo = studentInfoDao.selectById(studentInfoId);
            return new ApiResponse<>(200, "查询成功", studentInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneByUserId(Serializable userId) {
        try {
            StudentInfoEntity studentInfo = studentInfoDao.selectOne(new QueryWrapper<StudentInfoEntity>().eq("user_id", userId));
            return new ApiResponse<>(200, "查询成功", studentInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(StudentInfoEntity studentInfo) {
        // 生成ID
        studentInfo.setStudentInfoId(snowflakeIdGenerator.generateId());
        studentInfo.setCreateBy(UserInformationUtil.userInformation().getUser().getUserId());
        try {
            studentInfoDao.insert(studentInfo);
            // 插入成功后，将对应用户状态修改为 3-学生认证中
            UserEntity user = new UserEntity();
            user.setUserId(studentInfo.getUserId());
            user.setUpdateBy(studentInfo.getCreateBy());
            user.setUpdateTime(studentInfo.getCreateTime());
            user.setStatus("3");
            userDao.updateById(user);
            return new ApiResponse<>(200, "添加成功",user.getStatus());
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(StudentInfoEntity studentInfo) {
        try {
            studentInfo.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
            studentInfoDao.updateById(studentInfo);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> agree(String studentInfoId, String updateTime) {
        try {
            StudentInfoEntity studentInfo = new StudentInfoEntity();
            studentInfo.setStudentInfoId(studentInfoId);
            studentInfo.setStatus("1");
            String updateBy = UserInformationUtil.userInformation().getUser().getUserId();
            studentInfo.setUpdateBy(updateBy);
            studentInfo.setUpdateTime(LocalDateTime.parse(updateTime));
            // 同意认证，将学生认证信息状态改为 1-已认证
            studentInfoDao.updateById(studentInfo);
            // 获取对应用户ID
            String userId = studentInfoDao.selectById(studentInfoId).getUserId();
            // 学生认证信息认证成功后，修改对应用户状态为 1-已认证，用户类型为 1-学生用户
            userDao.update(null, new UpdateWrapper<UserEntity>()
                    .set("user_type", "1")
                    .set("status", "1")
                    .set("update_by", updateBy)
                    .set("update_time", studentInfo.getUpdateTime())
                    .eq("user_id", userId));
            // 修改用户角色为 2-学生认证用户角色
            UserRoleEntity userRole = new UserRoleEntity();
            userRole.setUserId(userId);
            userRole.setRoleId("2");
            userRoleDao.updateById(userRole);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> refuse(String studentInfoId, String updateTime) {
        try {
            StudentInfoEntity studentInfo = new StudentInfoEntity();
            studentInfo.setStudentInfoId(studentInfoId);
            studentInfo.setStatus("2");
            String updateBy = UserInformationUtil.userInformation().getUser().getUserId();
            studentInfo.setUpdateBy(updateBy);
            studentInfo.setUpdateTime(LocalDateTime.parse(updateTime));
            // 拒绝认证，将学生认证信息状态改为 2-认证失败
            studentInfoDao.updateById(studentInfo);
            // 获取对应用户ID
            String userId = studentInfoDao.selectById(studentInfoId).getUserId();
            // 学生认证信息认证失败后，修改对应用户状态为 0-待认证
            userDao.update(null, new UpdateWrapper<UserEntity>()
                    .set("status", "0")
                    .set("update_by", updateBy)
                    .set("update_time", studentInfo.getUpdateTime())
                    .eq("user_id", userId));
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(String delTime, List<String> ids) {
        StudentInfoEntity studentInfo = new StudentInfoEntity();
        studentInfo.setDelFlag("1");
        String updateBy = UserInformationUtil.userInformation().getUser().getUserId();
        studentInfo.setUpdateBy(updateBy);
        studentInfo.setUpdateTime(LocalDateTime.parse(delTime));
        for (String id : ids) {
            studentInfo.setStudentInfoId(id);
            try {
                StudentInfoEntity studentInfoEntity = studentInfoDao.selectById(id);
                if (ObjectUtils.isEmpty(studentInfoEntity) || studentInfoEntity.getStatus().contentEquals("0"))
                    continue;
                studentInfoDao.updateById(studentInfo);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids, String updateTime) {
        StudentInfoEntity studentInfo = new StudentInfoEntity();
        studentInfo.setDelFlag("0");
        String updateBy = UserInformationUtil.userInformation().getUser().getUserId();
        studentInfo.setUpdateBy(updateBy);
        studentInfo.setUpdateTime(LocalDateTime.parse(updateTime));
        for (String id : ids) {
            studentInfo.setStudentInfoId(id);
            try {
                studentInfoDao.updateById(studentInfo);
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
                StudentInfoEntity studentInfo = studentInfoDao.selectById(id);
                studentInfoDao.deleteById(id);
                // 获取对应用户ID
                String userId = studentInfo.getUserId();
                // 学生认证信息删除成功后，修改对应用户状态为 0-待认证，用户类型为 0-未认证用户
                userDao.update(null, new UpdateWrapper<UserEntity>()
                        .set("update_by", UserInformationUtil.userInformation().getUser().getUserId())
                        .set("update_time", LocalDateTime.now())
                        .set("user_type", "0")
                        .set("status", "0")
                        .eq("user_id", userId));
                // 修改用户角色为 1-未认证用户角色
                UserRoleEntity userRole = new UserRoleEntity();
                userRole.setUserId(userId);
                userRole.setRoleId("1");
                userRoleDao.updateById(userRole);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }
}
