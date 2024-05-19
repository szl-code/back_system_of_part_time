package com.example.back_system.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.PositionResumeDao;
import com.example.back_system.dao.ResumeDao;
import com.example.back_system.dao.ResumeFavoritesDao;
import com.example.back_system.entity.PositionResumeEntity;
import com.example.back_system.entity.ResumeEntity;
import com.example.back_system.entity.ResumeFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.ResumeService;
import com.example.back_system.utils.ImageUtil;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("resumeService")
public class ResumeServiceImpl extends ServiceImpl<ResumeDao, ResumeEntity> implements ResumeService {

    @Resource
    private ResumeDao resumeDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, ResumeEntity resume) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<ResumeEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<ResumeEntity> resumePage = resumeDao.selectPage(page, new QueryWrapper<>(resume));
            if(!resumePage.getRecords().isEmpty()) {
                for (ResumeEntity record : resumePage.getRecords()) {
                    record.setPhoto(ImageUtil.imagePathAccessible(record.getPhoto(),"resume"));
                }
            }
            return new ApiResponse<>(200, "查询成功", resumePage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(ResumeEntity resume) {
        try {
            List<ResumeEntity> resumeList = resumeDao.selectList(new QueryWrapper<>(resume));
            if(!resumeList.isEmpty()) {
                for (ResumeEntity item : resumeList) {
                    item.setPhoto(ImageUtil.imagePathAccessible(item.getPhoto(),"resume"));
                }
            }
            return new ApiResponse<>(200, "查询成功", resumeList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable resumeId) {
        try {
            ResumeEntity resume = resumeDao.selectById(resumeId);
            if(!ObjectUtils.isEmpty(resume)) {
                resume.setPhoto(ImageUtil.imagePathAccessible(resume.getPhoto(),"resume"));
            }
            return new ApiResponse<>(200, "查询成功", resume);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(String resumeJson, MultipartFile file) {
        try {
            ResumeEntity resume = JSON.parseObject(resumeJson, ResumeEntity.class);
            // 生成ID
            resume.setResumeId(snowflakeIdGenerator.generateId());
            String photo = ImageUtil.imageHandler(file, resume.getResumeId(), "resume");
            resume.setPhoto(photo);
            resume.setCreateBy(UserInformationUtil.userInformation().getUser().getUserId());
            resumeDao.insert(resume);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(String resumeJson, MultipartFile file) {
        try {
            ResumeEntity resume = JSON.parseObject(resumeJson, ResumeEntity.class);
            if(!file.isEmpty()) {
                String photo = ImageUtil.imageHandler(file, resume.getResumeId(), "resume");
                resume.setPhoto(photo);
            }
            resume.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
            resumeDao.updateById(resume);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(String delTime, List<String> ids) {
        ResumeEntity resume = new ResumeEntity();
        resume.setDelFlag("1");
        resume.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        resume.setUpdateTime(LocalDateTime.parse(delTime));
        for (String id : ids) {
            resume.setResumeId(id);
            try {
                resumeDao.updateById(resume);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids, String updateTime) {
        ResumeEntity resume = new ResumeEntity();
        resume.setDelFlag("0");
        resume.setUpdateBy(UserInformationUtil.userInformation().getUser().getUserId());
        resume.setUpdateTime(LocalDateTime.parse(updateTime));
        for (String id : ids) {
            resume.setResumeId(id);
            try {
                resumeDao.updateById(resume);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，还原未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Resource
    private ResumeFavoritesDao resumeFavoritesDao;
    @Resource
    private PositionResumeDao positionResumeDao;
    @Override
    public ApiResponse<?> deleteCompletely(List<String> ids) {
        for (String id : ids) {
            try {
                resumeDao.deleteById(id);
                resumeFavoritesDao.delete(new LambdaQueryWrapper<ResumeFavoritesEntity>()
                        .eq(ResumeFavoritesEntity::getResumeId, id));
                positionResumeDao.delete(new LambdaQueryWrapper<PositionResumeEntity>()
                        .eq(PositionResumeEntity::getResumeId, id));
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }



    @Override
    public ApiResponse<?> addMyResume(String resumeJson, MultipartFile file) {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            ResumeEntity resume = JSON.parseObject(resumeJson, ResumeEntity.class);
            // 生成ID
            resume.setUserId(userId);
            resume.setResumeId(snowflakeIdGenerator.generateId());
            String photo = ImageUtil.imageHandler(file, resume.getResumeId(), "resume");
            resume.setPhoto(photo);
            resume.setCreateBy(userId);
            resumeDao.insert(resume);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }
}
