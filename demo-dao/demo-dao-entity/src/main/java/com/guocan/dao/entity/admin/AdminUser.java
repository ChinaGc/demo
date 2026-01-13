package com.guocan.dao.entity.admin;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Where;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.digest.DigestUtil;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @ClassName: AdminUser
 * @Description: JPA实体 后台用户
 * @author guocan
 * @date 2020年3月23日 下午10:59:58
 *
 */
@Entity
@Table(name = "mibao_admin_user")
@Where(clause = "is_deleted = false")
@Getter
@Setter
@DynamicInsert
@DynamicUpdate // 只更新与数据库中相比变化的字段
public class AdminUser extends AdminBaseEntity {

	/**
	 * @Fields serialVersionUID : 序列化Id
	 */
	private static final long serialVersionUID = 3569683185896264954L;

	/**
	 * 登录名
	 */
	@Column(length = 32, nullable = false, unique = true)
	private String loginName;

	/**
	 * 手机号
	 */
	@Column(length = 11, nullable = false)
	private String phoneNum;

	/**
	 * 真实姓名
	 */
	@Column(length = 10, nullable = false)
	private String realName;

	/**
	 * 密码
	 */
	@Column(length = 64, nullable = false)
	private String password;

	/**
	 * md5密码盐值
	 */
	@Column(length = 10, nullable = false)
	private String salt;

	/**
	 * 用户拥有角色
	 */
//	@ManyToMany(fetch = FetchType.EAGER) // 关系维护端
//	@JoinTable(name = "mibao_admin_user_role", joinColumns = {
//			@JoinColumn(name = "admin_user_id") }, inverseJoinColumns = { @JoinColumn(name = "role_id") })
//	private Set<Role> roles = new HashSet<>();

	/**
	 * 用户拥有角色 ,用户关系维护端
	 */
	@ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	@JoinColumn(name = "role_id")
	private Role role;

	/**
	 * 状态
	 */
	private boolean status = true;

	@Override
	protected void onPrePersist() {
		this.salt = RandomUtil.randomString(10);
		this.password = DigestUtil.md5Hex(password + salt); // 生成带盐值密码
	}

	public boolean checkPass(String password) {
		return DigestUtil.md5Hex(password + salt).equals(this.password);
	}
}
