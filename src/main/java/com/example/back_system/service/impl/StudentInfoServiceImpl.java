package com.example.back_system.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.StudentInfoDao;
import com.example.back_system.entity.StudentInfoEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.StudentInfoService;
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
                    new QueryWrapper<>(info).in(field,range));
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
                    new QueryWrapper<StudentInfoEntity>().in(field,range));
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
            StudentInfoEntity studentInfo = studentInfoDao.selectOne(new QueryWrapper<StudentInfoEntity>().eq("user_id",userId));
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
        try {
            studentInfoDao.insert(studentInfo);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(StudentInfoEntity studentInfo) {
        try {
            studentInfoDao.updateById(studentInfo);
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
        studentInfo.setUpdateTime(LocalDateTime.parse(delTime));
        for (String id : ids) {
            studentInfo.setStudentInfoId(id);
            try {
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
                studentInfoDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }
}
