package com.example.service;

import com.example.constant.GlobalOperator;
import com.example.dto.SearchRequestDto;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.lang.NonNull;

public interface FiltersSpecification<T> {

    @NonNull
    Specification<T> getSearchSpecification(List<SearchRequestDto> searchRequestDtos, GlobalOperator globalOperator);
}
