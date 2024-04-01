package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.PositionDao;
import com.example.back_system.dao.PositionFavoritesDao;
import com.example.back_system.entity.PositionEntity;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionDTO;
import com.example.back_system.pojo.PositionFavoritesDTO;
import com.example.back_system.service.PositionFavoritesService;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("positionFavoritesService")
public class PositionFavoritesServiceImpl extends ServiceImpl<PositionFavoritesDao, PositionFavoritesEntity> implements PositionFavoritesService {

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private PositionFavoritesDao positionFavoritesDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(PositionFavoritesDTO positionFavoritesDTO) {
        PositionFavoritesEntity map = modelMapper.map(positionFavoritesDTO, PositionFavoritesEntity.class);
        Page<PositionFavoritesDTO> page = new Page<>(positionFavoritesDTO.getPageNum(), positionFavoritesDTO.getPageSize());
        try {
            Page<PositionFavoritesDTO> positionFavoritesDTOPage = positionFavoritesDao.selectJoinPage(page, PositionFavoritesDTO.class,
                    new MPJLambdaWrapper<>(map)
                            .selectAll(PositionFavoritesEntity.class)
                            .select("position_name", "work_address", "min_salary", "max_salary", "experience_request", "degree_request", "recruits_number")
                            .selectAs("user", UserEntity::getNickname, PositionFavoritesDTO::getUserNickname)
                            .selectAs("user", UserEntity::getAvatar, PositionFavoritesDTO::getUserAvatar)
                            .leftJoin(PositionEntity.class, "position", PositionEntity::getPositionId, PositionFavoritesEntity::getPositionId)
                            .leftJoin(UserEntity.class, "user", UserEntity::getUserId, PositionFavoritesEntity::getUserId));
            return new ApiResponse<>(200, "查询成功", positionFavoritesDTOPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(PositionFavoritesDTO positionFavoritesDTO) {
        PositionFavoritesEntity map = modelMapper.map(positionFavoritesDTO, PositionFavoritesEntity.class);
        try {
            List<PositionFavoritesDTO> positionFavoritesDTOList = positionFavoritesDao.selectJoinList(PositionFavoritesDTO.class,
                    new MPJLambdaWrapper<>(map)
                            .selectAll(PositionFavoritesEntity.class)
                            .select("position_name", "work_address", "min_salary", "max_salary", "experience_request", "degree_request", "recruits_number")
                            .selectAs("u", UserEntity::getNickname, PositionFavoritesDTO::getUserNickname)
                            .selectAs("u", UserEntity::getAvatar, PositionFavoritesDTO::getUserAvatar)
                            .leftJoin(PositionEntity.class, "p", PositionEntity::getPositionId, PositionFavoritesEntity::getPositionId)
                            .leftJoin(UserEntity.class, "u", UserEntity::getUserId, PositionFavoritesEntity::getUserId));
            return new ApiResponse<>(200, "查询成功", positionFavoritesDTOList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable positionFavoritesId) {
        try {
            PositionFavoritesDTO positionFavorite = positionFavoritesDao.selectJoinOne(PositionFavoritesDTO.class,
                    new MPJLambdaWrapper<PositionFavoritesEntity>()
                            .selectAll(PositionFavoritesEntity.class)
                            .select("position_name", "work_address", "min_salary", "max_salary", "experience_request", "degree_request", "recruits_number")
                            .selectAs("u", UserEntity::getNickname, PositionFavoritesDTO::getUserNickname)
                            .selectAs("u", UserEntity::getAvatar, PositionFavoritesDTO::getUserAvatar)
                            .leftJoin(PositionEntity.class, "p", PositionEntity::getPositionId, PositionFavoritesEntity::getPositionId)
                            .leftJoin(UserEntity.class, "u", UserEntity::getUserId, PositionFavoritesEntity::getUserId)
                            .eq("position_favorites_id", positionFavoritesId));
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
    public ApiResponse<?> updateOne(PositionFavoritesEntity positionFavorites) {
        try {
            positionFavoritesDao.updateById(positionFavorites);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(List<String> ids) {
        PositionFavoritesEntity positionFavorites = new PositionFavoritesEntity();
        positionFavorites.setDelFlag("1");
        for (String id : ids) {
            positionFavorites.setPositionFavoritesId(id);
            try {
                positionFavoritesDao.updateById(positionFavorites);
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
                positionFavoritesDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }
}
