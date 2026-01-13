package com.guocan.service.model.req;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

import com.guocan.dao.entity.admin.Role;

import lombok.Data;

@Data
public class RoleCreateReq {

	@NotBlank
	private String name;
	
	@NotEmpty
	private Long[] menuIds;

	public Role toRole() {
		Role role = new Role();
		role.setName(name);
		return role;
	}
}
