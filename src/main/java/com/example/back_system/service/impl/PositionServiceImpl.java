package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.CommentDao;
import com.example.back_system.dao.PositionDao;
import com.example.back_system.entity.CommentEntity;
import com.example.back_system.entity.PositionEntity;
import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.CommentDTO;
import com.example.back_system.pojo.PositionDTO;
import com.example.back_system.service.PositionService;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("positionService")
public class PositionServiceImpl extends ServiceImpl<PositionDao, PositionEntity> implements PositionService {

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private PositionDao positionDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(PositionDTO positionDTO) {
        PositionEntity map = modelMapper.map(positionDTO, PositionEntity.class);
        Page<PositionDTO> page = new Page<>(positionDTO.getPageNum(), positionDTO.getPageSize());
        try {
            Page<PositionDTO> positionDTOPage = positionDao.selectJoinPage(page, PositionDTO.class,
                    new MPJLambdaWrapper<>(map)
                            .selectAll(PositionEntity.class)
                            .selectAs("type", PositionTypeEntity::getName, PositionDTO::getPositionTypeName)
                            .selectAs("user", UserEntity::getNickname, PositionDTO::getUserNickname)
                            .selectAs("user", UserEntity::getAvatar, PositionDTO::getUserAvatar)
                            .leftJoin(PositionTypeEntity.class, "type", PositionTypeEntity::getPositionTypeId, PositionEntity::getPositionType)
                            .leftJoin(UserEntity.class, "user", UserEntity::getUserId, PositionEntity::getUserId));
            return new ApiResponse<>(200, "查询成功", positionDTOPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(PositionDTO positionDTO) {
        PositionEntity map = modelMapper.map(positionDTO, PositionEntity.class);
        try {
            List<PositionDTO> positionDTOList = positionDao.selectJoinList(PositionDTO.class,
                    new MPJLambdaWrapper<>(map)
                            .selectAll(PositionEntity.class)
                            .selectAs("t1", PositionTypeEntity::getName, PositionDTO::getPositionTypeName)
                            .selectAs("u", UserEntity::getNickname, PositionDTO::getUserNickname)
                            .selectAs("u", UserEntity::getAvatar, PositionDTO::getUserAvatar)
                            .leftJoin(PositionTypeEntity.class, "t1", PositionTypeEntity::getPositionTypeId, PositionEntity::getPositionType)
                            .leftJoin(UserEntity.class, "u", UserEntity::getUserId, PositionEntity::getUserId));
            return new ApiResponse<>(200, "查询成功", positionDTOList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable positionId) {
        try {
            PositionDTO position = positionDao.selectJoinOne(PositionDTO.class,
                    new MPJLambdaWrapper<PositionEntity>()
                            .selectAll(PositionEntity.class)
                            .selectAs("t1", PositionTypeEntity::getName, PositionDTO::getPositionTypeName)
                            .selectAs("u", UserEntity::getNickname, PositionDTO::getUserNickname)
                            .selectAs("u", UserEntity::getAvatar, PositionDTO::getUserAvatar)
                            .leftJoin(PositionTypeEntity.class, "t1", PositionTypeEntity::getPositionTypeId, PositionEntity::getPositionType)
                            .leftJoin(UserEntity.class, "u", UserEntity::getUserId, PositionEntity::getUserId)
                            .eq("position_id", positionId));
            return new ApiResponse<>(200, "查询成功", position);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(PositionEntity position) {
        // 生成ID
        position.setPositionId(snowflakeIdGenerator.generateId());
        try {
            positionDao.insert(position);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(PositionEntity position) {
        try {
            positionDao.updateById(position);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(String delTime, List<String> ids) {
        PositionEntity position = new PositionEntity();
        position.setDelFlag("1");
        position.setUpdateTime(LocalDateTime.parse(delTime));
        for (String id : ids) {
            position.setPositionId(id);
            try {
                positionDao.updateById(position);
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
                positionDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }
}
