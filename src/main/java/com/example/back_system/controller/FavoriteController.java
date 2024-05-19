package com.example.back_system.controller;

import com.example.back_system.entity.EmployerFavoritesEntity;
import com.example.back_system.entity.PositionFavoritesEntity;
import com.example.back_system.entity.ResumeFavoritesEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.EmployerFavoritesService;
import com.example.back_system.service.PositionFavoritesService;
import com.example.back_system.service.ResumeFavoritesService;
import com.example.back_system.utils.UserInformationUtil;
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
     * 学生用户收藏雇主信息（小程序端）
     * @param employerFavorite 添加的雇主信息收藏
     * @return ApiResponse<?>
     */
    @PostMapping("/collectEmployerInfoAdd")
    public ApiResponse<?> collectEmployerInfoAdd(@RequestBody EmployerFavoritesEntity employerFavorite) {
        employerFavorite.setUserId(UserInformationUtil.userInformation().getUser().getUserId());
        return employerFavoritesService.addOne(employerFavorite);
    }

    /**
     * 学生用户取消收藏雇主信息（小程序端）
     * @param employerInfoId 需要取消收藏的雇主信息ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/cancelCollectEmployerInfo")
    public ApiResponse<?> cancelCollectEmployerInfo(@RequestParam String employerInfoId) {
        return employerFavoritesService.deleteByEmployerInfoId(employerInfoId);
    }

    /**
     * 根据 employerInfoId 查询当前用户收藏的雇主信息（小程序端）
     * @param employerInfoId 雇主信息ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getCurrentUserEmployerInfoFavoriteByEmployerInfoId")
    public ApiResponse<?> getEmployerInfoFavoriteByEmployerInfoId(@RequestParam String employerInfoId) {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        EmployerFavoritesEntity employerFavorite = new EmployerFavoritesEntity();
        employerFavorite.setEmployerInfoId(employerInfoId);
        employerFavorite.setUserId(userId);
        return employerFavoritesService.getCondition(employerFavorite);
    }

    /**
     * 查询当前用户收藏的所有雇主信息（小程序端）
     * @return ApiResponse<?> 返回封装的雇主信息
     */
    @GetMapping("/getCurrentUserAllEmployerFavorite")
    public ApiResponse<?> getAllEmployerInfoFavorite() {
        return employerFavoritesService.getAllEmployerInfoFavoriteBoxed();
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
     * 学生用户收藏兼职（小程序端）
     * @param positionFavorite 添加的兼职收藏
     * @return ApiResponse<?>
     */
    @PostMapping("/collectPositionAdd")
    public ApiResponse<?> collectPositionAdd(@RequestBody PositionFavoritesEntity positionFavorite) {
        positionFavorite.setUserId(UserInformationUtil.userInformation().getUser().getUserId());
        return positionFavoritesService.addOne(positionFavorite);
    }

    /**
     * 学生用户取消收藏兼职（小程序端）
     * @param positionId 需要取消收藏的兼职ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/cancelCollectPosition")
    public ApiResponse<?> cancelCollectPosition(@RequestParam String positionId) {
        return positionFavoritesService.deleteByPositionId(positionId);
    }

    /**
     * 根据 positionId 查询当前用户收藏的兼职（小程序端）
     * @param positionId 兼职ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getCurrentUserPositionFavoriteByPositionId")
    public ApiResponse<?> getPositionFavoriteCondition(@RequestParam String positionId) {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        PositionFavoritesEntity positionFavorite = new PositionFavoritesEntity();
        positionFavorite.setPositionId(positionId);
        positionFavorite.setUserId(userId);
        return positionFavoritesService.getCondition(positionFavorite);
    }

    /**
     * 查询当前用户收藏的所有兼职（小程序端）
     * @return ApiResponse<?> 返回封装的简单的兼职信息
     */
    @GetMapping("/getCurrentUserAllPositionFavorite")
    public ApiResponse<?> getAllPositionFavorite() {
        return positionFavoritesService.getAllPositionFavoriteBoxed();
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
     * 查询当前用户收藏的所有简历（小程序端）
     * @return ApiResponse<?>
     */
    @GetMapping("/getCurrentUserAllResumeFavorite")
    public ApiResponse<?> getAllResumeFavorite() {
        return resumeFavoritesService.getAllResumeFavorite();
    }


    /**
     * 雇主用户收藏简历（小程序端）
     * @param resumeFavorite 添加的简历收藏
     * @return ApiResponse<?>
     */
    @PostMapping("/collectResumeAdd")
    public ApiResponse<?> collectResumeAdd(@RequestBody ResumeFavoritesEntity resumeFavorite) {
        resumeFavorite.setUserId(UserInformationUtil.userInformation().getUser().getUserId());
        return resumeFavoritesService.addOne(resumeFavorite);
    }

    /**
     * 雇主用户取消收藏简历（小程序端）
     * @param resumeId 需要取消收藏的简历ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/cancelCollectResume")
    public ApiResponse<?> cancelCollectResume(@RequestParam String resumeId) {
        return resumeFavoritesService.deleteByResumeId(resumeId);
    }



}
