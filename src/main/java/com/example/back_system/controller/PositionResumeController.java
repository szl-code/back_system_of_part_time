package com.example.back_system.controller;

import com.example.back_system.entity.PositionResumeEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.PositionResumeService;
import com.example.back_system.utils.UserInformationUtil;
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
    @GetMapping("/getById/{positionResumeId}")
    public ApiResponse<?> getOneById(@PathVariable Serializable positionResumeId) {
        return positionResumeService.getOneById(positionResumeId);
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
     * 查询当前用户投递数据
     * @param positionResume 查询条件
     *
     * @return ApiResponse<?>
     */
    @PostMapping("/currentUserPositionSendCondition")
    public ApiResponse<?> currentUserPositionSendCondition(@RequestBody PositionResumeEntity positionResume){
        return positionResumeService.getCurrentUserPositionSendCondition(positionResume);
    }


    /**
     * 学生用户投递简历到兼职
     * @param positionResume 投递数据
     *
     * @return ApiResponse<?>
     */
    @PostMapping("/currentUserSendResumeToPosition")
    public ApiResponse<?> currentUserSendResumeToPosition(@RequestBody PositionResumeEntity positionResume){
        positionResume.setUserId(UserInformationUtil.userInformation().getUser().getUserId());
        return positionResumeService.addOne(positionResume);
    }

    /**
     * 条件查询兼职收到的简历
     * @param positionResume 查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/getResumeCondition")
    public ApiResponse<?> getResumeCondition(@RequestBody PositionResumeEntity positionResume){
        return positionResumeService.getResumeCondition(positionResume);
    }

    /**
     * 修改投递状态
     * @param id 投递ID
     * @param status 状态
     * @return ApiResponse<?>
     */
    @PostMapping("/updateById")
    public ApiResponse<?> updateById(@RequestParam String id, @RequestParam String status){
        return positionResumeService.updateById(id, status);
    }
}
