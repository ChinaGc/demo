package com.guocan.service.model.req;



import com.guocan.dao.entity.admin.Menu;

import lombok.Data;

@Data
public class MenuEditReq {

	private Long id;
	
	private String name;
	
	private String url;
	
	private String icon;
	
	private String permissionCode;

	public void toValue(Menu menu) {
		menu.setName(name);
		menu.setUrl(url);
		menu.setIcon(icon);
		menu.setPermissionCode(permissionCode);
	}
	
}
