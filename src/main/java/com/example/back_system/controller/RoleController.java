package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.PermissionEntity;
import com.example.back_system.entity.RoleEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.PermissionService;
import com.example.back_system.service.RoleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Resource
    private RoleService roleService;

    /**
     * 分页条件查询角色数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param role 角色数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody RoleEntity role) {
        return roleService.getPage(pageNum, pageSize, role);
    }

    /**
     * 条件查询角色数据
     * @param role 角色数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
    public ApiResponse<?> condition(@RequestBody RoleEntity role) {
        return roleService.getCondition(role);
    }

    /**
     * 按主键查询角色数据
     * @param roleId 角色ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{roleId}")
    public ApiResponse<?> getById(@PathVariable Serializable roleId) {
        return roleService.getOneById(roleId);
    }

    /**
     * 添加角色数据
     * @param role 角色数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody RoleEntity role) {
        return roleService.addOne(role);
    }

    /**
     * 修改角色数据
     * @param role 修改后的角色数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody RoleEntity role) {
        return roleService.updateOne(role);
    }

    /**
     * 逻辑删除角色数据
     * @param ids 需要删除的角色ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestBody List<String> ids) {
        return roleService.deleteLogical(ids);
    }

    /**
     * 彻底删除角色数据
     * @param ids 需要删除的角色ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return roleService.deleteCompletely(ids);
    }

}
