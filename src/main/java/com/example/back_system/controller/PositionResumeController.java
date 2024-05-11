package com.example.back_system.controller;

import com.example.back_system.entity.PositionResumeEntity;
import com.example.back_system.entity.ResumeFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.PositionResumeService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/positionResume")
public class PositionResumeController {

    @Resource
    private PositionResumeService positionResumeService;

    /**
     * 分页条件查询兼职投递数据
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param positionResume     兼职投递数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                                      @RequestBody PositionResumeEntity positionResume) {
        return positionResumeService.getPageCondition(pageNum, pageSize, positionResume);
    }

    /**
     * 按主键查询兼职投递数据
     *
     * @param positionResumeId 兼职投递ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{positionResumeId}")
    public ApiResponse<?> getOneById(@PathVariable Serializable positionResumeId) {
        return positionResumeService.getOneById(positionResumeId);
    }

    /**
     * 逻辑删除兼职投递数据
     * @param ids 需要删除的兼职投递ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogicalById")
    public ApiResponse<?> deleteLogicalById(@RequestBody List<String> ids) {
        return positionResumeService.deleteLogical(ids);
    }

    /**
     * 彻底删除兼职投递数据
     *
     * @param ids 需要删除的兼职投递ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteRealById")
    public ApiResponse<?> deleteRealById(@RequestBody List<String> ids) {
        return positionResumeService.deleteCompletely(ids);
    }

    /**
     * 还原兼职投递数据
     * @param ids 需要还原的兼职投递ID
     * @return ApiResponse<?>
     */
    @PutMapping("/restoreById")
    public ApiResponse<?> restoreById(@RequestBody List<String> ids) {
        return positionResumeService.restore(ids);
    }

}
