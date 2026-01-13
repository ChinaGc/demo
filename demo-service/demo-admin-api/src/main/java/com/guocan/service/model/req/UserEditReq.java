package com.guocan.service.model.req;

import javax.validation.constraints.NotNull;

import com.guocan.dao.entity.admin.AdminUser;

import cn.hutool.crypto.digest.DigestUtil;
import lombok.Data;

@Data
public class UserEditReq {

	private String loginName;

	private String password;

	private String phoneNum;

	private String realName;

	private Long roleId;

	@NotNull
	private Long id;

	public void toValue(AdminUser adminUser) {
		adminUser.setLoginName(loginName);
		if (password != null) {
			adminUser.setPassword(DigestUtil.md5Hex(password + adminUser.getSalt()));
		}
		adminUser.setPhoneNum(phoneNum);
		adminUser.setRealName(realName);
	}
}
