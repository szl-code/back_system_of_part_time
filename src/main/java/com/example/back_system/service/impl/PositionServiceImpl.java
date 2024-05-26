package com.example.back_system.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.PositionDao;
import com.example.back_system.dao.PositionFavoritesDao;
import com.example.back_system.dao.PositionResumeDao;
import com.example.back_system.dao.UserDao;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.*;
import com.example.back_system.service.PositionService;
import com.example.back_system.utils.CosineSimilarityUtils;
import com.example.back_system.utils.ImageUtil;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;

@Service("positionService")
public class PositionServiceImpl extends ServiceImpl<PositionDao, PositionEntity> implements PositionService {

    @Resource
    private PositionDao positionDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, PositionEntity position) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<PositionEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<PositionEntity> positionPage = positionDao.selectPage(page, new QueryWrapper<>(position));
            return new ApiResponse<>(200, "查询成功", positionPage);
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
        Page<PositionEntity> page = new Page<>(pageNum, pageSize);
        try {
            PositionEntity info = JSON.parseObject(position, PositionEntity.class);
            Page<PositionEntity> positionPage = positionDao.selectPage(page, new QueryWrapper<>(info).in(field, range));
            return new ApiResponse<>(200, "查询成功", positionPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(PositionEntity position) {
        try {
            List<PositionEntity> positionList = positionDao.selectList(new QueryWrapper<>(position));
            return new ApiResponse<>(200, "查询成功", positionList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable positionId) {
        try {
            PositionEntity position = positionDao.selectById(positionId);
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
        position.setCreateBy(UserInformationUtil.userInformation().getUser().getUserId());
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
        position.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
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
        position.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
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
        position.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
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

    @Resource
    private PositionFavoritesDao positionFavoritesDao;
    @Resource
    private PositionResumeDao positionResumeDao;

    @Override
    public ApiResponse<?> deleteCompletely(List<String> ids) {
        for (String id : ids) {
            try {
                positionDao.deleteById(id);
                positionFavoritesDao.delete(new LambdaQueryWrapper<PositionFavoritesEntity>()
                        .eq(PositionFavoritesEntity::getPositionId, id));
                positionResumeDao.delete(new LambdaQueryWrapper<PositionResumeEntity>()
                        .eq(PositionResumeEntity::getPositionId, id));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }


    @Override
    public ApiResponse<?> getPageConditionMini(PositionFilterDTO filter) {
        try {
            Page<SimplePositionDTO> page = new Page<>(filter.getPageNum(), filter.getPageSize());
            Page<SimplePositionDTO> positionPage = positionDao.selectJoinPage(page, SimplePositionDTO.class,
                    new MPJLambdaWrapper<>(PositionEntity.class)
                            .selectAll(PositionEntity.class)
                            .selectAs("e", EmployerInfoEntity::getName, SimplePositionDTO::getEmployerName)
                            .leftJoin(UserEntity.class, "u", UserEntity::getUserId, PositionEntity::getUserId)
                            .leftJoin(EmployerInfoEntity.class, "e", EmployerInfoEntity::getUserId, UserEntity::getUserId)
                            .like(!ObjectUtils.isEmpty(filter.getContext()), PositionEntity::getPositionName, filter.getContext())
                            .like(!ObjectUtils.isEmpty(filter.getRegion()), PositionEntity::getWorkAddress, filter.getRegion())
                            .eq(!ObjectUtils.isEmpty(filter.getPositionTypeId()), PositionEntity::getPositionType, filter.getPositionTypeId())
                            .eq(!ObjectUtils.isEmpty(filter.getEmployerType()), EmployerInfoEntity::getEmployerType, filter.getEmployerType())
                            .eq(!ObjectUtils.isEmpty(filter.getExperienceRequest()), PositionEntity::getExperienceRequest, filter.getExperienceRequest())
                            .eq(!ObjectUtils.isEmpty(filter.getDegreeRequest()), PositionEntity::getDegreeRequest, filter.getDegreeRequest())
                            .ge(!ObjectUtils.isEmpty(filter.getMinSalary()), PositionEntity::getMinSalary, filter.getMinSalary())
                            .le(!ObjectUtils.isEmpty(filter.getMaxSalary()), PositionEntity::getMaxSalary, filter.getMaxSalary())
                            .ge(!ObjectUtils.isEmpty(filter.getTimeInterval()), PositionEntity::getStartTime, filter.getTimeInterval())
                            .eq(PositionEntity::getStatus, "1")
                            .eq(PositionEntity::getDelFlag, "0"));
            return new ApiResponse<>(200, "查询成功", positionPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getPageConditionNearByMini(PositionFilter2DTO filter) {
        try {
            Page<SimplePositionDTO> page = new Page<>(filter.getPageNum(), filter.getPageSize());
            Page<SimplePositionDTO> positionPage = positionDao.selectJoinPage(page, SimplePositionDTO.class,
                    new MPJLambdaWrapper<>(PositionEntity.class)
                            .selectAll(PositionEntity.class)
                            .selectAs("st_distance_sphere(point(longitude, latitude),point(" + filter.getLongitude() + "," + filter.getLatitude() + "))",
                                    SimplePositionDTO::getDistance)
                            .selectAs("e", EmployerInfoEntity::getName, SimplePositionDTO::getEmployerName)
                            .leftJoin(UserEntity.class, "u", UserEntity::getUserId, PositionEntity::getUserId)
                            .leftJoin(EmployerInfoEntity.class, "e", EmployerInfoEntity::getUserId, UserEntity::getUserId)
                            .like(!ObjectUtils.isEmpty(filter.getContext()), PositionEntity::getPositionName, filter.getContext())
                            .eq(!ObjectUtils.isEmpty(filter.getPositionTypeId()), PositionEntity::getPositionType, filter.getPositionTypeId())
                            .eq(!ObjectUtils.isEmpty(filter.getEmployerType()), EmployerInfoEntity::getEmployerType, filter.getEmployerType())
                            .eq(!ObjectUtils.isEmpty(filter.getExperienceRequest()), PositionEntity::getExperienceRequest, filter.getExperienceRequest())
                            .eq(!ObjectUtils.isEmpty(filter.getDegreeRequest()), PositionEntity::getDegreeRequest, filter.getDegreeRequest())
                            .ge(!ObjectUtils.isEmpty(filter.getMinSalary()), PositionEntity::getMinSalary, filter.getMinSalary())
                            .le(!ObjectUtils.isEmpty(filter.getMaxSalary()), PositionEntity::getMaxSalary, filter.getMaxSalary())
                            .ge(!ObjectUtils.isEmpty(filter.getTimeInterval()), PositionEntity::getStartTime, filter.getTimeInterval())
                            .eq(PositionEntity::getStatus, "1")
                            .eq(PositionEntity::getDelFlag, "0")
                            .ge("st_distance_sphere(point(longitude, latitude),point(" + filter.getLongitude() + "," + filter.getLatitude() + "))", 0)
                            .le("st_distance_sphere(point(longitude, latitude),point(" + filter.getLongitude() + "," + filter.getLatitude() + "))", 20000)
                            .orderByAsc("distance")
            );
            return new ApiResponse<>(200, "查询成功", positionPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Resource
    private UserDao userDao;
    @Override
    public ApiResponse<?> getPageConditionRecommendedMini(PositionFilterDTO filter) {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            String positionInterest = userDao.selectById(userId).getPositionInterest();
            List<String> positionIdList = new ArrayList<>();
            if(!ObjectUtils.isEmpty(positionInterest) && !ObjectUtils.isEmpty(positionInterest.trim())) {
                List<PositionEntity> positionEntities = positionDao.selectList(new LambdaQueryWrapper<PositionEntity>()
                        .select(PositionEntity::getPositionId, PositionEntity::getPositionName, PositionEntity::getPositionDescription)
                        .eq(PositionEntity::getStatus, "1")
                        .eq(PositionEntity::getDelFlag, "0"));
                HashMap<String, Double> positionCosine = new HashMap<>();
                for (PositionEntity position : positionEntities) {
                    Double cosine = CosineSimilarityUtils.getCosine(position.getPositionName() + position.getPositionDescription(), positionInterest);
                    positionCosine.put(position.getPositionId(), cosine);
                }
                // 根据余弦相似度从大到小排序
                List<Map.Entry<String, Double>> list = new ArrayList<>(positionCosine.entrySet());
                list.sort((o1, o2) -> o2.getValue().compareTo(o1.getValue()));
                for (Map.Entry<String, Double> item : list) {
                    if(item.getValue() > 0) {
                        positionIdList.add(item.getKey());
                    }
                }
            }
            // 分页条件查询兼职
            Page<SimplePositionDTO> page = new Page<>(filter.getPageNum(), filter.getPageSize());
            Page<SimplePositionDTO> positionPage = positionDao.selectJoinPage(page, SimplePositionDTO.class,
                    new MPJLambdaWrapper<>(PositionEntity.class)
                            .selectAll(PositionEntity.class)
                            .selectAs("e", EmployerInfoEntity::getName, SimplePositionDTO::getEmployerName)
                            .leftJoin(UserEntity.class, "u", UserEntity::getUserId, PositionEntity::getUserId)
                            .leftJoin(EmployerInfoEntity.class, "e", EmployerInfoEntity::getUserId, UserEntity::getUserId)
                            .like(!ObjectUtils.isEmpty(filter.getContext()), PositionEntity::getPositionName, filter.getContext())
                            .eq(!ObjectUtils.isEmpty(filter.getPositionTypeId()), PositionEntity::getPositionType, filter.getPositionTypeId())
                            .eq(!ObjectUtils.isEmpty(filter.getEmployerType()), EmployerInfoEntity::getEmployerType, filter.getEmployerType())
                            .eq(!ObjectUtils.isEmpty(filter.getExperienceRequest()), PositionEntity::getExperienceRequest, filter.getExperienceRequest())
                            .eq(!ObjectUtils.isEmpty(filter.getDegreeRequest()), PositionEntity::getDegreeRequest, filter.getDegreeRequest())
                            .ge(!ObjectUtils.isEmpty(filter.getMinSalary()), PositionEntity::getMinSalary, filter.getMinSalary())
                            .le(!ObjectUtils.isEmpty(filter.getMaxSalary()), PositionEntity::getMaxSalary, filter.getMaxSalary())
                            .ge(!ObjectUtils.isEmpty(filter.getTimeInterval()), PositionEntity::getStartTime, filter.getTimeInterval())
                            .eq(PositionEntity::getStatus, "1")
                            .eq(PositionEntity::getDelFlag, "0")
                            .in(!positionIdList.isEmpty(),PositionEntity::getPositionId, positionIdList)
            );
            return new ApiResponse<>(200, "查询成功", positionPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deletePositionPublish(String positionId, String delTime) {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        PositionEntity position = positionDao.selectOne(new MPJLambdaWrapper<PositionEntity>()
                .eq(PositionEntity::getUserId, userId)
                .eq(PositionEntity::getPositionId, positionId));
        if (ObjectUtils.isEmpty(position)) {
            return new ApiResponse<>(300, "兼职不存在");
        }
        try {
            positionDao.update(null, new LambdaUpdateWrapper<PositionEntity>()
                    .set(PositionEntity::getDelFlag, "1")
                    .set(PositionEntity::getUpdateBy, userId)
                    .set(PositionEntity::getUpdateTime, LocalDateTime.parse(delTime))
                    .eq(PositionEntity::getPositionId, positionId));
            return new ApiResponse<>(200, "删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "删除失败");
        }
    }

    @Override
    public ApiResponse<?> getSimplePositionById(Serializable positionId) {
        try {
            SimplePositionDTO position = positionDao.selectJoinOne(SimplePositionDTO.class,
                    new MPJLambdaWrapper<>(PositionEntity.class)
                            .selectAll(PositionEntity.class)
                            .selectAs("e", EmployerInfoEntity::getName, SimplePositionDTO::getEmployerName)
                            .leftJoin(UserEntity.class, "u", UserEntity::getUserId, PositionEntity::getUserId)
                            .leftJoin(EmployerInfoEntity.class, "e", EmployerInfoEntity::getUserId, UserEntity::getUserId)
                            .eq(PositionEntity::getPositionId, positionId));
            return new ApiResponse<>(200, "查询成功", position);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getPublisherById(Serializable positionId) {
        try {
            ChatListDTO simpleUser = positionDao.selectJoinOne(ChatListDTO.class,
                    new MPJLambdaWrapper<PositionEntity>()
                            .selectAs(UserEntity::getUserId, ChatListDTO::getOppositeId)
                            .selectAs(UserEntity::getAvatar, ChatListDTO::getOppositeAvatar)
                            .selectAs(UserEntity::getNickname, ChatListDTO::getOppositeNickname)
                            .leftJoin(UserEntity.class, UserEntity::getUserId, PositionEntity::getUserId)
                            .eq(PositionEntity::getPositionId, positionId));
            simpleUser.setOppositeAvatar(ImageUtil.imagePathAccessible(simpleUser.getOppositeAvatar(), "user"));
            return new ApiResponse<>(200, "查询成功", simpleUser);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

}
