package com.example.service.strategy.impl;

import com.example.constant.Operation;
import com.example.dto.SearchRequestDto;
import com.example.service.strategy.FilterStrategy;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Component;

@Component
public class BetweenStrategy implements FilterStrategy {
    @Override
    public Operation getOperation() {
        return Operation.BETWEEN;
    }

    @Override
    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto requestDto) {
        String[] split = requestDto.getValue().split(",");
        return cb.between(root.get(requestDto.getColumn()), split[0].trim(), split[1].trim());
    }
}
