package com.example.back_system.controller;

import com.example.back_system.entity.EmployerFavoritesEntity;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.entity.ResumeFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.EmployerFavoritesService;
import com.example.back_system.service.PositionFavoritesService;
import com.example.back_system.service.ResumeFavoritesService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/favorite")
public class FavoriteController {
    /*雇主收藏相关*/
    @Resource
    private EmployerFavoritesService employerFavoritesService;

    /**
     * 分页条件查询雇主收藏数据
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param employerFavorite     雇主收藏数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/employerFavoritePageCondition")
    public ApiResponse<?> employerFavoritePageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody EmployerFavoritesEntity employerFavorite) {
        return employerFavoritesService.getPageCondition(pageNum, pageSize, employerFavorite);
    }

    /**
     * 按主键查询雇主收藏数据
     *
     * @param employerFavoritesId 雇主收藏ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getEmployerFavoriteById/{employerFavoritesId}")
    public ApiResponse<?> getEmployerFavoriteById(@PathVariable Serializable employerFavoritesId) {
        return employerFavoritesService.getOneById(employerFavoritesId);
    }

    /**
     * 逻辑删除雇主收藏数据
     * @param ids 需要删除的雇主收藏ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteEmployerFavoriteLogicalById")
    public ApiResponse<?> deleteEmployerFavoriteLogicalById(@RequestBody List<String> ids) {
        return employerFavoritesService.deleteLogical(ids);
    }

    /**
     * 彻底删除雇主收藏数据
     *
     * @param ids 需要删除的雇主收藏ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteEmployerFavoriteRealById")
    public ApiResponse<?> deleteEmployerFavoriteRealById(@RequestBody List<String> ids) {
        return employerFavoritesService.deleteCompletely(ids);
    }

    /**
     * 还原雇主收藏数据
     * @param ids 需要还原的雇主收藏ID
     * @return ApiResponse<?>
     */
    @PutMapping("/restoreEmployerFavoriteLogicalById")
    public ApiResponse<?> restoreEmployerFavoriteLogicalById(@RequestBody List<String> ids) {
        return employerFavoritesService.restore(ids);
    }

    /*-------------------------------------------------------------------------------------------------------------------*/

    /*兼职收藏相关*/
    @Resource
    private PositionFavoritesService positionFavoritesService;

    /**
     * 分页条件查询兼职收藏数据
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param positionFavorite     兼职收藏数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/positionFavoritePageCondition")
    public ApiResponse<?> positionFavoritePageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                                        @RequestBody PositionFavoritesEntity positionFavorite) {
        return positionFavoritesService.getPageCondition(pageNum, pageSize, positionFavorite);
    }

    /**
     * 按主键查询兼职收藏数据
     *
     * @param positionFavoritesId 兼职收藏ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getPositionFavoriteById/{positionFavoritesId}")
    public ApiResponse<?> getPositionFavoriteById(@PathVariable Serializable positionFavoritesId) {
        return positionFavoritesService.getOneById(positionFavoritesId);
    }

    /**
     * 逻辑删除兼职收藏数据
     * @param ids 需要删除的兼职收藏ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deletePositionFavoriteLogicalById")
    public ApiResponse<?> deletePositionFavoriteLogicalById(@RequestBody List<String> ids) {
        return positionFavoritesService.deleteLogical(ids);
    }

    /**
     * 彻底删除兼职收藏数据
     *
     * @param ids 需要删除的兼职收藏ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deletePositionFavoriteRealById")
    public ApiResponse<?> deletePositionFavoriteRealById(@RequestBody List<String> ids) {
        return positionFavoritesService.deleteCompletely(ids);
    }

    /**
     * 还原兼职收藏数据
     * @param ids 需要还原的兼职收藏ID
     * @return ApiResponse<?>
     */
    @PutMapping("/restorePositionFavoriteLogicalById")
    public ApiResponse<?> restorePositionFavoriteLogicalById(@RequestBody List<String> ids) {
        return positionFavoritesService.restore(ids);
    }

    /*-------------------------------------------------------------------------------------------------------------------*/

    /*简历收藏相关*/
    @Resource
    private ResumeFavoritesService resumeFavoritesService;

    /**
     * 分页条件查询简历收藏数据
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param resumeFavorite     简历收藏数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/resumeFavoritePageCondition")
    public ApiResponse<?> resumeFavoritePageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                                        @RequestBody ResumeFavoritesEntity resumeFavorite) {
        return resumeFavoritesService.getPageCondition(pageNum, pageSize, resumeFavorite);
    }

    /**
     * 按主键查询简历收藏数据
     *
     * @param resumeFavoritesId 简历收藏ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getResumeFavoriteById/{resumeFavoritesId}")
    public ApiResponse<?> getResumeFavoriteById(@PathVariable Serializable resumeFavoritesId) {
        return resumeFavoritesService.getOneById(resumeFavoritesId);
    }

    /**
     * 逻辑删除简历收藏数据
     * @param ids 需要删除的简历收藏ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteResumeFavoriteLogicalById")
    public ApiResponse<?> deleteResumeFavoriteLogicalById(@RequestBody List<String> ids) {
        return resumeFavoritesService.deleteLogical(ids);
    }

    /**
     * 彻底删除简历收藏数据
     *
     * @param ids 需要删除的简历收藏ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteResumeFavoriteRealById")
    public ApiResponse<?> deleteResumeFavoriteRealById(@RequestBody List<String> ids) {
        return resumeFavoritesService.deleteCompletely(ids);
    }

    /**
     * 还原简历收藏数据
     * @param ids 需要还原的简历收藏ID
     * @return ApiResponse<?>
     */
    @PutMapping("/restoreResumeFavoriteLogicalById")
    public ApiResponse<?> restoreResumeFavoriteLogicalById(@RequestBody List<String> ids) {
        return resumeFavoritesService.restore(ids);
    }











}
