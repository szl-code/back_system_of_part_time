package com.example.back_system.service;

import com.baomidou.mybatisplus.extension.service.IService;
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
     * 分页条件查询学生数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param field    字段名称
     * @param range    值范围
     * @param studentInfo    查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getPageByRange(Integer pageNum, Integer pageSize, String field, List<String> range,String studentInfo);

    /**
     * 条件查询学生数据
     * @param studentInfo 学生数据查询条件
     * @return ApiResponse<?>
     */
    ApiResponse<?> getCondition(StudentInfoEntity studentInfo);

    /**
     * 查询学生数据（带字段和范围）
     *
     * @param field    字段名称
     * @param range    值范围
     * @return ApiResponse<?>
     */
    ApiResponse<?> getListByRange(String field, List<String> range);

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
     * 同意学生认证数据
     * @param studentInfoId 学生ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> agree(String studentInfoId, String updateTime);

    /**
     * 拒绝学生认证数据
     * @param studentInfoId 学生ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> refuse(String studentInfoId, String updateTime);

    /**
     * 逻辑删除学生数据
     * @param delTime 删除时间
     * @param ids 需要删除的学生ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteLogical(String delTime, List<String> ids);

    /**
     * 还原学生数据
     * @param ids 需要还原的学生ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    ApiResponse<?> restore(List<String> ids, String updateTime);

    /**
     * 彻底删除学生数据
     * @param ids 需要删除的学生ID
     * @return ApiResponse<?>
     */
    ApiResponse<?> deleteCompletely(List<String> ids);
}
