package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.EmployerInfoDao;
import com.example.back_system.dao.PositionDao;
import com.example.back_system.dao.PositionResumeDao;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionUserSendDTO;
import com.example.back_system.pojo.ResumePositionReceivedDTO;
import com.example.back_system.service.PositionResumeService;
import com.example.back_system.utils.ImageUtil;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.ArrayList;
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


    @Resource
    private PositionDao positionDao;
    @Resource
    private EmployerInfoDao employerInfoDao;
    @Resource
    private ModelMapper modelMapper;

    @Override
    public ApiResponse<?> getCurrentUserPositionSendCondition(PositionResumeEntity positionResume) {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            List<PositionResumeEntity> positionResumeList = positionResumeDao.selectList(
                    new MPJLambdaWrapper<>(positionResume).eq(PositionResumeEntity::getUserId, userId));
            List<PositionUserSendDTO> positionList = new ArrayList<>();
            for (PositionResumeEntity item : positionResumeList) {
                PositionEntity position = positionDao.selectById(item.getPositionId());
                EmployerInfoEntity employerInfo = employerInfoDao.selectOne(new MPJLambdaWrapper<EmployerInfoEntity>()
                        .eq(EmployerInfoEntity::getUserId, position.getUserId()));
                PositionUserSendDTO map = modelMapper.map(position, PositionUserSendDTO.class);
                map.setId(item.getId());
                map.setEmployerName(employerInfo.getName());
                map.setResumeId(item.getResumeId());
                map.setUserId(item.getUserId());
                map.setStatus(item.getStatus());
                map.setDeliverTime(item.getDeliverTime().toLocalTime().toString());
                positionList.add(map);
            }
            return new ApiResponse<>(200, "查询成功", positionList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> addOne(PositionResumeEntity positionResume) {
        try {
            positionResume.setId(snowflakeIdGenerator.generateId());
            positionResumeDao.insert(positionResume);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "添加失败");
        }
    }

    @Override
    public ApiResponse<?> getResumeCondition(PositionResumeEntity positionResume) {
        try {
            List<ResumePositionReceivedDTO> resumeList = positionResumeDao.selectJoinList(ResumePositionReceivedDTO.class,
                    new MPJLambdaWrapper<>(positionResume)
                            .selectAll(PositionResumeEntity.class)
                            .select("name", "sex", "photo", "school", "major")
                            .leftJoin(ResumeEntity.class, ResumeEntity::getResumeId, PositionResumeEntity::getResumeId)
            );
            for (ResumePositionReceivedDTO item : resumeList) {
                item.setPhoto(ImageUtil.imagePathAccessible(item.getPhoto(), "resume"));
            }
            return new ApiResponse<>(200, "查询成功", resumeList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Override
    public ApiResponse<?> updateById(String id, String status) {
        try {
            positionResumeDao.update(null, new LambdaUpdateWrapper<PositionResumeEntity>()
                    .set(PositionResumeEntity::getStatus,status)
                    .eq(PositionResumeEntity::getId,id));
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "修改失败");
        }
    }

}
