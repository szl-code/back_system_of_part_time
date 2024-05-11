package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.ResumeFavoritesDao;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.ResumeFavoritesService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("resumeFavoritesService")
public class ResumeFavoritesServiceImpl extends ServiceImpl<ResumeFavoritesDao, ResumeFavoritesEntity> implements ResumeFavoritesService {

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private ResumeFavoritesDao resumeFavoritesDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPageCondition(Integer pageNum, Integer pageSize, ResumeFavoritesEntity resumeFavorite) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<ResumeFavoritesEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<ResumeFavoritesEntity> resumeFavoritePage = resumeFavoritesDao.selectPage(page, new QueryWrapper<>(resumeFavorite));
            return new ApiResponse<>(200, "查询成功", resumeFavoritePage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable resumeFavoritesId) {
        try {
            ResumeFavoritesEntity resumeFavorite = resumeFavoritesDao.selectById(resumeFavoritesId);
            return new ApiResponse<>(200, "查询成功", resumeFavorite);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(ResumeFavoritesEntity resumeFavorites) {
        // 生成ID
        resumeFavorites.setResumeFavoritesId(snowflakeIdGenerator.generateId());
        try {
            resumeFavoritesDao.insert(resumeFavorites);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(List<String> ids) {
        ResumeFavoritesEntity resumeFavorites = new ResumeFavoritesEntity();
        resumeFavorites.setDelFlag("1");
        for (String id : ids) {
            resumeFavorites.setResumeFavoritesId(id);
            try {
                resumeFavoritesDao.updateById(resumeFavorites);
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
                resumeFavoritesDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，彻底删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids) {
        ResumeFavoritesEntity resumeFavorite = new ResumeFavoritesEntity();
        resumeFavorite.setDelFlag("0");
        for (String id : ids) {
            resumeFavorite.setResumeFavoritesId(id);
            try {
                resumeFavoritesDao.updateById(resumeFavorite);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，还原未全部完成");
            }
        }
        return new ApiResponse<>(200, "还原成功");
    }
}
