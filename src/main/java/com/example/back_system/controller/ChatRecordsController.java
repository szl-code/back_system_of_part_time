package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.entity.UserEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.ChatRecordsService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/chatRecords")
public class ChatRecordsController {

    @Resource
    private ChatRecordsService chatRecordsService;

    /**
     * 分页条件查询聊天数据
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param chatRecords 聊天数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageCondition")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody ChatRecordsEntity chatRecords) {
        return chatRecordsService.getPage(pageNum, pageSize, chatRecords);
    }

    /**
     * 条件查询聊天数据
     * @param chatRecords 聊天数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/condition")
    public ApiResponse<?> condition(@RequestBody ChatRecordsEntity chatRecords) {
        return chatRecordsService.getCondition(chatRecords);
    }

    /**
     * 按主键查询聊天数据
     * @param recordId 聊天ID
     * @return ApiResponse<?>
     */
    @GetMapping("/{recordId}")
    public ApiResponse<?> getById(@PathVariable Serializable recordId) {
        return chatRecordsService.getOneById(recordId);
    }

    /**
     * 添加聊天数据
     * @param record 聊天数据
     * @return ApiResponse<?>
     */
    @PostMapping("/add")
    public ApiResponse<?> add(@RequestBody ChatRecordsEntity record) {
        return chatRecordsService.addOne(record);
    }

    /**
     * 修改聊天数据
     * @param record 修改后的聊天数据
     * @return ApiResponse<?>
     */
    @PutMapping("/update")
    public ApiResponse<?> update(@RequestBody ChatRecordsEntity record) {
        return chatRecordsService.updateOne(record);
    }

    /**
     * 逻辑删除聊天数据
     * @param ids 需要删除的聊天ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteLogical")
    public ApiResponse<?> deleteLogical(@RequestBody List<String> ids) {
        return chatRecordsService.deleteLogical(ids);
    }

    /**
     * 还原聊天数据
     * @param ids 需要还原的聊天ID
     * @return ApiResponse<?>
     */
    @PutMapping("/restore")
    public ApiResponse<?> restore(@RequestBody List<String> ids) {
        return chatRecordsService.restore(ids);
    }

    /**
     * 彻底删除聊天数据
     * @param ids 需要删除的聊天ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteCompletely")
    public ApiResponse<?> deleteCompletely(@RequestBody List<String> ids) {
        return chatRecordsService.deleteCompletely(ids);
    }

}
