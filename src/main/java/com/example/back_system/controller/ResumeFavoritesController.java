package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.entity.ResumeFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionFavoritesDTO;
import com.example.back_system.pojo.ResumeFavoritesDTO;
import com.example.back_system.service.PositionFavoritesService;
import com.example.back_system.service.ResumeFavoritesService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/resumeFavorites")
public class ResumeFavoritesController {

    @Resource
    private ResumeFavoritesService resumeFavoritesService;

    /**
     * 分页条件查询收藏的简历数据
     * @param resumeFavorite 收藏的简历数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestBody ResumeFavoritesDTO resumeFavorite) {
        return resumeFavoritesService.getPage(resumeFavorite);
    }

    /**
     * 条件查询收藏的简历数据
     * @param resumeFavorite 收藏的简历数据查询条件
     * @return ApiResponse<?>
     */
    @GetMapping("/condition")
    public ApiResponse<?> condition(@RequestBody ResumeFavoritesDTO resumeFavorite) {
        return resumeFavoritesService.getCondition(resumeFavorite);
    }

    /**
     * 按主键查询收藏的简历数据
     * @param resumeFavoritesId 收藏的简历ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{resumeFavoritesId}")
    public ApiResponse<?> getById(@PathVariable Serializable resumeFavoritesId) {
        return resumeFavoritesService.getOneById(resumeFavoritesId);
    }

    /**
     * 添加收藏的简历数据
     * @param resumeFavorites 收藏的简历数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody ResumeFavoritesEntity resumeFavorites) {
        return resumeFavoritesService.addOne(resumeFavorites);
    }

    /**
     * 修改收藏的简历数据
     * @param resumeFavorites 修改后的收藏的简历数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody ResumeFavoritesEntity resumeFavorites) {
        return resumeFavoritesService.updateOne(resumeFavorites);
    }

    /**
     * 逻辑删除收藏的简历数据
     * @param ids 需要删除的收藏的简历ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestBody List<String> ids) {
        return resumeFavoritesService.deleteLogical(ids);
    }

    /**
     * 彻底删除收藏的简历数据
     * @param ids 需要删除的收藏的简历ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return resumeFavoritesService.deleteCompletely(ids);
    }

}
