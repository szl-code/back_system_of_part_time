package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.pojo.ApiResponse;
import com.example.back_system.service.ChatListService;
import com.example.back_system.service.ChatRecordsService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/chat")
public class ChatController {

    /*----------------------chatRecords使用----------------------*/
    @Resource
    private ChatRecordsService chatRecordsService;

    /**
     * 分页条件查询聊天数据
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param chatRecords 聊天数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/pageConditionRecord")
    public ApiResponse<?> pageConditionRecord(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestBody ChatRecordsEntity chatRecords) {
        return chatRecordsService.getPage(pageNum, pageSize, chatRecords);
    }

    /**
     * 条件查询聊天数据
     * @param chatRecords 聊天数据查询条件
     * @return ApiResponse<?>
     */
    @PostMapping("/conditionRecord")
    public ApiResponse<?> conditionRecord(@RequestBody ChatRecordsEntity chatRecords) {
        return chatRecordsService.getCondition(chatRecords);
    }

    /**
     * 按主键查询聊天数据
     * @param recordId 聊天ID
     * @return ApiResponse<?>
     */
    @GetMapping("record/{recordId}")
    public ApiResponse<?> getRecordById(@PathVariable Serializable recordId) {
        return chatRecordsService.getOneById(recordId);
    }

    /**
     * 添加聊天数据
     * @param record 聊天数据
     * @return ApiResponse<?>
     */
    @PostMapping("/addRecord")
    public ApiResponse<?> addRecord(@RequestBody ChatRecordsEntity record) {
        return chatRecordsService.addOne(record);
    }

    /**
     * 修改聊天数据
     * @param record 修改后的聊天数据
     * @return ApiResponse<?>
     */
    @PutMapping("/updateRecord")
    public ApiResponse<?> updateRecord(@RequestBody ChatRecordsEntity record) {
        return chatRecordsService.updateOne(record);
    }

    /**
     * 逻辑删除聊天数据
     * @param ids 需要删除的聊天ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteRecordLogical")
    public ApiResponse<?> deleteRecordLogical(@RequestBody List<String> ids) {
        return chatRecordsService.deleteLogical(ids);
    }

    /**
     * 还原聊天数据
     * @param ids 需要还原的聊天ID
     * @return ApiResponse<?>
     */
    @PutMapping("/restoreRecord")
    public ApiResponse<?> restoreRecord(@RequestBody List<String> ids) {
        return chatRecordsService.restore(ids);
    }

    /**
     * 彻底删除聊天数据
     * @param ids 需要删除的聊天ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteRecordCompletely")
    public ApiResponse<?> deleteRecordCompletely(@RequestBody List<String> ids) {
        return chatRecordsService.deleteCompletely(ids);
    }

    /**
     * 发送消息（小程序端使用）
     * @param record 消息数据
     * @return ApiResponse<?>
     */
    @PostMapping("/sendMessage")
    public ApiResponse<?> sendMessage(@RequestBody ChatRecordsEntity record) {
        return chatRecordsService.sendMessage(record);
    }

    /**
     * 获取当前用户与某个用户的聊天消息（小程序端使用）
     * @param oppositeId 对方用户ID
     * @return ApiResponse<?>
     */
    @GetMapping("/getMessageWithAnotherUser")
    public ApiResponse<?> getMessageWithAnotherUser(@RequestParam String oppositeId) {
        return chatRecordsService.getMessageWithAnotherUser(oppositeId);
    }



    /*----------------------chatList使用----------------------*/
    @Resource
    private ChatListService chatListService;

    /**
     * 分页条件查询聊天列表
     * @param pageNum  当前页数
     * @param pageSize 每页条数
     * @param id 聊天列表ID或收发方用户ID
     * @param delFlag 逻辑删除状态
     * @return ApiResponse<?>
     */
    @PostMapping("/pageConditionList")
    public ApiResponse<?> pageCondition(@RequestParam Integer pageNum, @RequestParam Integer pageSize,
                                        @RequestParam String id, @RequestParam String delFlag) {
        return chatListService.getPage(pageNum, pageSize, id, delFlag);
    }

    /**
     * 按id查询聊天列表数据
     * @param id 聊天列表ID或收发方用户ID
     * @return ApiResponse<?>
     */
    @GetMapping("/list/{id}")
    public ApiResponse<?> getListById(@PathVariable Serializable id) {
        return chatListService.getListById(id);
    }

    /**
     * 逻辑删除聊天列表数据
     * @param ids 需要删除的聊天列表ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteListLogical")
    public ApiResponse<?> deleteListLogical(@RequestBody List<String> ids) {
        return chatListService.deleteLogical(ids);
    }

    /**
     * 还原聊天列表数据
     * @param ids 需要还原的聊天列表ID
     * @return ApiResponse<?>
     */
    @PutMapping("/restoreList")
    public ApiResponse<?> restoreList(@RequestBody List<String> ids) {
        return chatListService.restore(ids);
    }

    /**
     * 彻底删除聊天列表数据
     * @param ids 需要删除的聊天列表ID
     * @return ApiResponse<?>
     */
    @DeleteMapping("/deleteListCompletely")
    public ApiResponse<?> deleteListCompletely(@RequestBody List<String> ids) {
        return chatListService.deleteCompletely(ids);
    }

    /**
     * 查询当前用户的聊天列表
     * @return ApiResponse<?>
     */
    @GetMapping("/getMyChatList")
    public ApiResponse<?> getMyChatList() {
        return chatListService.getMyChatList();
    }

    /**
     * 退出聊天时将未读数置0（小程序端使用）
     * @param oppositeId 聊天中对方用户ID
     * @return ApiResponse<?>
     */
    @GetMapping("/resetUnread")
    public ApiResponse<?> resetUnread(@RequestParam String oppositeId) {
        return chatListService.resetUnread(oppositeId);
    }

}
