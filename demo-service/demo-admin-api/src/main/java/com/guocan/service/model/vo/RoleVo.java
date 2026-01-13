package com.guocan.service.model.vo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Set;

import com.google.common.collect.Lists;
import com.guocan.dao.entity.admin.Menu;
import com.guocan.dao.entity.admin.Role;

import lombok.Data;

@Data
public class RoleVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5008525252385465473L;

	private Long id;

	private String roleName;
	
	private Date createTime;

	private String createBy;

	private Date updateTime;

	private String updateBy;

	// 角色拥有的菜单权限
	private List<MenuVo> menus;

	public RoleVo(Role role) {
		this(role, true);
	}

	public RoleVo(Role role, boolean buildMenu) {
		this.id = role.getId();
		this.roleName = role.getName();
		this.createTime = role.getCreateDateTime();
		this.createBy = role.getCreateBy().getLoginName();
		this.updateTime = role.getUpdateDateTime();
		this.updateBy = role.getUpdatedBy().getLoginName();
		if (buildMenu) {
			this.menus = buildTree(role.getMenus());
		}
	}

	public static List<MenuVo> buildTree(Set<Menu> menus) {
		// 1.得出一级菜单
		List<MenuVo> menusVo1 = Lists.newArrayList();
		for (Menu menu : menus) {
			if (menu.getParentMenu() == null) {
				menusVo1.add(MenuVo.toVo(menu));
			}
		}

		// 2.二级菜单
		for (MenuVo menuVo : menusVo1) {
			List<Menu> menus2 = findChildMenuByParent(menus, menuVo.getId());
			menuVo.setChildMenusVo(MenuVo.toVo(menus2));
			// 3. 三级菜单
			for (MenuVo menuVo2 : menuVo.getChildMenusVo()) {
				List<Menu> menus3 = findChildMenuByParent(menus, menuVo2.getId());
				menuVo2.setChildMenusVo(MenuVo.toVo(menus3));
			}
		}
		return menusVo1;

	}

	private static List<Menu> findChildMenuByParent(Set<Menu> menus, Long parentId) {
		List<Menu> childMenus = Lists.newArrayList();
		for (Menu menu : menus) {
			if (menu.getParentMenu() == null) {
				continue;
			}
			if (menu.getParentMenu().getId().longValue() == parentId.longValue()) {
				childMenus.add(menu);
			}
		}
		return childMenus;
	}
}
