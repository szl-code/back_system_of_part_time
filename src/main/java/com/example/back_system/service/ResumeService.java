package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.ResumeEntity;
import com.example.back_system.pojo.ApiResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.util.List;

public interface ResumeService extends IService<ResumeEntity> {

    /**
     /**
     * 分页条件查询简历数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param resume 简历数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, ResumeEntity resume);

    /**
     * 条件查询简历数据
     * @param resume 简历数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(ResumeEntity resume);

    /**
     * 按主键查询简历数据
     * @param resumeId 简历ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable resumeId);

    /**
     * 添加简历数据
     * @param resumeJson 简历数据
     * @param file 图片文件
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(String resumeJson, MultipartFile file);

    /**
     * 修改简历数据
     * @param resumeJson 修改后的简历数据
     * @param file 图片文件
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(String resumeJson, MultipartFile file);

    /**
     * 逻辑删除简历数据
     * @param delTime 删除时间
     * @param ids 需要删除的简历ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(String delTime, List<String> ids);

    /**
     * 还原简历数据
     * @param ids 需要还原的简历ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids, String updateTime);

    /**
     * 彻底删除简历数据
     * @param ids 需要删除的简历ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);

    /**
     * 当前用户添加简历
     * @param resumeJson 简历数据
     * @param file 图片文件
     * @return ApiResponse<?>
     */
    ApiResponse<?> addMyResume(String resumeJson,MultipartFile file);


}
