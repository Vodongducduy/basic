package com.example.dto;

import com.example.constant.GlobalOperator;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchQueryRequest {
    private List<SearchRequestDto> filters;
    private GlobalOperator operator = GlobalOperator.AND; // Default to AND
    private Integer offset;
    private Integer limit;
    
    // Sorting (optional but recommended)
    private String sortBy;
    private String sortDirection; // "ASC" or "DESC"
}
