package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.dao.EmployerFavoritesDao;
import com.example.back_system.entity.EmployerFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.EmployerFavoritesService;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;


@Service("employerFavoritesService")
public class EmployerFavoritesServiceImpl extends ServiceImpl<EmployerFavoritesDao, EmployerFavoritesEntity> implements EmployerFavoritesService {

    @Resource
    private EmployerFavoritesDao employerFavoritesDao;

    @Override
    public ApiResponse<?> getPageCondition(Integer pageNum, Integer pageSize, EmployerFavoritesEntity employerFavorite) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<EmployerFavoritesEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<EmployerFavoritesEntity> employerFavoritesPage = employerFavoritesDao.selectPage(page, new QueryWrapper<>(employerFavorite));
            return new ApiResponse<>(200, "查询成功", employerFavoritesPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable employerFavoritesId) {
        try {
            EmployerFavoritesEntity employerFavorite = employerFavoritesDao.selectById(employerFavoritesId);
            return new ApiResponse<>(200, "查询成功", employerFavorite);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(List<String> ids) {
        EmployerFavoritesEntity employerFavorite = new EmployerFavoritesEntity();
        employerFavorite.setDelFlag("1");
        for (String id : ids) {
            employerFavorite.setEmployerFavoritesId(id);
            try {
                employerFavoritesDao.updateById(employerFavorite);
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
                employerFavoritesDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，彻底删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids) {
        EmployerFavoritesEntity employerFavorite = new EmployerFavoritesEntity();
        employerFavorite.setDelFlag("0");
        for (String id : ids) {
            employerFavorite.setEmployerFavoritesId(id);
            try {
                employerFavoritesDao.updateById(employerFavorite);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，还原未全部完成");
            }
        }
        return new ApiResponse<>(200, "还原成功");
    }
}
