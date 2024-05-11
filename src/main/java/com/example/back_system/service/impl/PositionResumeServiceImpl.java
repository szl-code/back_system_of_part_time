package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.PositionResumeDao;
import com.example.back_system.entity.EmployerFavoritesEntity;
import com.example.back_system.entity.PositionResumeEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.PositionResumeService;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("positionResumeService")
public class PositionResumeServiceImpl extends ServiceImpl<PositionResumeDao, PositionResumeEntity> implements PositionResumeService {

    @Resource
    private PositionResumeDao positionResumeDao;

    @Override
    public ApiResponse<?> getPageCondition(Integer pageNum, Integer pageSize, PositionResumeEntity positionResume) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<PositionResumeEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<PositionResumeEntity> positionResumePage = positionResumeDao.selectPage(page, new QueryWrapper<>(positionResume));
            return new ApiResponse<>(200, "查询成功", positionResumePage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable positionResumeId) {
        try {
            PositionResumeEntity positionResume = positionResumeDao.selectById(positionResumeId);
            return new ApiResponse<>(200, "查询成功", positionResume);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(List<String> ids) {
        PositionResumeEntity positionResume = new PositionResumeEntity();
        positionResume.setDelFlag("1");
        for (String id : ids) {
            positionResume.setId(id);
            try {
                positionResumeDao.updateById(positionResume);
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
                positionResumeDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids) {
        PositionResumeEntity positionResume = new PositionResumeEntity();
        positionResume.setDelFlag("0");
        for (String id : ids) {
            positionResume.setId(id);
            try {
                positionResumeDao.updateById(positionResume);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，还原未全部完成");
            }
        }
        return new ApiResponse<>(200, "还原成功");
    }
}
