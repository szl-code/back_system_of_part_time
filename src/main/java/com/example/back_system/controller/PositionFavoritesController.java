package com.example.back_system.controller;

import com.example.back_system.entity.ChatRecordsEntity;
import com.example.back_system.pojo.ApiResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/positionFavorites")
public class PositionFavoritesController {

    @PostMapping("/app")
    public ApiResponse<ChatRecordsEntity> app() {
        ChatRecordsEntity chatRecordsEntity = new ChatRecordsEntity();
        ApiResponse<ChatRecordsEntity> response = new ApiResponse<>(200,"周处除三害",chatRecordsEntity);
        return response;
    }
}
