package com.guocan.service.model.req;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.guocan.dao.entity.admin.AdminUser;

import lombok.Data;

@Data
public class UserCreateReq {

    @NotBlank(message = "loginName不能为空")
    private String loginName;

    @NotBlank(message = "password不能为空")
    private String password;

    @NotBlank(message = "phoneNum不能为空")
    private String phoneNum;

    @NotBlank(message = "realName不能为空")
    private String realName;

    @NotNull(message = "roleId不能为空")
    private Long roleId;
    
    private boolean status;

	public AdminUser toAdminUser() {
		AdminUser adminUser = new AdminUser();
		adminUser.setLoginName(loginName);
		adminUser.setPassword(password);
		adminUser.setPhoneNum(phoneNum);
		adminUser.setRealName(realName);
		adminUser.setStatus(status);
		return adminUser;
	}
}
