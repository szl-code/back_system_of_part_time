package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.NotificationEntity;
import com.example.back_system.entity.PermissionEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.NotificationService;
import com.example.back_system.service.PermissionService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/permission")
public class PermissionController {

    @Resource
    private PermissionService permissionService;

    /**
     * 分页条件查询权限数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param permission 权限数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody PermissionEntity permission) {
        return permissionService.getPage(pageNum, pageSize, permission);
    }

    /**
     * 条件查询权限数据
     * @param permission 权限数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
    public ApiResponse<?> condition(@RequestBody PermissionEntity permission) {
        return permissionService.getCondition(permission);
    }

    /**
     * 按主键查询权限数据
     * @param permissionId 权限ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{permissionId}")
    public ApiResponse<?> getById(@PathVariable Serializable permissionId) {
        return permissionService.getOneById(permissionId);
    }

    /**
     * 添加权限数据
     * @param permission 权限数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody PermissionEntity permission) {
        return permissionService.addOne(permission);
    }

    /**
     * 修改权限数据
     * @param permission 修改后的权限数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody PermissionEntity permission) {
        return permissionService.updateOne(permission);
    }

    /**
     * 逻辑删除权限数据
     * @param ids 需要删除的权限ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestBody List<String> ids) {
        return permissionService.deleteLogical(ids);
    }

    /**
     * 彻底删除权限数据
     * @param ids 需要删除的权限ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return permissionService.deleteCompletely(ids);
    }

}
