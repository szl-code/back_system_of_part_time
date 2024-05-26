package com.example.back_system.controller;

import com.example.back_system.entity.PositionEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.pojo.PositionFilter2DTO;
import com.example.back_system.pojo.PositionFilterDTO;
import com.example.back_system.service.PositionService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/position")
public class PositionController {

    @Resource
    private PositionService positionService;

    /**
     * 分页条件查询兼职数据
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param position 兼职数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody PositionEntity position) {
        return positionService.getPage(pageNum, pageSize, position);
    }

    /**
     * 分页查询兼职数据（带字段和范围）
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param field    字段名称
     * @param range    值范围
     * @param position    查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/rangePage")
    public ApiResponse<?> rangePage(@RequestParam Integer pageNum,
                                    @RequestParam Integer pageSize,
                                    @RequestParam String field,
                                    @RequestParam List<String> range,
                                    @RequestParam String position) {
        return positionService.getPageByRange(pageNum, pageSize, field, range,position);
    }

    /**
     * 条件查询兼职数据
     * @param position 兼职数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody PositionEntity position) {
        return positionService.getCondition(position);
    }

    /**
     * 按主键查询兼职数据
     * @param positionId 兼职ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getById/{positionId}")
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
    @PutMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime, @RequestBody List<String> ids) {
        return positionService.deleteLogical(delTime, ids);
    }

    /**
     * 还原兼职数据
     * @param ids 需要还原的兼职ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/restore")
    public ApiResponse<?> restore(@RequestBody List<String> ids,
                                  @RequestParam String updateTime) {
        return positionService.restore(ids, updateTime);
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




    /**
     * 分页筛选兼职数据（小程序端）
     * @param filter 筛选条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageConditionMini")
    public ApiResponse<?> pageConditionMini(@RequestBody PositionFilterDTO filter) {
        return positionService.getPageConditionMini(filter);
    }

    /**
     * 分页搜索附近的兼职（小程序端）
     * @param filter 筛选条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageConditionNearByMini")
    public ApiResponse<?> pageConditionNearByMini(@RequestBody PositionFilter2DTO filter) {
        return positionService.getPageConditionNearByMini(filter);
    }

    /**
     * 分页推荐兼职（小程序端）
     * @param filter 筛选条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageConditionRecommendedMini")
    public ApiResponse<?> pageConditionRecommendedMini(@RequestBody PositionFilterDTO filter) {
        return positionService.getPageConditionRecommendedMini(filter);
    }

    /**
     * 查询当前登录用户发布的兼职（小程序端）
     * @param position 查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/currentUserPositionPublish")
    public ApiResponse<?> currentUserPositionPublish(@RequestBody PositionEntity position) {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        position.setUserId(userId);
        return positionService.getCondition(position);
    }

    /**
     * 雇主用户发布兼职（小程序端）
     * @param position 兼职数据
     * @return ApiResponse<?>
     */
    @PostMapping("/publishPosition")
    public ApiResponse<?> publishPosition(@RequestBody PositionEntity position) {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        position.setUserId(userId);
        return positionService.addOne(position);
    }

    /**
     * 雇主用户删除发布的兼职（小程序端）
     * @param positionId 需要删除的兼职ID
     * @param delTime 删除时间
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deletePositionPublish")
    public ApiResponse<?> deletePositionPublish(@RequestParam String positionId,@RequestParam String delTime) {
        return positionService.deletePositionPublish(positionId, delTime);
    }

    /**
     * 按主键查询简单的兼职数据
     * @param positionId 兼职ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getSimplePositionById/{positionId}")
    public ApiResponse<?> getSimplePositionById(@PathVariable Serializable positionId) {
        return positionService.getSimplePositionById(positionId);
    }

    /**
     * 按兼职ID查询发布者用户简单信息
     * @param positionId 兼职ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getPublisher/{positionId}")
    public ApiResponse<?> getPublisherById(@PathVariable Serializable positionId) {
        return positionService.getPublisherById(positionId);
    }
}
