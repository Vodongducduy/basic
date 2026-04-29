package com.example.service.strategy.impl;

import com.example.constant.Operation;
import com.example.dto.SearchRequestDto;
import com.example.service.strategy.FilterStrategy;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class InStrategy implements FilterStrategy {
    @Override
    public Operation getOperation() {
        return Operation.IN;
    }

    @Override
    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto requestDto) {
        String[] split = requestDto.getValue().split(",");
        return root.get(requestDto.getColumn()).in(Arrays.asList(split));
    }
}
