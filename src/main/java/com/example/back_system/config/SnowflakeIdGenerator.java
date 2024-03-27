package com.example.back_system.config;

import org.springframework.context.annotation.Configuration;

/**
 * 单机环境下雪花算法实现类，负责生成唯一标识id
 */
@Configuration
public class SnowflakeIdGenerator {
    // 起始的时间戳
    private final static long START_TIMESTAMP = 1672531200000L; // 2024-01-01 00:00:00

    // 序列号占用的位数
    private final static long SEQUENCE_BIT = 12L;

    // 序列号的最大值
    private final static long MAX_SEQUENCE = ~(-1L << SEQUENCE_BIT);

    // 序列号向左的位移
    private final static long TIMESTAMP_LEFT = SEQUENCE_BIT;

    private long sequence = 0L; // 序列号
    private long lastTimestamp = -1L; // 上次生成ID的时间戳

    /**
     * 返回唯一标识id
     * @return 返回String类型的唯一标识id
     */
    public synchronized String generateId() {
        long currentTimestamp = System.currentTimeMillis();
        // 时间戳小于上次生成ID的时间戳时
        if (currentTimestamp < lastTimestamp) {
            throw new RuntimeException("Clock moved backwards, refusing to generate ID（时间戳回退错误，ID生成失败）");
        }
        // 时间戳等于上次生成ID的时间戳时
        if (currentTimestamp == lastTimestamp) {
            sequence = (sequence + 1) & MAX_SEQUENCE;
            if (sequence == 0) {
                currentTimestamp = getNextTimestamp();
            }
        } else {
            sequence = 0L;
        }

        lastTimestamp = currentTimestamp;

        return (((currentTimestamp - START_TIMESTAMP) << TIMESTAMP_LEFT) | sequence) + "";
    }

    /**
     * 获取大于上次生成ID的时间戳的时间戳
     * @return timestamp
     */
    private long getNextTimestamp() {
        long timestamp = System.currentTimeMillis();
        while (timestamp <= lastTimestamp) {
            timestamp = System.currentTimeMillis();
        }
        return timestamp;
    }

}

