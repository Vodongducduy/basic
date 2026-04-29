package com.example.service.strategy;

import com.example.constant.GlobalOperator;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;

public interface GlobalOperatorStrategy {
    GlobalOperator getGlobalOperator();
    
    Predicate combine(CriteriaBuilder cb, Predicate[] predicates);
}
