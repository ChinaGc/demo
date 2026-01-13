package com.guocan.dao.entity.admin;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @ClassName: Role
 * @Description: 后台角色
 * @author guocan
 * @date 2020年3月31日 上午10:24:35
 *
 */
@Entity
@Getter
@Setter
@Table(name = "mibao_admin_role")
@DynamicInsert
@DynamicUpdate
public class Role extends AdminBaseEntity {

	/**
	 * @Fields serialVersionUID : 角色序列化
	 */
	private static final long serialVersionUID = 2541320059803374705L;

	/**
	 * 拥有该角色的用户
	 */
	@OneToMany(mappedBy = "role", fetch = FetchType.LAZY, orphanRemoval = true)
	private List<AdminUser> users;

	@Column(length = 10)
	private String name;

	/**
	 * 该角色所拥有的菜单
	 */
	@ManyToMany(fetch = FetchType.LAZY) // 角色作为关系维护端 inverseJoinColumns=>被维护端主键
	@JoinTable(name = "mibao_admin_role_menu", joinColumns = { @JoinColumn(name = "role_id") }, inverseJoinColumns = {
			@JoinColumn(name = "menu_id") })
	private Set<Menu> menus = new HashSet<>();

	/**
	 * 关系维护端负责维护关系
	 */
	public void addMenu(Menu menu) {
		if (menu == null) {
			return;
		}
		if (!this.menus.contains(menu)) {
			this.menus.add(menu);
		}
	}

	public void removeMenu(Menu menu) {
		if (this.menus.contains(menu)) {
			this.menus.remove(menu);
		}
	}

	public void clearMenus() {
		this.menus.clear();
	}
}
