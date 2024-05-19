package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.CommentDao;
import com.example.back_system.dao.EmployerInfoDao;
import com.example.back_system.entity.CommentEntity;
import com.example.back_system.entity.EmployerInfoEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.CommentService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("commentService")
public class CommentServiceImpl extends ServiceImpl<CommentDao, CommentEntity> implements CommentService {

    @Resource
    private CommentDao commentDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(Integer pageNum, Integer pageSize, CommentEntity comment) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<CommentEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<CommentEntity> commentPage = commentDao.selectPage(page, new QueryWrapper<>(comment));
            return new ApiResponse<>(200, "查询成功", commentPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Override
    public ApiResponse<?> getCondition(CommentEntity comment) {
        try {
            List<CommentEntity> commentList = commentDao.selectList(new QueryWrapper<>(comment)
                    .orderByDesc("create_time"));
            return new ApiResponse<>(200, "查询成功", commentList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable commentId) {
        try {
            CommentEntity comment = commentDao.selectById(commentId);
            return new ApiResponse<>(200, "查询成功", comment);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "查询失败");
        }
    }

    @Resource
    private EmployerInfoDao employerInfoDao;

    @Override
    public ApiResponse<?> addOne(CommentEntity comment) {
        // 生成ID
        comment.setCommentId(snowflakeIdGenerator.generateId());
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            comment.setCreateBy(userId);
            commentDao.insert(comment);
            // 评价添加成功后，更新雇主信息的评价数据
            EmployerInfoEntity employerInfo = employerInfoDao.selectById(comment.getEmployerInfoId());
            Double score = ObjectUtils.isEmpty(employerInfo.getScore()) ? Double.valueOf(0.0) : employerInfo.getScore();
            Integer commentNumber = employerInfo.getCommentNumber();
            score = (score * commentNumber + comment.getScore()) / (commentNumber + 1);
            commentNumber++;
            employerInfoDao.update(null, new LambdaUpdateWrapper<EmployerInfoEntity>()
                    .set(EmployerInfoEntity::getScore, score)
                    .set(EmployerInfoEntity::getCommentNumber, commentNumber)
                    .set(EmployerInfoEntity::getUpdateTime, comment.getCreateTime())
                    .eq(EmployerInfoEntity::getEmployerInfoId, employerInfo.getEmployerInfoId()));
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "添加失败");
        }
    }

    @Override
    public ApiResponse<?> updateOne(CommentEntity comment) {
        try {
            String userId = UserInformationUtil.userInformation().getUser().getUserId();
            comment.setUpdateBy(userId);
            commentDao.updateById(comment);
            return new ApiResponse<>(200, "修改成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> deleteLogical(String delTime, List<String> ids) {
        CommentEntity commentEntity = new CommentEntity();
        commentEntity.setDelFlag("1");
        commentEntity.setUpdateTime(LocalDateTime.parse(delTime));
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        commentEntity.setUpdateBy(userId);
        for (String id : ids) {
            commentEntity.setCommentId(id);
            try {
                commentDao.updateById(commentEntity);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "逻辑删除成功");
    }

    @Override
    public ApiResponse<?> restore(List<String> ids, String updateTime) {
        CommentEntity commentEntity = new CommentEntity();
        commentEntity.setDelFlag("0");
        commentEntity.setUpdateTime(LocalDateTime.parse(updateTime));
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        commentEntity.setUpdateBy(userId);
        for (String id : ids) {
            commentEntity.setCommentId(id);
            try {
                commentDao.updateById(commentEntity);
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
                commentDao.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
                return new ApiResponse<>(300, "服务器异常，删除未全部完成");
            }
        }
        return new ApiResponse<>(200, "彻底删除成功");
    }
}
