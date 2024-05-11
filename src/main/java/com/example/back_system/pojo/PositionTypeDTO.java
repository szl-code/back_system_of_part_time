package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PositionTypeDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String positionTypeId;

    private String name;

    private List<PositionTypeDTO> kids;

    private String createBy;

    private LocalDateTime createTime;

    private String updateBy;

    private LocalDateTime updateTime;

    private String delFlag; // 逻辑删除状态（0未删除 1已删除），默认为0

}
