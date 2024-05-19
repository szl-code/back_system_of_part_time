package com.example.back_system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class PositionTypeDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String positionTypeId;

    private String name;

    private List<PositionTypeDTO> kids;

}
