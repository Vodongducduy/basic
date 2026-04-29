package com.example.service.strategy.impl;

import com.example.constant.Operation;
import com.example.dto.SearchRequestDto;
import com.example.service.strategy.FilterStrategy;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Component;

@Component
public class JoinStrategy implements FilterStrategy {
    @Override
    public Operation getOperation() {
        return Operation.JOIN;
    }

    @Override
    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, SearchRequestDto requestDto) {
        // Dùng LEFT JOIN để tránh mất dữ liệu khi không có bản ghi liên quan.
        // query.distinct(true) được xử lý ở FilterSpecificationImpl để tránh duplicate
        // rows.
        return cb.equal(
                root.join(requestDto.getJoinTable(), JoinType.LEFT).get(requestDto.getColumn()),
                requestDto.getValue());
    }
}
