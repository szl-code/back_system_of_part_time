package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.PositionFavoritesDao;
import com.example.back_system.entity.EmployerInfoEntity;
import com.example.back_system.entity.PositionEntity;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionFavoriteDTO;
import com.example.back_system.service.PositionFavoritesService;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("positionFavoritesService")
public class PositionFavoritesServiceImpl extends ServiceImpl<PositionFavoritesDao, PositionFavoritesEntity> implements PositionFavoritesService {

    @Resource
    private PositionFavoritesDao positionFavoritesDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPageCondition(Integer pageNum, Integer pageSize, PositionFavoritesEntity positionFavorite) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<PositionFavoritesEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<PositionFavoritesEntity> positionFavoritePage = positionFavoritesDao.selectPage(page, new QueryWrapper<>(positionFavorite));
            return new ApiResponse<>(200, "查询成功", positionFavoritePage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable positionFavoritesId) {
        try {
            PositionFavoritesEntity positionFavorite = positionFavoritesDao.selectById(positionFavoritesId);
            return new ApiResponse<>(200, "查询成功", positionFavorite);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(PositionFavoritesEntity positionFavorites) {
        // 生成ID
        positionFavorites.setPositionFavoritesId(snowflakeIdGenerator.generateId());
        try {
            positionFavoritesDao.insert(positionFavorites);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteCompletely(List<String> ids) {
        for (String id : ids) {
            try {
                positionFavoritesDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，彻底删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }

    @Override
    public ApiResponse<?> getCondition(PositionFavoritesEntity positionFavorite) {
        try {
            List<PositionFavoritesEntity> positionFavoriteList = positionFavoritesDao.selectList(
                    new QueryWrapper<>(positionFavorite));
            return new ApiResponse<>(200, "查询成功", positionFavoriteList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteByPositionId(String positionId) {
            try {
                String userId = UserInformationUtil.userInformation().getUser().getUserId();
                positionFavoritesDao.delete(new MPJLambdaWrapper<PositionFavoritesEntity>()
                        .eq(PositionFavoritesEntity::getPositionId,positionId)
                        .eq(PositionFavoritesEntity::getUserId,userId));
                return new ApiResponse<>(200, "删除成功");
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "删除失败");
            }
    }

    @Override
    public ApiResponse<?> getAllPositionFavoriteBoxed() {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            List<PositionFavoriteDTO> positionFavoriteList = positionFavoritesDao.selectJoinList(PositionFavoriteDTO.class,
                    new MPJLambdaWrapper<PositionFavoritesEntity>()
                            .selectAll(PositionFavoritesEntity.class)
                            .selectAll(PositionEntity.class)
                            .selectAs("e", EmployerInfoEntity::getName, PositionFavoriteDTO::getEmployerName)
                            .leftJoin(PositionEntity.class, "p", PositionEntity::getPositionId, PositionFavoritesEntity::getPositionId)
                            .leftJoin(UserEntity.class, "u", UserEntity::getUserId, PositionEntity::getUserId)
                            .leftJoin(EmployerInfoEntity.class, "e", EmployerInfoEntity::getUserId, UserEntity::getUserId)
                            .eq(PositionFavoritesEntity::getUserId,userId)
            );
            return new ApiResponse<>(200, "查询成功", positionFavoriteList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }
}
