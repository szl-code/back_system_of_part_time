package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.PositionTypeDao;
import com.example.back_system.dao.ResumeDao;
import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.entity.ResumeEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionTypeDTO;
import com.example.back_system.service.ResumeService;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("resumeService")
public class ResumeServiceImpl extends ServiceImpl<ResumeDao, ResumeEntity> implements ResumeService {

    @Resource
    private ResumeDao resumeDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, ResumeEntity resume) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<ResumeEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<ResumeEntity> resumePage = resumeDao.selectPage(page, new QueryWrapper<>(resume));
            return new ApiResponse<>(200, "查询成功", resumePage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(ResumeEntity resume) {
        try {
            List<ResumeEntity> resumeList = resumeDao.selectList(new QueryWrapper<>(resume));
            return new ApiResponse<>(200, "查询成功", resumeList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable resumeId) {
        try {
            ResumeEntity resume = resumeDao.selectById(resumeId);
            return new ApiResponse<>(200, "查询成功", resume);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(ResumeEntity resume) {
        // 生成ID
        resume.setResumeId(snowflakeIdGenerator.generateId());
        try {
            resumeDao.insert(resume);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(ResumeEntity resume) {
        try {
            resumeDao.updateById(resume);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(List<String> ids) {
        for (String id : ids) {
            try {
                resumeDao.update(null, new UpdateWrapper<ResumeEntity>()
                        .set("del_flag", "1").eq("resume_id", id));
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
                resumeDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }
}
