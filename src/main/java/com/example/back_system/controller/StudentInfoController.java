package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.EmployerInfoEntity;
import com.example.back_system.entity.StudentInfoEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.EmployerInfoService;
import com.example.back_system.service.StudentInfoService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/studentInfo")
public class StudentInfoController {

    @Resource
    private StudentInfoService studentInfoService;

    /**
     * 分页条件查询学生数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param studentInfo 学生数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody StudentInfoEntity studentInfo) {
        return studentInfoService.getPage(pageNum, pageSize, studentInfo);
    }

    /**
     * 条件查询学生数据
     * @param studentInfo 学生数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
    public ApiResponse<?> condition(@RequestBody StudentInfoEntity studentInfo) {
        return studentInfoService.getCondition(studentInfo);
    }

    /**
     * 按主键查询学生数据
     * @param studentInfoId 学生ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getById/{studentInfoId}")
    public ApiResponse<?> getById(@PathVariable Serializable studentInfoId) {
        return studentInfoService.getOneById(studentInfoId);
    }

    /**
     * 按用户ID查询学生数据
     * @param userId 用户ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getByUserId/{userId}")
    public ApiResponse<?> getByUserId(@PathVariable Serializable userId) {
        return studentInfoService.getOneByUserId(userId);
    }

    /**
     * 添加学生数据
     * @param studentInfo 学生数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody StudentInfoEntity studentInfo) {
        return studentInfoService.addOne(studentInfo);
    }

    /**
     * 修改学生数据
     * @param studentInfo 修改后的学生数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody StudentInfoEntity studentInfo) {
        return studentInfoService.updateOne(studentInfo);
    }

    /**
     * 逻辑删除学生数据
     * @param delTime 删除时间
     * @param ids 需要删除的学生ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime, @RequestBody List<String> ids) {
        return studentInfoService.deleteLogical(delTime, ids);
    }

    /**
     * 彻底删除学生数据
     * @param ids 需要删除的学生ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return studentInfoService.deleteCompletely(ids);
    }
}
