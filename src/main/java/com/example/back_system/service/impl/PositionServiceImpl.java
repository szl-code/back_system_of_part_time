package com.example.back_system.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.PositionDao;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionDTO;
import com.example.back_system.service.PositionService;
import com.example.back_system.utils.ImageUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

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
            if(!positionDTOPage.getRecords().isEmpty()) {
                for (PositionDTO dto : positionDTOPage.getRecords()) {
                    dto.setUserAvatar(ImageUtil.imagePathAccessible(dto.getUserAvatar(),"user"));
                }
            }
            return new ApiResponse<>(200, "查询成功", positionDTOPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getPageByRange(Integer pageNum, Integer pageSize, String field,
                                         List<String> range, String position) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<PositionDTO> page = new Page<>(pageNum, pageSize);
        try {
            PositionEntity info = JSON.parseObject(position, PositionEntity.class);
            Page<PositionDTO> positionDTOPage = positionDao.selectJoinPage(page, PositionDTO.class,
                    new MPJLambdaWrapper<>(info)
                            .selectAll(PositionEntity.class)
                            .selectAs("type2", PositionTypeEntity::getName, PositionDTO::getPositionTypeName)
                            .selectAs("user2", UserEntity::getNickname, PositionDTO::getUserNickname)
                            .selectAs("user2", UserEntity::getAvatar, PositionDTO::getUserAvatar)
                            .leftJoin(PositionTypeEntity.class, "type2", PositionTypeEntity::getPositionTypeId, PositionEntity::getPositionType)
                            .leftJoin(UserEntity.class, "user2", UserEntity::getUserId, PositionEntity::getUserId)
                            .in("t."+field,range));
            if(!positionDTOPage.getRecords().isEmpty()) {
                for (PositionDTO dto : positionDTOPage.getRecords()) {
                    dto.setUserAvatar(ImageUtil.imagePathAccessible(dto.getUserAvatar(),"user"));
                }
            }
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
            if(!positionDTOList.isEmpty()) {
                for (PositionDTO dto : positionDTOList) {
                    dto.setUserAvatar(ImageUtil.imagePathAccessible(dto.getUserAvatar(),"user"));
                }
            }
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
            if(!ObjectUtils.isEmpty(position)) {
                position.setUserAvatar(ImageUtil.imagePathAccessible(position.getUserAvatar(),"user"));
            }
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
    public ApiResponse<?> restore(List<String> ids, String updateTime) {
        PositionEntity position = new PositionEntity();
        position.setDelFlag("0");
        position.setUpdateTime(LocalDateTime.parse(updateTime));
        for (String id : ids) {
            position.setPositionId(id);
            try {
                positionDao.updateById(position);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，还原未全部完成");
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
