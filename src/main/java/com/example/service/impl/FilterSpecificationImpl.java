package com.example.service.impl;

import com.example.constant.GlobalOperator;
import com.example.constant.Operation;
import com.example.dto.SearchRequestDto;
import com.example.service.FiltersSpecification;
import com.example.service.strategy.FilterStrategy;
import com.example.service.strategy.GlobalOperatorStrategy;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FilterSpecificationImpl<T> implements FiltersSpecification<T> {

    private final Map<Operation, FilterStrategy> strategyMap;
    private final Map<GlobalOperator, GlobalOperatorStrategy> logicalStrategyMap;

    @Autowired
    public FilterSpecificationImpl(List<FilterStrategy> strategies,
            List<GlobalOperatorStrategy> logicalStrategies) {
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(FilterStrategy::getOperation, strategy -> strategy));
        this.logicalStrategyMap = logicalStrategies.stream()
                .collect(Collectors.toMap(GlobalOperatorStrategy::getGlobalOperator, strategy -> strategy));
    }

    @Override
    @NonNull
    public Specification<T> getSearchSpecification(List<SearchRequestDto> searchRequestDtos,
            GlobalOperator globalOperator) {
        return (@NonNull Root<T> root, @NonNull CriteriaQuery<?> query, @NonNull CriteriaBuilder criteriaBuilder) -> {
            query.distinct(true);

            List<Predicate> predicates = new ArrayList<>();

            for (SearchRequestDto requestDto : searchRequestDtos) {
                FilterStrategy strategy = strategyMap.get(requestDto.getOperation());
                if (strategy == null) {
                    throw new IllegalStateException("Unexpected Operation: " + requestDto.getOperation());
                }
                predicates.add(strategy.buildPredicate(root, criteriaBuilder, requestDto));
            }

            GlobalOperatorStrategy globalStrategy = logicalStrategyMap.get(globalOperator);
            if (globalStrategy == null) {
                throw new IllegalStateException("Unexpected GlobalOperator: " + globalOperator);
            }
            return globalStrategy.combine(criteriaBuilder, predicates.toArray(new Predicate[0]));
        };
    }
}
