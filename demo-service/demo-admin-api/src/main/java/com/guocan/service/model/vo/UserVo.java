package com.guocan.service.model.vo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.guocan.dao.entity.admin.AdminUser;

import lombok.Data;

/**
 * 
 * @ClassName: UserVo
 * @Description: 用户视图模型
 * @author guocan
 * @date 2020年4月1日 下午5:05:44
 *
 */
@Data
public class UserVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5044142684500570156L;

	private Long id;

	private String loginName;

	private String phoneNum;

	private String realName;

	private boolean status;

	private List<MenuVo> ownerMenus; // 拥有菜单权限

	private String createBy;

	private Date createTime;

	private String updateBy;

	private Date updateTime;

	private String roleName;
	
	private Long roleId;

	public UserVo(AdminUser adminUser) {
		this.id = adminUser.getId();
		this.loginName = adminUser.getLoginName();
		this.phoneNum = adminUser.getPhoneNum();
		this.realName = adminUser.getRealName();
		this.status = adminUser.isStatus();
		this.createBy = adminUser.getCreateBy().getLoginName();
		this.createTime = adminUser.getCreateDateTime();
		this.updateBy = adminUser.getUpdatedBy().getLoginName();
		this.updateTime = adminUser.getUpdateDateTime();
		this.roleName = adminUser.getRole().getName();
		this.roleId = adminUser.getRole().getId();
	}

}
