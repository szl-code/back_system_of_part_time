package com.example.back_system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.back_system.entity.CommentEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.CommentService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;

@RestController
@RequestMapping("/comment")
public class CommentController {

    @Resource
    private CommentService commentService;

    /**
     * 分页条件查询评价数据
     * @return response
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> page(@RequestParam Integer pageNum, @RequestParam Integer pageSize) {
        Page<CommentEntity> page = new Page<>(pageNum, pageSize);
        return new ApiResponse<>(200, "查询成功", commentService.page(page));
    }

    /**
     * 条件查询评价数据
     * @return response
     */
    @GetMapping("/condition")
    public ApiResponse<?> app(@RequestParam Integer pageNum, @RequestParam Integer pageSize) {
        Page<CommentEntity> page = new Page<>(pageNum, pageSize);
        return new ApiResponse<>(200, "查询成功", commentService.page(page));
    }

    /**
     * 按主键查询评价数据
     * @param commentId 评价ID
     * @return response
     */
    @GetMapping("/condition/{commentId}")
    public ApiResponse<?> app(@PathVariable Serializable commentId) {
        Page<CommentEntity> page = new Page<>(1, 1);
        return new ApiResponse<>(200, "查询成功", commentService.page(page));
    }
}
