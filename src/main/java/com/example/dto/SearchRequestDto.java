package com.example.dto;

import com.example.constant.Operation;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SearchRequestDto {
    private String column;
    private String value;
    private Operation operation;
    private String joinTable;
}
