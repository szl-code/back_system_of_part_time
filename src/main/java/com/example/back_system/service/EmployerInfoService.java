package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.EmployerInfoEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.EmployerFilterDTO;
import org.springframework.web.multipart.MultipartFile;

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
     * 分页查询雇主数据（带字段和范围）
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param field    字段名称
     * @param range    值范围
     * @param employerInfo    查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageByRange(Integer pageNum, Integer pageSize, String field, List<String> range, String employerInfo);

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
     * @param employerInfoJson 雇主数据
     * @param fileList 图片文件列表
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(String employerInfoJson, MultipartFile[] fileList);

    /**
     * 修改雇主数据
     * @param employerInfoJson 修改后的雇主数据
     * @param fileList 图片文件列表
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(String employerInfoJson, MultipartFile[] fileList);

    /**
     * 同意雇主认证数据
     * @param employerInfoId 雇主ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> agree(String employerInfoId, String updateTime);

    /**
     * 拒绝雇主认证数据
     * @param employerInfoId 雇主ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> refuse(String employerInfoId, String updateTime);

    /**
     * 逻辑删除雇主数据
     * @param delTime 删除时间
     * @param ids 需要删除的雇主ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(String delTime, List<String> ids);

    /**
     * 还原雇主数据
     * @param ids 需要还原的雇主ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids, String updateTime);

    /**
     * 彻底删除雇主数据
     * @param ids 需要删除的雇主ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 当前登录用户提交雇主认证信息-无图片（小程序端使用）
     * @param employerInfo 雇主数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> currentUserEmployerCertificationSubmit1(EmployerInfoEntity employerInfo);
    /**
     * 当前登录用户提交雇主认证信息-仅图片（小程序端使用）
     * @param file 图片文件
     * @return ApiResponse<?>
     */
    ApiResponse<?> currentUserEmployerCertificationSubmit2(MultipartFile file);

    /**
     * 分页筛选雇主信息数据（小程序端）
     * @param filter 筛选条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageConditionMini(EmployerFilterDTO filter);
}
