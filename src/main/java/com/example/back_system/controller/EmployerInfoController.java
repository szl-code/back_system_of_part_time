package com.example.back_system.controller;

import com.example.back_system.entity.EmployerInfoEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.EmployerFilterDTO;
import com.example.back_system.service.EmployerInfoService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/employerInfo")
public class EmployerInfoController {

    @Resource
    private EmployerInfoService employerInfoService;

    /**
     * 分页条件查询雇主数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param employerInfo 雇主数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody EmployerInfoEntity employerInfo) {
        return employerInfoService.getPage(pageNum, pageSize, employerInfo);
    }

    /**
     * 分页查询雇主数据（带字段和范围）
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param field    字段名称
     * @param range    值范围
     * @param employerInfo    查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/rangePage")
    public ApiResponse<?> rangePage(@RequestParam Integer pageNum,
                                    @RequestParam Integer pageSize,
                                    @RequestParam String field,
                                    @RequestParam List<String> range,
                                    @RequestParam String employerInfo) {
        return employerInfoService.getPageByRange(pageNum, pageSize, field, range,employerInfo);
    }

    /**
     * 条件查询雇主数据
     * @param employerInfo 雇主数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody EmployerInfoEntity employerInfo) {
        return employerInfoService.getCondition(employerInfo);
    }

    /**
     * 按主键查询雇主数据
     * @param employerInfoId 雇主ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getById/{employerInfoId}")
    public ApiResponse<?> getById(@PathVariable Serializable employerInfoId) {
        return employerInfoService.getOneById(employerInfoId);
    }

    /**
     * 按用户ID查询雇主数据
     * @param userId 用户ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getByUserId/{userId}")
    public ApiResponse<?> getByUserId(@PathVariable Serializable userId) {
        return employerInfoService.getOneByUserId(userId);
    }

    /**
     * 添加雇主数据
     * @param employerInfoJson 雇主数据
     * @param fileList 图片文件列表
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestParam("json") String employerInfoJson,
                              @RequestParam("files") MultipartFile[] fileList) {
        return employerInfoService.addOne(employerInfoJson, fileList);
    }

    /**
     * 修改雇主数据
     * @param employerInfoJson 修改后的雇主数据
     * @param fileList 图片文件列表
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestParam("json") String employerInfoJson,
                                 @RequestParam(value="files",required = false) MultipartFile[] fileList) {
        return employerInfoService.updateOne(employerInfoJson, fileList);
    }

    /**
     * 同意雇主认证数据
     * @param employerInfoId 雇主ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/agree")
    public ApiResponse<?> agree(@RequestParam String employerInfoId,
                                @RequestParam String updateTime) {
        return employerInfoService.agree(employerInfoId,updateTime);
    }

    /**
     * 拒绝雇主认证数据
     * @param employerInfoId 雇主ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/refuse")
    public ApiResponse<?> refuse(@RequestParam String employerInfoId,
                                 @RequestParam String updateTime) {
        return employerInfoService.refuse(employerInfoId,updateTime);
    }

    /**
     * 逻辑删除雇主数据
     * @param delTime 删除时间
     * @param ids 需要删除的雇主ID
     * @return ApiResponse<?>
     */
    @PutMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime, @RequestBody List<String> ids) {
        return employerInfoService.deleteLogical(delTime, ids);
    }

    /**
     * 还原雇主数据
     * @param ids 需要还原的雇主ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/restore")
    public ApiResponse<?> restore(@RequestBody List<String> ids,
                                  @RequestParam String updateTime) {
        return employerInfoService.restore(ids, updateTime);
    }

    /**
     * 彻底删除雇主数据
     * @param ids 需要删除的雇主ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return employerInfoService.deleteCompletely(ids);
    }

    /**
     * 当前登录用户提交雇主认证信息-无图片（小程序端使用）
     * @param employerInfo 雇主数据
     * @return ApiResponse<?>
     */
    @PostMapping("/certificationSubmit1")
    public ApiResponse<?> employerCertificationSubmit1(@RequestBody EmployerInfoEntity employerInfo) {
        return employerInfoService.currentUserEmployerCertificationSubmit1(employerInfo);
    }
    /**
     * 当前登录用户提交雇主认证信息-仅图片（小程序端使用）
     * @param file 图片文件
     * @return ApiResponse<?>
     */
    @PostMapping("/certificationSubmit2")
    public ApiResponse<?> employerCertificationSubmit2(@RequestParam("file") MultipartFile file) {
        return employerInfoService.currentUserEmployerCertificationSubmit2(file);
    }

    /**
     * 获取当前登录用户的雇主认证信息（小程序端使用）
     * @return ApiResponse<?>
     */
    @GetMapping("/myCertification")
    public ApiResponse<?> getMyCertification() {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        return employerInfoService.getOneByUserId(userId);
    }

    /**
     * 分页筛选雇主信息数据（小程序端）
     * @param filter 筛选条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageConditionMini")
    public ApiResponse<?> pageConditionMini(@RequestBody EmployerFilterDTO filter) {
        return employerInfoService.getPageConditionMini(filter);
    }

}
