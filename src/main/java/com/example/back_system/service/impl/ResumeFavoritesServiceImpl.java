package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.PositionFavoritesDao;
import com.example.back_system.dao.ResumeFavoritesDao;
import com.example.back_system.entity.*;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionFavoritesDTO;
import com.example.back_system.pojo.ResumeFavoritesDTO;
import com.example.back_system.service.ResumeFavoritesService;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@Service("resumeFavoritesService")
public class ResumeFavoritesServiceImpl extends ServiceImpl<ResumeFavoritesDao, ResumeFavoritesEntity> implements ResumeFavoritesService {

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private ResumeFavoritesDao resumeFavoritesDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(ResumeFavoritesDTO resumeFavorite) {
        ResumeFavoritesEntity map = modelMapper.map(resumeFavorite, ResumeFavoritesEntity.class);
        Page<ResumeFavoritesDTO> page = new Page<>(resumeFavorite.getPageNum(), resumeFavorite.getPageSize());
        try {
            Page<ResumeFavoritesDTO> resumeFavoritesPage = resumeFavoritesDao.selectJoinPage(page, ResumeFavoritesDTO.class,
                    new MPJLambdaWrapper<>(map)
                            .selectAll(ResumeFavoritesEntity.class)
                            .select("name", "sex", "tel", "email", "school", "major", "project_experiences", "campus_experiences", "position_interest")
                            .leftJoin(ResumeEntity.class, "position", ResumeEntity::getResumeId, ResumeFavoritesEntity::getResumeId));
            return new ApiResponse<>(200, "查询成功", resumeFavoritesPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(ResumeFavoritesDTO resumeFavorite) {
        ResumeFavoritesEntity map = modelMapper.map(resumeFavorite, ResumeFavoritesEntity.class);
        try {
            List<ResumeFavoritesDTO> resumeFavoritesList = resumeFavoritesDao.selectJoinList(ResumeFavoritesDTO.class,
                    new MPJLambdaWrapper<>(map)
                            .selectAll(ResumeFavoritesEntity.class)
                            .select("name", "sex", "tel", "email", "school", "major", "project_experiences", "campus_experiences", "position_interest")
                            .leftJoin(ResumeEntity.class, "position", ResumeEntity::getResumeId, ResumeFavoritesEntity::getResumeId));
            return new ApiResponse<>(200, "查询成功", resumeFavoritesList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable resumeFavoritesId) {
        try {
            ResumeFavoritesDTO resumeFavorites = resumeFavoritesDao.selectJoinOne(ResumeFavoritesDTO.class,
                    new MPJLambdaWrapper<ResumeFavoritesEntity>()
                            .selectAll(ResumeFavoritesEntity.class)
                            .select("name", "sex", "tel", "email", "school", "major", "project_experiences", "campus_experiences", "position_interest")
                            .leftJoin(ResumeEntity.class, "position", ResumeEntity::getResumeId, ResumeFavoritesEntity::getResumeId)
                            .eq("resume_favorites_id", resumeFavoritesId));
            return new ApiResponse<>(200, "查询成功", resumeFavorites);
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
    public ApiResponse<?> updateOne(ResumeFavoritesEntity resumeFavorites) {
        try {
            resumeFavoritesDao.updateById(resumeFavorites);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(List<String> ids) {
        ResumeFavoritesEntity resumeFavorites = new ResumeFavoritesEntity();
        resumeFavorites.setDelFlag("1");
        for (String id : ids) {
            resumeFavorites.setResumeFavoritesId(id);
            try {
                resumeFavoritesDao.updateById(resumeFavorites);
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
                resumeFavoritesDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }
}
