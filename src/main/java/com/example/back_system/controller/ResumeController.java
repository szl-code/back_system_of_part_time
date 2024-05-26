package com.example.back_system.controller;

import com.example.back_system.entity.ResumeEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.ResumeService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/resume")
public class ResumeController {

    @Resource
    private ResumeService resumeService;

    /**
     * 分页条件查询简历数据
     * @param pageNum 当前页数
     * @param pageSize 每页条数
     * @param resume 简历数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody ResumeEntity resume) {
        return resumeService.getPage(pageNum, pageSize, resume);
    }

    /**
     * 条件查询简历数据
     * @param resume 简历数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody ResumeEntity resume) {
        return resumeService.getCondition(resume);
    }

    /**
     * 按主键查询简历数据
     * @param resumeId 简历ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getById/{resumeId}")
    public ApiResponse<?> getById(@PathVariable Serializable resumeId) {
        return resumeService.getOneById(resumeId);
    }

    /**
     * 添加简历数据
     * @param resumeJson 简历数据
     * @param file 图片文件
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestParam("json") String resumeJson,
                              @RequestParam("file") MultipartFile file) {
        return resumeService.addOne(resumeJson, file);
    }

    /**
     * 修改简历数据
     * @param resumeJson 修改后的简历数据
     * @param file 图片文件
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestParam("json") String resumeJson,
                                 @RequestParam("file") MultipartFile file) {
        return resumeService.updateOne(resumeJson, file);
    }

    /**
     * 逻辑删除简历数据
     * @param delTime 删除时间
     * @param ids 需要删除的简历ID
     * @return ApiResponse<?>
     */
    @PutMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime,
                                        @RequestBody List<String> ids) {
        return resumeService.deleteLogical(delTime, ids);
    }

    /**
     * 还原简历数据
     * @param ids 需要还原的简历ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/restore")
    public ApiResponse<?> restore(@RequestBody List<String> ids,
                                  @RequestParam String updateTime) {
        return resumeService.restore(ids, updateTime);
    }

    /**
     * 彻底删除简历数据
     * @param ids 需要删除的简历ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return resumeService.deleteCompletely(ids);
    }


    /**
     * 查询当前用户的简历数据
     * @return ApiResponse<?>
     */
    @GetMapping("/myResume")
    public ApiResponse<?> getMyResume() {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        ResumeEntity resume = new ResumeEntity();
        resume.setUserId(userId);
        resume.setDelFlag("0");
        return resumeService.getCondition(resume);
    }


    /**
     * 当前用户添加简历
     * @param resumeJson 简历数据
     * @param file 图片文件
     * @return ApiResponse<?>
     */
    @PostMapping("/addMyResume")
    public ApiResponse<?> addMyResume(@RequestParam("json") String resumeJson,
                                      @RequestParam("file") MultipartFile file) {
        return resumeService.addMyResume(resumeJson, file);
    }

}
