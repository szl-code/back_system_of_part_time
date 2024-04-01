package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.PermissionEntity;
import com.example.back_system.entity.PositionEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionDTO;
import com.example.back_system.service.PermissionService;
import com.example.back_system.service.PositionService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/position")
public class PositionController {

    @Resource
    private PositionService positionService;

    /**
     * 分页条件查询兼职数据
     * @param positionDTO 兼职数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestBody PositionDTO positionDTO) {
        return positionService.getPage(positionDTO);
    }

    /**
     * 条件查询兼职数据
     * @param positionDTO 兼职数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
    public ApiResponse<?> condition(@RequestBody PositionDTO positionDTO) {
        return positionService.getCondition(positionDTO);
    }

    /**
     * 按主键查询兼职数据
     * @param positionId 兼职ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{positionId}")
    public ApiResponse<?> getById(@PathVariable Serializable positionId) {
        return positionService.getOneById(positionId);
    }

    /**
     * 添加兼职数据
     * @param position 兼职数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody PositionEntity position) {
        return positionService.addOne(position);
    }

    /**
     * 修改兼职数据
     * @param position 修改后的兼职数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody PositionEntity position) {
        return positionService.updateOne(position);
    }

    /**
     * 逻辑删除兼职数据
     * @param delTime 删除时间
     * @param ids 需要删除的兼职ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime, @RequestBody List<String> ids) {
        return positionService.deleteLogical(delTime, ids);
    }

    /**
     * 彻底删除兼职数据
     * @param ids 需要删除的兼职ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return positionService.deleteCompletely(ids);
    }

}
