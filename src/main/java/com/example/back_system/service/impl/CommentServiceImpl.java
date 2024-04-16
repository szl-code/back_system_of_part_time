package com.example.back_system.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.back_system.config.SnowflakeIdGenerator;
import com.example.back_system.dao.CommentDao;
import com.example.back_system.entity.CommentEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.CommentDTO;
import com.example.back_system.service.CommentService;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Service("commentService")
public class CommentServiceImpl extends ServiceImpl<CommentDao, CommentEntity> implements CommentService {

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private CommentDao commentDao;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Override
    public ApiResponse<?> getPage(CommentDTO commentDTO) {
        CommentEntity map = modelMapper.map(commentDTO, CommentEntity.class);
        Page<CommentDTO> page = new Page<>(commentDTO.getPageNum(), commentDTO.getPageSize());
        try {
            Page<CommentDTO> commentDTOPage = commentDao.selectJoinPage(page, CommentDTO.class,
                    new MPJLambdaWrapper<>(map)
                            .selectAll(CommentEntity.class)
                            .selectAs("user1", UserEntity::getNickname, CommentDTO::getStudentNickname)
                            .selectAs("user1", UserEntity::getAvatar, CommentDTO::getStudentAvatar)
                            .selectAs("user2", UserEntity::getNickname, CommentDTO::getEmployerNickname)
                            .selectAs("user2", UserEntity::getAvatar, CommentDTO::getEmployerAvatar)
                            .leftJoin(UserEntity.class, "user1", UserEntity::getUserId, CommentEntity::getStudentId)
                            .leftJoin(UserEntity.class, "user2", UserEntity::getUserId, CommentEntity::getEmployerId));
            return new ApiResponse<>(200, "查询成功", commentDTOPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getCondition(CommentDTO commentDTO) {
        CommentEntity map = modelMapper.map(commentDTO, CommentEntity.class);
        try {
            List<CommentDTO> commentDTOList = commentDao.selectJoinList(CommentDTO.class,
                    new MPJLambdaWrapper<>(map)
                            .selectAll(CommentEntity.class)
                            .selectAs("a", UserEntity::getNickname, CommentDTO::getStudentNickname)
                            .selectAs("a", UserEntity::getAvatar, CommentDTO::getStudentAvatar)
                            .selectAs("b", UserEntity::getNickname, CommentDTO::getEmployerNickname)
                            .selectAs("b", UserEntity::getAvatar, CommentDTO::getEmployerAvatar)
                            .leftJoin(UserEntity.class, "a", UserEntity::getUserId, CommentEntity::getStudentId)
                            .leftJoin(UserEntity.class, "b", UserEntity::getUserId, CommentEntity::getEmployerId));
            return new ApiResponse<>(200, "查询成功", commentDTOList);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> getOneById(Serializable commentId) {
        try {
            CommentDTO commentDTO = commentDao.selectJoinOne(CommentDTO.class,
                    new MPJLambdaWrapper<CommentEntity>()
                            .selectAll(CommentEntity.class)
                            .selectAs("a", UserEntity::getNickname, CommentDTO::getStudentNickname)
                            .selectAs("a", UserEntity::getAvatar, CommentDTO::getStudentAvatar)
                            .selectAs("b", UserEntity::getNickname, CommentDTO::getEmployerNickname)
                            .selectAs("b", UserEntity::getAvatar, CommentDTO::getEmployerAvatar)
                            .leftJoin(UserEntity.class, "a", UserEntity::getUserId, CommentEntity::getStudentId)
                            .leftJoin(UserEntity.class, "b", UserEntity::getUserId, CommentEntity::getEmployerId)
                            .eq("comment_id", commentId));
            return new ApiResponse<>(200, "查询成功", commentDTO);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> addOne(CommentEntity comment) {
        // 生成ID
        comment.setCommentId(snowflakeIdGenerator.generateId());
        try {
            commentDao.insert(comment);
            return new ApiResponse<>(200, "添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    @Override
    public ApiResponse<?> updateOne(CommentEntity comment) {
        try {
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
