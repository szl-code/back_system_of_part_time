package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.ChatRecordsDao;
import com.example.back_system.dao.EmployerInfoDao;
import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.EmployerInfoEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.ChatRecordsDTO;
import com.example.back_system.service.EmployerInfoService;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("employerInfoService")
public class EmployerInfoServiceImpl extends ServiceImpl<EmployerInfoDao, EmployerInfoEntity> implements EmployerInfoService {

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private EmployerInfoDao employerInfoDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, EmployerInfoEntity employerInfo) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<EmployerInfoEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<EmployerInfoEntity> employerInfoPage = employerInfoDao.selectPage(page, new QueryWrapper<>(employerInfo));
            return new ApiResponse<>(200, "查询成功", employerInfoPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(EmployerInfoEntity employerInfo) {
        try {
            List<EmployerInfoEntity> employerInfoList = employerInfoDao.selectList(new QueryWrapper<>(employerInfo));
            return new ApiResponse<>(200, "查询成功", employerInfoList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable employerInfoId) {
        try {
            EmployerInfoEntity employerInfo = employerInfoDao.selectById(employerInfoId);
            return new ApiResponse<>(200, "查询成功", employerInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneByUserId(Serializable userId) {
        try {
            EmployerInfoEntity employerInfo = employerInfoDao.selectOne(new QueryWrapper<EmployerInfoEntity>().eq("user_id",userId));
            return new ApiResponse<>(200, "查询成功", employerInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(EmployerInfoEntity employerInfo) {
        // 生成ID
        employerInfo.setEmployerInfoId(snowflakeIdGenerator.generateId());
        try {
            employerInfoDao.insert(employerInfo);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(EmployerInfoEntity employerInfo) {
        try {
            employerInfoDao.updateById(employerInfo);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(String delTime, List<String> ids) {
        EmployerInfoEntity employerInfo = new EmployerInfoEntity();
        employerInfo.setDelFlag("1");
        for (String id : ids) {
            employerInfo.setEmployerInfoId(id);
            try {
                employerInfoDao.updateById(employerInfo);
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
                employerInfoDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }
}
