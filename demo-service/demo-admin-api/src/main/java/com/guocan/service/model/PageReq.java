package com.guocan.service.model;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import lombok.Data;

@Data
public class PageReq {

    @Min(1)
    protected Integer pageNum = 1;
    
    @Min(1)
    @Max(100)
    protected Integer pageSize = 10;
    
    public Pageable pageable() {
        return org.springframework.data.domain.PageRequest.of(pageNum - 1, pageSize);
    }

    public Pageable pageable(Sort sort) {
        return org.springframework.data.domain.PageRequest.of(pageNum - 1, pageSize, sort);
    }

    public Pageable pageable(Sort.Direction direction, String... properties) {
        return org.springframework.data.domain.PageRequest.of(pageNum - 1, pageSize, direction, properties);
    }
 
}
