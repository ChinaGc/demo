package com.guocan.service.model.req;


import com.guocan.service.model.PageReq;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuViewReq extends PageReq {

	private String name;
	
	private boolean casde;
}
