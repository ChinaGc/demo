package com.guocan.dao.entity.admin;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

import lombok.*;

@Entity
@Getter
@Setter
@Table(name = "mibao_admin_menu")
@Where(clause = "is_deleted = false")
public class Menu extends AdminBaseEntity {

	public Menu() {
		super();
	}

	public Menu(Menu parentMuMenu) {
		this.parentMenu = parentMuMenu;
	}

	/**
	 * @Fields serialVersionUID : 序列化id
	 */
	private static final long serialVersionUID = -8362667843306850476L;

	@Column(length = 32)
	private String icon;

	@Column(length = 10, nullable = false)
	private String name;

	@Column(length = 32)
	private String url;

	/**
	 * 是否是顶级菜单
	 */
	@Column(name = "is_root")
	private boolean root;
	
	/**
	 * 是否是按钮
	 */
	@Column(name = "is_btn")
	private boolean btn;
	
	/**
	 * 权限码
	 */
	@Column(length = 32)
	private String permissionCode;

	// orphanRemoval 如果删除关系，是否删除关系上的实体
	@OneToMany(mappedBy = "parentMenu", cascade = { CascadeType.PERSIST,
			CascadeType.REMOVE }, fetch = FetchType.LAZY, orphanRemoval = true) // 关系被维护端
	private List<Menu> childMenus = new ArrayList<>();

	@ManyToOne(fetch = FetchType.LAZY) // 关系维护端
	@JoinColumn(name = "parent_id")
	private Menu parentMenu;

	@ManyToMany(fetch = FetchType.LAZY, mappedBy = "menus") // 关系被维护端
	private Set<Role> roles = new HashSet<>();

	public void addMenu(Menu menu) {
		this.childMenus.add(menu);
	}

	@Override
	protected void onPrePersist() {
		this.root = parentMenu == null;
		this.btn = permissionCode != null;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Menu other = (Menu) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

}
