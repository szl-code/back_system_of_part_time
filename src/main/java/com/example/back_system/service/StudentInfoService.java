package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.back_system.entity.EmployerInfoEntity;
import com.example.back_system.entity.StudentInfoEntity;
import com.example.back_system.pojo.ApiResponse;

import java.io.Serializable;
import java.util.List;

public interface StudentInfoService extends IService<StudentInfoEntity> {

    /**
     * 分页条件查询学生数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param studentInfo 学生数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPage(Integer pageNum, Integer pageSize, StudentInfoEntity studentInfo);

    /**
     * 条件查询学生数据
     * @param studentInfo 学生数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(StudentInfoEntity studentInfo);

    /**
     * 按主键查询学生数据
     * @param studentInfoId 学生ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneById(Serializable studentInfoId);

    /**
     * 按用户ID查询学生数据
     * @param userId 用户ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> getOneByUserId(Serializable userId);

    /**
     * 添加学生数据
     * @param studentInfo 学生数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> addOne(StudentInfoEntity studentInfo);

    /**
     * 修改学生数据
     * @param studentInfo 修改后的学生数据
     * @return ApiResponse<?>
     */
    ApiResponse<?> updateOne(StudentInfoEntity studentInfo);

    /**
     * 逻辑删除学生数据
     * @param delTime 删除时间
     * @param ids 需要删除的学生ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(String delTime, List<String> ids);

    /**
     * 彻底删除学生数据
     * @param ids 需要删除的学生ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);
}
