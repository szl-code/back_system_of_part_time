package com.example.back_system.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.back_system.dao.StudentInfoDao;
import com.example.back_system.entity.StudentInfoEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.UserService;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/test")
public class TestController {

    @Resource
    private UserService userService;


    @PostMapping("/upload")
    public ApiResponse<?> update(@RequestParam(value = "test") String test,
                                 @RequestParam(value = "files", required = false) MultipartFile[] fileList) {
        System.out.println("test = " + test);
        if (ObjectUtils.isEmpty(fileList)) {
            System.out.println("没有文件！！");
            return new ApiResponse<>(200, "操作已达");
        }
        for (MultipartFile file : fileList) {
            System.out.println("filename = " + file.getOriginalFilename());
        }
        return new ApiResponse<>(200, "操作已达");
    }

    @Resource
    private StudentInfoDao studentInfoDao;

    @PostMapping("/map")
    public ApiResponse<?> rangePage(@RequestParam Integer pageNum,
                                    @RequestParam Integer pageSize,
                                    @RequestParam String field,
                                    @RequestParam List<String> values) {
        if (ObjectUtils.isEmpty(pageNum)) {
            pageNum = 1;
        }
        if (ObjectUtils.isEmpty(pageSize)) {
            pageSize = 10;
        }
        Page<StudentInfoEntity> page = new Page<>(pageNum, pageSize);
        try {
            Page<StudentInfoEntity> studentInfoPage = studentInfoDao.selectPage(page,
                    new QueryWrapper<StudentInfoEntity>().in(field,values));
            return new ApiResponse<>(200, "查询成功", studentInfoPage);
        } catch (Exception e) {
            e.printStackTrace();
            return new ApiResponse<>(300, "服务器异常");
        }
    }

    /**
     * 逻辑删除聊天数据
     * @param ids 需要删除的聊天ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestBody List<String> ids) {
        System.out.println("ids = " + ids);
        return new ApiResponse<>(200, "操作已达");
    }


}
