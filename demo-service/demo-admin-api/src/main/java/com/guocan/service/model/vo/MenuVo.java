package com.guocan.service.model.vo;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import com.google.common.collect.Lists;
import com.guocan.dao.entity.admin.Menu;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @ClassName: MenuVo
 * @Description: 菜单vo
 * @author guocan
 * @date 2020年4月1日 下午2:13:03
 *
 */
@Getter
@Setter
public class MenuVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2838770375407999509L;

	private Long id;

	private String icon;

	private String name;

	private String url;

	private String permissionCode;

	private boolean btn;
	
	private boolean root;

	private List<MenuVo> childMenusVo;

	private Date createTime;

	private String createBy;

	private Date updateTime;

	private String updateBy;

	public MenuVo() {
	}

	public MenuVo(Menu menu) {
		this(menu, false);
	}

	public MenuVo(Menu menu, boolean child) {
		this.id = menu.getId();
		this.icon = menu.getIcon();
		this.name = menu.getName();
		this.btn = menu.isBtn();
		this.root = menu.isRoot();
		this.url = menu.getUrl();
		this.permissionCode = menu.getPermissionCode();
		this.createBy = menu.getCreateBy().getLoginName();
		this.createTime = menu.getCreateDateTime();
		this.updateBy = menu.getUpdatedBy().getLoginName();
		this.updateTime = menu.getUpdateDateTime();
		if (child) {
			List<Menu> childMenus = menu.getChildMenus();
			for (Menu childMenu : childMenus) {
				MenuVo childMenuVo = toVo(childMenu);
				List<Menu> childBtns = childMenu.getChildMenus();
				for (Menu btn : childBtns) {
					MenuVo btnVo = toVo(btn);
					childMenuVo.addChild(btnVo);
				}
				this.addChild(childMenuVo);
			}
		}
	}

	public static MenuVo toVo(Menu menu) {
		return new MenuVo(menu);
	}

	public static List<MenuVo> toVo(Collection<Menu> menus) {
		List<MenuVo> menusVo = Lists.newArrayList();
		for (Menu menu : menus) {
			menusVo.add(toVo(menu));
		}
		return menusVo;
	}

	public void addChild(MenuVo menuVo) {
		if (this.childMenusVo == null) {
			this.childMenusVo = Lists.newArrayList();
		}
		this.childMenusVo.add(menuVo);
	}
}
