package com.example.back_system.utils;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class RandomNickname {
    /**
     * 生成指定长度的随机昵称
     * @param length 长度
     * @return String
     */
    public static String generateRandomNickname(int length) {
        // 定义随机字符串的范围
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder nickname = new StringBuilder(length);

        // 生成随机字符串
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            nickname.append(characters.charAt(index));
        }

        return "用户" + nickname;
    }

    /**
     * 生成固定长度为 8 的随机昵称
     * @return String
     */
    public static String generateRandomNickname() {
        // 定义随机字符串的范围
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder nickname = new StringBuilder(6);

        // 生成随机字符串
        for (int i = 0; i < 6; i++) {
            int index = random.nextInt(characters.length());
            nickname.append(characters.charAt(index));
        }

        return "用户" + nickname;
    }
}
