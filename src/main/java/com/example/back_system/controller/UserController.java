package com.example.back_system.controller;

import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.UserService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param user     用户数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody UserEntity user) {
        return userService.getPage(pageNum, pageSize, user);
    }

    /**
     * 条件查询用户数据
     *
     * @param user 用户数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody UserEntity user) {
        return userService.getCondition(user);
    }

    /**
     * 按主键查询用户数据
     *
     * @param userId 用户ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{userId}")
    public ApiResponse<?> getById(@PathVariable Serializable userId) {
        return userService.getOneById(userId);
    }

    /**
     * 添加未认证用户
     *
     * @param userJson 用户数据
     * @param file     用户头像文件
     * @return ApiResponse<?>
     */
    @PostMapping("/unverifiedUserAdd")
    public ApiResponse<?> unverifiedUserAdd(@RequestParam("user") String userJson,
                              @RequestParam("file") MultipartFile file) {
        return userService.unverifiedUserAdd(userJson, file);
    }

    /**
     * 添加审核员用户
     *
     * @param userJson 用户数据
     * @param file     用户头像文件
     * @return ApiResponse<?>
     */
    @PostMapping("/auditorUserAdd")
    public ApiResponse<?> auditorUserAdd(@RequestParam("user") String userJson,
                                            @RequestParam("file") MultipartFile file) {
        return userService.auditorUserAdd(userJson, file);
    }

    /**
     * 修改用户数据
     *
     * @param userJson 修改后的用户数据
     * @param file     用户头像文件
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestParam("user") String userJson,
                                 @RequestParam("file") MultipartFile file) {
        return userService.updateOne(userJson, file);
    }

    /**
     * 逻辑删除用户数据
     * @param delTime 删除时间
     * @param ids 需要删除的用户ID
     * @return ApiResponse<?>
     */
    @PutMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime,
                                        @RequestBody List<String> ids) {
        return userService.deleteLogical(delTime, ids);
    }

    /**
     * 彻底删除用户数据
     *
     * @param ids 需要删除的用户ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return userService.deleteCompletely(ids);
    }

    /**
     * 启用、停用用户数据（针对无认证信息或已认证的用户）
     *
     * @param ids    需要启用、停用的用户ID
     * @param status 启用或停用的状态
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/lockOrNot")
    public ApiResponse<?> lockOrNot(@RequestBody List<String> ids,
                                    @RequestParam String status,
                                    @RequestParam String updateTime) {
        return userService.lockOrNot(ids, status, updateTime);
    }

    /**
     * 还原用户数据
     * @param ids 需要还原的用户ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/restore")
    public ApiResponse<?> restore(@RequestBody List<String> ids,
                                  @RequestParam String updateTime) {
        return userService.restore(ids, updateTime);
    }

    /**
     * 获取当前用户的信息
     *
     * @return ApiResponse<?>
     */
    @GetMapping("/userInformation")
    public ApiResponse<?> getCurrenUser() {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        return userService.getOneById(userId);
    }

    /**
     * 修改当前登录的用户的头像
     *
     * @param multipartFile 头像文件
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/updateImage")
    public ApiResponse<?> updateImage(@RequestParam("file") MultipartFile multipartFile,
                                      @RequestParam String updateTime) {
        return userService.updateImage(multipartFile,updateTime);
    }

    /**
     * 修改当前登录的用户的头像（小程序端使用）
     *
     * @param multipartFile 头像文件
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PostMapping("/updateImageMiniProgram")
    public ApiResponse<?> updateImageMiniProgram(@RequestParam("file") MultipartFile multipartFile,
                                                 @RequestParam String updateTime) {
        return userService.updateImage(multipartFile,updateTime);
    }

    /**
     * 修改当前登录的用户信息（小程序端使用）
     *
     * @param user 用户信息
     * @return ApiResponse<?>
     */
    @PutMapping("/updateCurrentUserInfoMiniProgram")
    public ApiResponse<?> updateCurrentUserInfoMiniProgram(@RequestBody UserEntity user) {
        return userService.updateCurrentUserInfo(user);
    }

    /**
     * 修改当前登录的用户密码
     * @param password 原密码
     * @param newPassword 新密码
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/updatePassword")
    public ApiResponse<?> updatePassword(@RequestParam String password,
                                         @RequestParam  String newPassword,
                                         @RequestParam String updateTime) {
        return userService.updatePassword(password, newPassword, updateTime);
    }

    /**
     * 更新当前登录的用户在redis中的缓存信息
     * @return ApiResponse<?>
     */
    @GetMapping("/refresh")
    public ApiResponse<?> refresh() {
        return userService.refresh();
    }

    /**
     * 根据用户id获取用户简单信息
     * @param userId 用户ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getSimpleUser")
    public ApiResponse<?> getSimpleUser(@RequestParam String userId) {
        return userService.getSimpleUser(userId);
    }
}
