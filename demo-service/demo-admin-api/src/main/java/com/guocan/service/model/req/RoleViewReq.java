package com.guocan.service.model.req;



import com.guocan.service.model.PageReq;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class RoleViewReq extends PageReq {

	private String name;
	
	private boolean buildMenu;

}
