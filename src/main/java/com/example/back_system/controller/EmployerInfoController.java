package com.example.back_system.controller;

import com.example.back_system.entity.EmployerInfoEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.EmployerInfoService;
import org.springframework.web.bind.annotation.*;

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
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody EmployerInfoEntity employerInfo) {
        return employerInfoService.getPage(pageNum, pageSize, employerInfo);
    }

    /**
     * 条件查询雇主数据
     * @param employerInfo 雇主数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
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
     * @param employerInfo 雇主数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody EmployerInfoEntity employerInfo) {
        return employerInfoService.addOne(employerInfo);
    }

    /**
     * 修改雇主数据
     * @param employerInfo 修改后的雇主数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody EmployerInfoEntity employerInfo) {
        return employerInfoService.updateOne(employerInfo);
    }

    /**
     * 逻辑删除雇主数据
     * @param delTime 删除时间
     * @param ids 需要删除的雇主ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime, @RequestBody List<String> ids) {
        return employerInfoService.deleteLogical(delTime, ids);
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
}
