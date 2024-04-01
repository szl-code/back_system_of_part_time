package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.EmployerInfoEntity;
import com.example.back_system.pojo.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;

public interface EmployerInfoService extends IService<EmployerInfoEntity> {

    /**
     * 分页条件查询雇主数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param employerInfo 雇主数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, EmployerInfoEntity employerInfo);

    /**
     * 条件查询雇主数据
     * @param employerInfo 雇主数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(EmployerInfoEntity employerInfo);

    /**
     * 按主键查询雇主数据
     * @param employerInfoId 雇主ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable employerInfoId);

    /**
     * 按用户ID查询雇主数据
     * @param userId 用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneByUserId(Serializable userId);

    /**
     * 添加雇主数据
     * @param employerInfo 雇主数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(EmployerInfoEntity employerInfo);

    /**
     * 修改雇主数据
     * @param employerInfo 修改后的雇主数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(EmployerInfoEntity employerInfo);
    /**
     * 逻辑删除雇主数据
     * @param delTime 删除时间
     * @param ids 需要删除的雇主ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(String delTime, List<String> ids);

    /**
     * 彻底删除雇主数据
     * @param ids 需要删除的雇主ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);
}
