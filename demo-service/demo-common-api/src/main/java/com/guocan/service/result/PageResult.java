package com.guocan.service.result;

import java.io.Serializable;
import java.util.List;

import com.google.common.collect.Lists;

public class PageResult<T extends Serializable> extends BaseResult implements Serializable {

	private static final long serialVersionUID = 1453224020829563569L;

	private long totalCount;

	private List<T> data = Lists.newArrayList();

	public PageResult() {
		super();
	}

	public PageResult(long totalCount, List<T> data) {
		this.totalCount = totalCount;
		this.data = data;
	}

	public long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(long totalCount) {
		this.totalCount = totalCount;
	}

	public List<T> getData() {
		return data;
	}

	public void setData(List<T> data) {
		this.data = data;
	}

	public void setTotalCountLong(long totalCount) {
		this.totalCount = (int) totalCount;
	}
}
