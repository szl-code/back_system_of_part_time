package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.RolePermissionEntity;
import com.example.back_system.entity.UserRoleEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.RolePermissionService;
import com.example.back_system.service.UserRoleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/userRole")
public class UserRoleController {

    @Resource
    private UserRoleService userRoleService;

    /**
     * 分页条件查询用户角色数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param userRole 用户角色数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody UserRoleEntity userRole) {
        return userRoleService.getPage(pageNum, pageSize, userRole);
    }

    /**
     * 条件查询用户角色数据
     * @param userRole 用户角色数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
    public ApiResponse<?> condition(@RequestBody UserRoleEntity userRole) {
        return userRoleService.getCondition(userRole);
    }

    /**
     * 添加用户角色数据
     * @param userRole 用户角色数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody UserRoleEntity userRole) {
        return userRoleService.addOne(userRole);
    }

//    /**
//     * 修改用户角色数据
//     * @param userRole 修改后的用户角色限数据
//     * @return ApiResponse<?>
//     */
//    @PutMapping("/update")
//    public ApiResponse<?> update(@RequestBody UserRoleEntity userRole) {
//        return userRoleService.updateOne(userRole);
//    }

    /**
     * 根据用户ID彻底删除用户角色数据
     * @param userIdList 需要删除的用户ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteByUserId")
    public ApiResponse<?> deleteByUserId(@RequestBody List<String> userIdList) {
        return userRoleService.deleteByUserId(userIdList);
    }

    /**
     * 根据角色ID彻底删除用户角色数据
     * @param roleIdList 需要删除的角色ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteByRoleId")
    public ApiResponse<?> deleteByRoleId(@RequestBody List<String> roleIdList) {
        return userRoleService.deleteByRoleId(roleIdList);
    }

    /**
     * 根据角色ID和用户ID彻底删除用户角色数据
     * @param ids 需要删除的角色ID和用户ID组合
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteById")
    public ApiResponse<?> deleteById(@RequestBody List<UserRoleEntity> ids) {
        return userRoleService.deleteByIds(ids);
    }

}
