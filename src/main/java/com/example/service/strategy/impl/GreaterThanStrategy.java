package com.example.service.strategy.impl;

import com.example.constant.Operation;
import com.example.dto.SearchRequestDto;
import com.example.service.strategy.FilterStrategy;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Component;

@Component
public class GreaterThanStrategy implements FilterStrategy {
    @Override
    public Operation getOperation() {
        return Operation.GREATER_THAN;
    }

    @Override
    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto requestDto) {
        return cb.greaterThan(root.get(requestDto.getColumn()), requestDto.getValue());
    }
}
