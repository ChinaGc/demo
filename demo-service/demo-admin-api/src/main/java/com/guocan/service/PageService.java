package com.guocan.service;

import java.io.Serializable;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.guocan.service.result.PageResult;

public interface PageService {

	default <T extends Serializable> PageResult<T> from(org.springframework.data.domain.Page<T> page) {
		return new PageResult<T>(page.getTotalElements(), page.getContent());
	}

	default <R extends Serializable, T extends Serializable> PageResult<T> from(
			org.springframework.data.domain.Page<R> page, Function<R, T> converter) {
		List<T> content = page.getContent().stream().map(converter).collect(Collectors.toList());
		return new PageResult<T>(page.getTotalElements(), content);
	}
}
