package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.PositionTypeDao;
import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionTypeDTO;
import com.example.back_system.service.PositionTypeService;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("positionTypeService")
public class PositionTypeServiceImpl extends ServiceImpl<PositionTypeDao, PositionTypeEntity> implements PositionTypeService {

    @Resource
    private PositionTypeDao positionTypeDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPageUnboxed(Integer pageNum, Integer pageSize, PositionTypeEntity positionType) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<PositionTypeEntity> page = new Page<>(pageNum, pageSize);
        try {
            // 查询分类
            Page<PositionTypeEntity> positionTypePage = positionTypeDao.selectPage(page, new QueryWrapper<>(positionType));
            return new ApiResponse<>(200, "查询成功", positionTypePage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(PositionTypeEntity positionType) {
        try {
            // 查询一级分类
            List<PositionTypeDTO> positionTypeDTOList = positionTypeDao.selectJoinList(PositionTypeDTO.class,
                    new MPJLambdaWrapper<>(positionType)
                            .selectAll(PositionTypeEntity.class)
                            .isNull("previous_id"));
            if(!positionTypeDTOList.isEmpty()) {
                // 拼接二级分类
                for (PositionTypeDTO positionTypeDTO : positionTypeDTOList) {
                    List<PositionTypeDTO> kidTypes = positionTypeDao.selectJoinList(PositionTypeDTO.class,
                            new MPJLambdaWrapper<PositionTypeEntity>()
                                    .selectAll(PositionTypeEntity.class)
                                    .eq("previous_id", positionTypeDTO.getPositionTypeId()));
                    positionTypeDTO.setKids(kidTypes);
                }
            }
            return new ApiResponse<>(200, "查询成功", positionTypeDTOList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getConditionSecond(PositionTypeEntity positionType) {
        try {
            // 查询二级分类
            List<PositionTypeEntity> positionTypeList = positionTypeDao.selectJoinList(PositionTypeEntity.class,
                    new MPJLambdaWrapper<>(positionType)
                            .isNotNull(PositionTypeEntity::getPreviousId));
            return new ApiResponse<>(200, "查询成功", positionTypeList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable positionTypeId) {
        try {
            PositionTypeEntity positionType = positionTypeDao.selectById(positionTypeId);
            return new ApiResponse<>(200, "查询成功", positionType);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(PositionTypeEntity positionType) {
        // 生成ID
        positionType.setPositionTypeId(snowflakeIdGenerator.generateId());
        positionType.setCreateBy(UserInformationUtil.userInformation().getUser().getUserId());
        try {
            positionTypeDao.insert(positionType);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(PositionTypeEntity positionType) {
        try {
            positionType.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
            positionTypeDao.updateById(positionType);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(String delTime,List<String> ids) {
        PositionTypeEntity positionType = new PositionTypeEntity();
        positionType.setDelFlag("1");
        positionType.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        positionType.setUpdateTime(LocalDateTime.parse(delTime));
        for (String id : ids) {
            positionType.setPositionTypeId(id);
            try {
                positionTypeDao.updateById(positionType);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids,String updateTime) {
        PositionTypeEntity positionType = new PositionTypeEntity();
        positionType.setDelFlag("0");
        positionType.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        positionType.setUpdateTime(LocalDateTime.parse(updateTime));
        for (String id : ids) {
            positionType.setPositionTypeId(id);
            try {
                positionTypeDao.updateById(positionType);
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
                positionTypeDao.deleteById(id);
                positionTypeDao.delete(new QueryWrapper<PositionTypeEntity>().eq("previous_id", id));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }

    @Override
    public ApiResponse<?> conditionFirst(PositionTypeEntity positionType) {
        try {
            // 查询一级分类
            List<PositionTypeEntity> positionTypeList = positionTypeDao.selectList(
                    new MPJLambdaWrapper<>(positionType)
                            .isNull(PositionTypeEntity::getPreviousId)
            );
            return new ApiResponse<>(200, "查询成功", positionTypeList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getAllTypeBoxed() {
        try {
            // 查询一级分类
            List<PositionTypeDTO> positionTypeDTOList = positionTypeDao.selectJoinList(PositionTypeDTO.class,
                    new MPJLambdaWrapper<PositionTypeEntity>()
                            .select(PositionTypeEntity::getPositionTypeId, PositionTypeEntity::getName)
                            .isNull("previous_id"));
            if(!positionTypeDTOList.isEmpty()) {
                // 拼接二级分类
                for (PositionTypeDTO positionTypeDTO : positionTypeDTOList) {
                    List<PositionTypeDTO> kidTypes = positionTypeDao.selectJoinList(PositionTypeDTO.class,
                            new MPJLambdaWrapper<PositionTypeEntity>()
                                    .select(PositionTypeEntity::getPositionTypeId, PositionTypeEntity::getName)
                                    .eq("previous_id", positionTypeDTO.getPositionTypeId()));
                    positionTypeDTO.setKids(kidTypes);
                }
            }
            return new ApiResponse<>(200, "查询成功", positionTypeDTOList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }
}
