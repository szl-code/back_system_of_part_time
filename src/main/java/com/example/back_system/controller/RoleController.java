package com.example.back_system.controller;

import com.example.back_system.entity.RoleEntity;
import com.example.back_system.pojo.ApiResponse;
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
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody RoleEntity role) {
        return roleService.getPage(pageNum, pageSize, role);
    }

    /**
     * 条件查询角色数据
     * @param role 角色数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody RoleEntity role) {
        return roleService.getCondition(role);
    }

    /**
     * 按主键查询角色数据
     * @param roleId 角色ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getById/{roleId}")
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
     * @param delTime 删除时间
     * @param ids 需要删除的角色ID
     * @return ApiResponse<?>
     */
    @PutMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime, @RequestBody List<String> ids) {
        return roleService.deleteLogical(delTime,ids);
    }

    /**
     * 还原角色数据
     * @param ids 需要还原的角色ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/restore")
    public ApiResponse<?> restore(@RequestBody List<String> ids,@RequestParam String updateTime) {
        return roleService.restore(ids,updateTime);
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

    /**
     * 启用、停用角色数据
     *
     * @param ids    需要启用、停用的角色ID
     * @param status 启用或停用的状态
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/lockOrNot")
    public ApiResponse<?> lockOrNot(@RequestBody List<String> ids,
                                    @RequestParam String status,
                                    @RequestParam String updateTime) {
        return roleService.lockOrNot(ids, status, updateTime);
    }
}
