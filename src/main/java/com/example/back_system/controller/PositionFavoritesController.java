package com.example.back_system.controller;

import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionFavoritesDTO;
import com.example.back_system.service.PositionFavoritesService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/positionFavorites")
public class PositionFavoritesController {

    @Resource
    private PositionFavoritesService positionFavoritesService;

    /**
     * 分页条件查询收藏的兼职数据
     * @param positionFavoritesDTO 收藏的兼职数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestBody PositionFavoritesDTO positionFavoritesDTO) {
        return positionFavoritesService.getPage(positionFavoritesDTO);
    }

    /**
     * 条件查询收藏的兼职数据
     * @param positionFavoritesDTO 收藏的兼职数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody PositionFavoritesDTO positionFavoritesDTO) {
        return positionFavoritesService.getCondition(positionFavoritesDTO);
    }

    /**
     * 按主键查询收藏的兼职数据
     * @param positionFavoritesId 收藏的兼职ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{positionFavoritesId}")
    public ApiResponse<?> getById(@PathVariable Serializable positionFavoritesId) {
        return positionFavoritesService.getOneById(positionFavoritesId);
    }

    /**
     * 添加收藏的兼职数据
     * @param positionFavorites 收藏的兼职数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody PositionFavoritesEntity positionFavorites) {
        return positionFavoritesService.addOne(positionFavorites);
    }

    /**
     * 修改收藏的兼职数据
     * @param positionFavorites 修改后的收藏的兼职数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody PositionFavoritesEntity positionFavorites) {
        return positionFavoritesService.updateOne(positionFavorites);
    }

    /**
     * 逻辑删除收藏的兼职数
     * @param ids 需要删除的收藏的兼职ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestBody List<String> ids) {
        return positionFavoritesService.deleteLogical(ids);
    }

    /**
     * 彻底删除收藏的兼职数据
     * @param ids 需要删除的收藏的兼职ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return positionFavoritesService.deleteCompletely(ids);
    }

}
