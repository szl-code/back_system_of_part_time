package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionFavoritesDTO;
import com.example.back_system.service.PositionFavoritesService;
import com.example.back_system.service.PositionTypeService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/positionType")
public class PositionTypeController {

    @Resource
    private PositionTypeService positionTypeService;

    /**
     * 分页条件查询兼职分类数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param positionType 兼职分类数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody PositionTypeEntity positionType) {
        return positionTypeService.getPage(pageNum, pageSize, positionType);
    }

    /**
     * 条件查询兼职分类数据
     * @param positionType 兼职分类数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
    public ApiResponse<?> condition(@RequestBody PositionTypeEntity positionType) {
        return positionTypeService.getCondition(positionType);
    }

    /**
     * 按主键查询兼职分类数据
     * @param positionTypeId 兼职分类ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{positionTypeId}")
    public ApiResponse<?> getById(@PathVariable Serializable positionTypeId) {
        return positionTypeService.getOneById(positionTypeId);
    }

    /**
     * 添加兼职分类数据
     * @param positionType 兼职分类数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody PositionTypeEntity positionType) {
        return positionTypeService.addOne(positionType);
    }

    /**
     * 修改兼职分类数据
     * @param positionType 修改后的收兼职分类数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody PositionTypeEntity positionType) {
        return positionTypeService.updateOne(positionType);
    }

    /**
     * 逻辑删除兼职分类数据
     * @param ids 需要删除的兼职分类ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestBody List<String> ids) {
        return positionTypeService.deleteLogical(ids);
    }

    /**
     * 彻底删除兼职分类数据
     * @param ids 需要删除的兼职分类ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return positionTypeService.deleteCompletely(ids);
    }

}
