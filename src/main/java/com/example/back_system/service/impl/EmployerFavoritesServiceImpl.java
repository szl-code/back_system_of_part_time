package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.EmployerFavoritesDao;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.EmployerFavoriteDTO;
import com.example.back_system.service.EmployerFavoritesService;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;


@Service("employerFavoritesService")
public class EmployerFavoritesServiceImpl extends ServiceImpl<EmployerFavoritesDao, EmployerFavoritesEntity> implements EmployerFavoritesService {

    @Resource
    private EmployerFavoritesDao employerFavoritesDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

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
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable employerFavoritesId) {
        try {
            EmployerFavoritesEntity employerFavorite = employerFavoritesDao.selectById(employerFavoritesId);
            return new ApiResponse<>(200, "查询成功", employerFavorite);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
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
    public ApiResponse<?> addOne(EmployerFavoritesEntity employerFavorite) {
        // 生成ID
        employerFavorite.setEmployerFavoritesId(snowflakeIdGenerator.generateId());
        try {
            employerFavoritesDao.insert(employerFavorite);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "添加失败");
        }
    }

    @Override
    public ApiResponse<?> deleteByEmployerInfoId(String employerInfoId) {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            employerFavoritesDao.delete(new MPJLambdaWrapper<EmployerFavoritesEntity>()
                    .eq(EmployerFavoritesEntity::getEmployerInfoId, employerInfoId)
                    .eq(EmployerFavoritesEntity::getUserId, userId));
            return new ApiResponse<>(200, "删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "删除失败");
        }
    }

    @Override
    public ApiResponse<?> getCondition(EmployerFavoritesEntity employerFavorite) {
        try {
            List<EmployerFavoritesEntity> employerFavoriteList = employerFavoritesDao.selectList(
                    new QueryWrapper<>(employerFavorite));
            return new ApiResponse<>(200, "查询成功", employerFavoriteList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }


    @Override
    public ApiResponse<?> getAllEmployerInfoFavoriteBoxed() {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            List<EmployerFavoriteDTO> employerFavoriteList = employerFavoritesDao.selectJoinList(EmployerFavoriteDTO.class,
                    new MPJLambdaWrapper<EmployerFavoritesEntity>()
                            .selectAll(EmployerFavoritesEntity.class)
                            .selectAll(EmployerInfoEntity.class)
                            .leftJoin(EmployerInfoEntity.class, EmployerInfoEntity::getEmployerInfoId, EmployerFavoritesEntity::getEmployerInfoId)
                            .eq(EmployerFavoritesEntity::getUserId, userId)
            );
            return new ApiResponse<>(200, "查询成功", employerFavoriteList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

}
