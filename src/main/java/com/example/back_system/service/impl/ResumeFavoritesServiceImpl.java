package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.ResumeFavoritesDao;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.ResumeFavoriteDTO;
import com.example.back_system.service.ResumeFavoritesService;
import com.example.back_system.utils.ImageUtil;
import com.example.back_system.utils.UserInformationUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("resumeFavoritesService")
public class ResumeFavoritesServiceImpl extends ServiceImpl<ResumeFavoritesDao, ResumeFavoritesEntity> implements ResumeFavoritesService {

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
    public ApiResponse<?> getAllResumeFavorite() {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            List<ResumeFavoriteDTO> resumeFavoriteList = resumeFavoritesDao.selectJoinList(ResumeFavoriteDTO.class,
                    new MPJLambdaWrapper<ResumeFavoritesEntity>()
                            .selectAll(ResumeFavoritesEntity.class)
                            .select("name", "sex", "photo", "school", "major")
                            .leftJoin(ResumeEntity.class, ResumeEntity::getResumeId, ResumeFavoritesEntity::getResumeId)
                            .eq(ResumeFavoritesEntity::getUserId, userId));
            for (ResumeFavoriteDTO item : resumeFavoriteList) {
                item.setPhoto(ImageUtil.imagePathAccessible(item.getPhoto(),"resume"));
            }
            return new ApiResponse<>(200, "查询成功", resumeFavoriteList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Override
    public ApiResponse<?> deleteByResumeId(String resumeId) {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            resumeFavoritesDao.delete(new MPJLambdaWrapper<ResumeFavoritesEntity>()
                    .eq(ResumeFavoritesEntity::getResumeId,resumeId)
                    .eq(ResumeFavoritesEntity::getUserId,userId));
            return new ApiResponse<>(200, "删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "删除失败");
        }
    }

}
