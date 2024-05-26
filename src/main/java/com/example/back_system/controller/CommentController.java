package com.example.back_system.controller;

import com.example.back_system.entity.CommentEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.CommentService;
import com.example.back_system.utils.UserInformationUtil;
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
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param comment 评价数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody CommentEntity comment) {
        return commentService.getPage(pageNum, pageSize, comment);
    }

    /**
     * 条件查询评价数据
     * @param comment 评价数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody CommentEntity comment) {
        return commentService.getCondition(comment);
    }

    /**
     * 按主键查询评价数据
     * @param commentId 评价ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getOne/{commentId}")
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
    @PutMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime, @RequestBody List<String> ids) {
        return commentService.deleteLogical(delTime, ids);
    }

    /**
     * 还原评价数据
     * @param ids 需要还原的评价ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/restore")
    public ApiResponse<?> restore(@RequestBody List<String> ids,
                                  @RequestParam String updateTime) {
        return commentService.restore(ids, updateTime);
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

    /**
     * 学生用户添加评价数据
     * @param comment 评价数据
     * @return ApiResponse<?>
     */
    @PostMapping("/publishComment")
    public ApiResponse<?> publishComment(@RequestBody CommentEntity comment) {
        comment.setStudentUserId(UserInformationUtil.userInformation().getUser().getUserId());
        return commentService.addOne(comment);
    }

}
