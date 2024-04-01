package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.entity.ResumeEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.PositionTypeService;
import com.example.back_system.service.ResumeService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/resume")
public class ResumeController {

    @Resource
    private ResumeService resumeService;

    /**
     * 分页条件查询简历数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param resume 简历数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody ResumeEntity resume) {
        return resumeService.getPage(pageNum, pageSize, resume);
    }

    /**
     * 条件查询简历数据
     * @param resume 简历数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
    public ApiResponse<?> condition(@RequestBody ResumeEntity resume) {
        return resumeService.getCondition(resume);
    }

    /**
     * 按主键查询简历数据
     * @param resumeId 简历ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{resumeId}")
    public ApiResponse<?> getById(@PathVariable Serializable resumeId) {
        return resumeService.getOneById(resumeId);
    }

    /**
     * 添加简历数据
     * @param resume 简历数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody ResumeEntity resume) {
        return resumeService.addOne(resume);
    }

    /**
     * 修改简历数据
     * @param resume 修改后的简历数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody ResumeEntity resume) {
        return resumeService.updateOne(resume);
    }

    /**
     * 逻辑删除简历数据
     * @param ids 需要删除的简历ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestBody List<String> ids) {
        return resumeService.deleteLogical(ids);
    }

    /**
     * 彻底删除简历数据
     * @param ids 需要删除的简历ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return resumeService.deleteCompletely(ids);
    }

}
