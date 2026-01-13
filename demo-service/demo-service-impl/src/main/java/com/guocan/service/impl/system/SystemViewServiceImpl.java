package com.guocan.service.impl.system;

import java.util.Set;

import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.github.wenhao.jpa.Specifications;
import com.guocan.dao.entity.admin.AdminUser;
import com.guocan.dao.entity.admin.Menu;
import com.guocan.dao.entity.admin.Role;
import com.guocan.dao.repository.AdminUserRepository;
import com.guocan.dao.repository.MenuRepository;
import com.guocan.dao.repository.RoleRepository;
import com.guocan.service.PageService;

import com.guocan.service.model.req.LoginReq;
import com.guocan.service.model.req.MenuViewReq;
import com.guocan.service.model.req.RoleViewReq;
import com.guocan.service.model.req.UserViewReq;
import com.guocan.service.model.vo.MenuVo;
import com.guocan.service.model.vo.RoleVo;
import com.guocan.service.model.vo.UserVo;
import com.guocan.service.result.PageResult;
import com.guocan.service.result.PlainResult;
import com.guocan.service.system.SystemViewService;

import lombok.extern.slf4j.Slf4j;

/**
 * 
 * @ClassName: SystemViewService
 * @Description: 系统读取相关服务
 * @author guocan
 * @date 2020年4月1日 下午5:13:53
 *
 */
@Service
@Transactional(readOnly = true)
@Slf4j
public class SystemViewServiceImpl implements SystemViewService, PageService {

	@Autowired
	private AdminUserRepository adminUserRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private MenuRepository menuRepository;

	@Override
	public PageResult<UserVo> findUser(@Valid UserViewReq userViewReq) {
		Specification<AdminUser> specification = Specifications.<AdminUser>and()
				.eq(StringUtils.isNotEmpty(userViewReq.getLoginName()), "loginName", userViewReq.getLoginName())
				.eq(StringUtils.isNotEmpty(userViewReq.getPhoneNum()), "phoneNum", userViewReq.getPhoneNum())
				.eq(StringUtils.isNotEmpty(userViewReq.getRealName()), "realName", userViewReq.getRealName()).build();
		Page<AdminUser> page = adminUserRepository.findAll(specification,
				userViewReq.pageable(Sort.Direction.DESC, "createDateTime"));
		return from(page, user -> {
			return new UserVo(user);
		});
	}

	@Override
	public PlainResult<UserVo> findUserById(Long userId) {

		AdminUser adminUser = this.adminUserRepository.findById(userId).orElse(null);
		if (adminUser == null) {
			return new PlainResult<UserVo>();
		}
		return new PlainResult<UserVo>(new UserVo(adminUser));
	}

	@Override
	public PageResult<RoleVo> findRole(RoleViewReq roleViewReq) {
		Specification<Role> specification = Specifications.<Role>and()
				.eq(StringUtils.isNotEmpty(roleViewReq.getName()), "name", roleViewReq.getName()).build();
		Page<Role> page = this.roleRepository.findAll(specification,
				roleViewReq.pageable(Sort.Direction.DESC, "createDateTime"));
		return from(page, role -> {
			return new RoleVo(role, roleViewReq.isBuildMenu());
		});
	}

	@Override
	public PlainResult<RoleVo> findRoleById(Long roleId) {
		Role role = this.roleRepository.findById(roleId).orElse(null);
		if (role == null) {
			return new PlainResult<RoleVo>();
		}
		return new PlainResult<RoleVo>(new RoleVo(role));
	}

	@Override
	public PageResult<MenuVo> findMenu(@Valid MenuViewReq menuViewReq) {
		// 查询顶级菜单
		Specification<Menu> specification = Specifications.<Menu>and().eq("root", true)
				.like(StringUtils.isNotEmpty(menuViewReq.getName()), "name", "%" + menuViewReq.getName() + "%").build();
		Page<Menu> page = this.menuRepository.findAll(specification,
				menuViewReq.pageable(Sort.Direction.DESC, "createDateTime"));
		return from(page, (x) -> new MenuVo(x, menuViewReq.isCasde()));
	}

	@Override
	public PlainResult<MenuVo> findMenuById(Long menuId) {
		Menu menu = this.menuRepository.findById(menuId).orElse(null);
		if (menu == null) {
			return new PlainResult<MenuVo>();
		}
		return new PlainResult<MenuVo>(new MenuVo(menu, false));
	}

	@Override
	public AdminUser findOne(@Valid LoginReq loginReq) {
		Specification<AdminUser> specification = Specifications.<AdminUser>and()
				.eq("loginName", loginReq.getLoginName()).build();
		AdminUser adminUser = adminUserRepository.findOne(specification).orElse(null);
		if (adminUser != null) {
			Role role = adminUser.getRole();
			Set<Menu> memus = role.getMenus();
			for (Menu menu : memus) {
				log.info("findOneUser has menus--> :{}", menu.getName());
			}
		}
		return adminUser;
	}

}
