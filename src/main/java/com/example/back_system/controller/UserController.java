package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.RoleEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.RoleService;
import com.example.back_system.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    /**
     * 分页条件查询用户数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param user 用户数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody UserEntity user) {
        return userService.getPage(pageNum, pageSize, user);
    }

    /**
     * 条件查询用户数据
     * @param user 用户数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
    public ApiResponse<?> condition(@RequestBody UserEntity user) {
        return userService.getCondition(user);
    }

    /**
     * 按主键查询用户数据
     * @param userId 用户ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{userId}")
    public ApiResponse<?> getById(@PathVariable Serializable userId) {
        return userService.getOneById(userId);
    }

    /**
     * 添加用户数据
     * @param user 用户数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody UserEntity user) {
        return userService.addOne(user);
    }

    /**
     * 修改用户数据
     * @param user 修改后的用户数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody UserEntity user) {
        return userService.updateOne(user);
    }

    /**
     * 逻辑删除用户数据
     * @param ids 需要删除的用户ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestBody List<String> ids) {
        return userService.deleteLogical(ids);
    }

    /**
     * 彻底删除用户数据
     * @param ids 需要删除的用户ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return userService.deleteCompletely(ids);
    }

}
