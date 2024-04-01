package com.example.back_system.controller;

import com.example.back_system.entity.CommentEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.CommentDTO;
import com.example.back_system.service.CommentService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {

    @Resource
    private CommentService commentService;

    /**
     * 分页条件查询评价数据
     * @param commentDTO 评价数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestBody CommentDTO commentDTO) {
        return commentService.getPage(commentDTO);
    }

    /**
     * 条件查询评价数据
     * @param commentDTO 评价数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
    public ApiResponse<?> condition(@RequestBody CommentDTO commentDTO) {
        return commentService.getCondition(commentDTO);
    }

    /**
     * 按主键查询评价数据
     * @param commentId 评价ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{commentId}")
    public ApiResponse<?> getById(@PathVariable Serializable commentId) {
        return commentService.getOneById(commentId);
    }

    /**
     * 添加评价数据
     * @param comment 评价数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody CommentEntity comment) {
        return commentService.addOne(comment);
    }

    /**
     * 修改评价数据
     * @param comment 修改后的评价数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody CommentEntity comment) {
        return commentService.updateOne(comment);
    }

    /**
     * 逻辑删除评价数据
     * @param delTime 删除时间
     * @param ids 需要删除的评价ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime, @RequestBody List<String> ids) {
        return commentService.deleteLogical(delTime, ids);
    }

    /**
     * 彻底删除评价数据
     * @param ids 需要删除的评价ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return commentService.deleteCompletely(ids);
    }


}
