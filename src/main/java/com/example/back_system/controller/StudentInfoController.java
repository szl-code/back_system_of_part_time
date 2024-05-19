package com.example.back_system.controller;

import com.example.back_system.entity.StudentInfoEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.StudentInfoService;
import com.example.back_system.utils.UserInformationUtil;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/studentInfo")
public class StudentInfoController {

    @Resource
    private StudentInfoService studentInfoService;

    /**
     * 分页条件查询学生数据
     *
     * @param pageNum     当前页数
     * @param pageSize    每页条数
     * @param studentInfo 学生数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody StudentInfoEntity studentInfo) {
        return studentInfoService.getPage(pageNum, pageSize, studentInfo);
    }

    /**
     * 分页查询学生数据（带字段和范围）
     *
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param field    字段名称
     * @param range    值范围
     * @param studentInfo    查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/rangePage")
    public ApiResponse<?> rangePage(@RequestParam Integer pageNum,
                                    @RequestParam Integer pageSize,
                                    @RequestParam String field,
                                    @RequestParam List<String> range,
                                    @RequestParam String studentInfo) {
        return studentInfoService.getPageByRange(pageNum, pageSize, field, range,studentInfo);
    }

    /**
     * 条件查询学生数据
     *
     * @param studentInfo 学生数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody StudentInfoEntity studentInfo) {
        return studentInfoService.getCondition(studentInfo);
    }

    /**
     * 查询学生数据（带字段和范围）
     *
     * @param field 字段名称
     * @param range 值范围
     * @return ApiResponse<?>
     */
    @PostMapping("/rangeList")
    public ApiResponse<?> rangeList(@RequestParam String field,
                                    @RequestParam List<String> range) {
        return studentInfoService.getListByRange(field, range);
    }

    /**
     * 按主键查询学生数据
     *
     * @param studentInfoId 学生ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getById/{studentInfoId}")
    public ApiResponse<?> getById(@PathVariable Serializable studentInfoId) {
        return studentInfoService.getOneById(studentInfoId);
    }

    /**
     * 按用户ID查询学生数据
     *
     * @param userId 用户ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getByUserId/{userId}")
    public ApiResponse<?> getByUserId(@PathVariable Serializable userId) {
        return studentInfoService.getOneByUserId(userId);
    }

    /**
     * 添加学生数据
     *
     * @param studentInfo 学生数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody StudentInfoEntity studentInfo) {
        return studentInfoService.addOne(studentInfo);
    }

    /**
     * 修改学生数据
     *
     * @param studentInfo 修改后的学生数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody StudentInfoEntity studentInfo) {
        return studentInfoService.updateOne(studentInfo);
    }

    /**
     * 同意学生认证数据
     * @param studentInfoId 学生ID
     * @return ApiResponse<?>
     */
    @PutMapping("/agree")
    public ApiResponse<?> agree(@RequestParam String studentInfoId,
                                @RequestParam String updateTime) {
        return studentInfoService.agree(studentInfoId,updateTime);
    }

    /**
     * 拒绝学生认证数据
     * @param studentInfoId 学生ID
     * @return ApiResponse<?>
     */
    @PutMapping("/refuse")
    public ApiResponse<?> refuse(@RequestParam String studentInfoId,
                                 @RequestParam String updateTime) {
        return studentInfoService.refuse(studentInfoId,updateTime);
    }

    /**
     * 逻辑删除学生数据
     *
     * @param delTime 删除时间
     * @param ids     需要删除的学生ID
     * @return ApiResponse<?>
     */
    @PutMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestParam String delTime, @RequestBody List<String> ids) {
        return studentInfoService.deleteLogical(delTime, ids);
    }

    /**
     * 还原学生数据
     *
     * @param ids        需要还原的学生ID
     * @param updateTime 修改时间
     * @return ApiResponse<?>
     */
    @PutMapping("/restore")
    public ApiResponse<?> restore(@RequestBody List<String> ids,
                                  @RequestParam String updateTime) {
        return studentInfoService.restore(ids, updateTime);
    }

    /**
     * 彻底删除学生数据
     *
     * @param ids 需要删除的学生ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return studentInfoService.deleteCompletely(ids);
    }






    /**
     * 当前登录用户提交学生认证信息（小程序未认证用户使用）
     *
     * @param studentInfo 学生数据
     * @return ApiResponse<?>
     */
    @PostMapping("/certificationSubmit")
    public ApiResponse<?> studentCertificationSubmit(@RequestBody StudentInfoEntity studentInfo) {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        studentInfo.setUserId(userId);
        return studentInfoService.addOne(studentInfo);
    }

    /**
     * 获取当前登录用户的学生认证信息（小程序端使用）
     * @return ApiResponse<?>
     */
    @GetMapping("/myCertification")
    public ApiResponse<?> getMyCertification() {
        String userId = UserInformationUtil.userInformation().getUser().getUserId();
        return studentInfoService.getOneByUserId(userId);
    }
}
