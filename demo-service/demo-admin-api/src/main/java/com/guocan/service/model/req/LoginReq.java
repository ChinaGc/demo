package com.guocan.service.model.req;

import javax.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class LoginReq {

	@NotBlank(message = "loginName不能为空")
	private String loginName;
	@NotBlank(message = "password不能为空")
	private String password;
}
