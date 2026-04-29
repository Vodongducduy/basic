package com.example.repository;

import com.example.dto.SearchQueryRequest;
import com.example.service.FiltersSpecification;

import org.springframework.lang.NonNull;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Component;

@Component
public class SearchExecutor {

    private final FiltersSpecification<?> filtersSpecification;

    public SearchExecutor(FiltersSpecification<?> filtersSpecification) {
        this.filtersSpecification = filtersSpecification;
    }

    public <T> Page<T> execute(JpaSpecificationExecutor<T> repository, SearchQueryRequest request) {
        // 1. Create Specification from existing logic
        @SuppressWarnings("unchecked")
        Specification<T> spec = (Specification<T>) filtersSpecification
                .getSearchSpecification(request.getFilters(), request.getOperator());

        // 2. Handle Pagination & Sorting
        Pageable pageable = getPageable(request);

        return repository.findAll(spec, pageable);
    }

    @NonNull
    private Pageable getPageable(SearchQueryRequest request) {
        Sort sort = Sort.unsorted();
        if (request.getSortBy() != null && !request.getSortBy().isEmpty()) {
            Sort.Direction direction = "DESC".equalsIgnoreCase(request.getSortDirection())
                    ? Sort.Direction.DESC
                    : Sort.Direction.ASC;
            sort = Sort.by(direction, request.getSortBy());
        }

        if (request.getLimit() != null && request.getLimit() > 0) {
            int offset = (request.getOffset() != null) ? request.getOffset() : 0;
            // PageRequest uses zero-based page index: page = offset / limit
            return PageRequest.of(offset / request.getLimit(), request.getLimit(), sort);
        }

        return sort.isSorted() ? Pageable.unpaged(sort) : Pageable.unpaged();
    }
}
