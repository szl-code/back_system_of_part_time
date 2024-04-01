package com.example.back_system.pojo;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import lombok.Data;

import java.util.List;

@Data
public class MyPage<T> {
    protected List<T> records;
    protected long total;
    protected long size;
    protected long current;
}
