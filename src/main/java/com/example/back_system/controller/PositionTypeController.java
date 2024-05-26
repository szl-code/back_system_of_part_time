package com.example.back_system.controller;

import com.example.back_system.entity.PositionTypeEntity;
import com.example.back_system.pojo.ApiResponse;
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
     * @return ApiResponse<?> 返回的是未封装的一级和二级分类数据
     */
    @PostMapping("/pageConditionUnboxed")
    public ApiResponse<?> pageConditionUnboxed(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody PositionTypeEntity positionType) {
        return positionTypeService.getPageUnboxed(pageNum, pageSize, positionType);
    }

    /**
     * 条件查询二级兼职分类数据
     * @param positionType 二级兼职分类数据查询条件
     * @return ApiResponse<?> 二级兼职分类数据
     */
    @PostMapping("/conditionSecond")
    public ApiResponse<?> conditionSecond(@RequestBody PositionTypeEntity positionType) {
        return positionTypeService.getConditionSecond(positionType);
    }

    /**
     * 按主键查询兼职分类数据
     * @param positionTypeId 兼职分类ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getById/{positionTypeId}")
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
     * @param delTime 删除时间
     * @param ids 需要删除的兼职分类ID
     * @return ApiResponse<?>
     */
    @PutMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime, @RequestBody List<String> ids) {
        return positionTypeService.deleteLogical(delTime, ids);
    }

    /**
     * 还原兼职分类数据
     * @param ids 需要还原的兼职分类ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/restore")
    public ApiResponse<?> restore(@RequestBody List<String> ids,
                                  @RequestParam String updateTime) {
        return positionTypeService.restore(ids, updateTime);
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

    /**
     * 条件查询一级兼职分类数据
     * @param positionType 兼职分类数据查询条件
     * @return ApiResponse<?> 一级分类数据
     */
    @PostMapping("/conditionFirst")
    public ApiResponse<?> conditionFirst(@RequestBody PositionTypeEntity positionType) {
        return positionTypeService.conditionFirst(positionType);
    }

    /**
     * 查询封装的一级和二级兼职分类数据（小程序端使用）
     * @return ApiResponse<?> 封装好的分类数据
     */
    @GetMapping("/allType")
    public ApiResponse<?> allType() {
        return positionTypeService.getAllTypeBoxed();
    }

}
