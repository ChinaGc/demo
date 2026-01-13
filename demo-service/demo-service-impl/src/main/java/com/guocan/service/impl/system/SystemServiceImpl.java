package com.guocan.service.impl.system;

import org.springframework.beans.factory.annotation.Autowired;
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
import com.guocan.service.model.req.MenuCreateReq;
import com.guocan.service.model.req.MenuEditReq;
import com.guocan.service.model.req.RoleCreateReq;
import com.guocan.service.model.req.RoleEditReq;
import com.guocan.service.model.req.UserCreateReq;
import com.guocan.service.model.req.UserEditReq;
import com.guocan.service.result.BaseResult;
import com.guocan.service.system.SystemService;


/**
 * 
 * @ClassName: SystemService
 * @Description: 系统写入相关服务
 * @author guocan
 * @date 2020年4月1日 下午5:24:02
 *
 */
@Service
@Transactional
public class SystemServiceImpl implements SystemService {

	@Autowired
	private MenuRepository menuRepository;

	@Autowired
	private AdminUserRepository adminUserRepository;

	@Autowired
	private RoleRepository roleRepository;

	/* (非 Javadoc)
	* <p>Title: createUser</p>
	* <p>Description: </p>
	* @param userCreateReq
	* @return
	* @see com.guocan.service.impl.system.SystemService#createUser(com.guocan.service.model.req.UserCreateReq)
	*/
	@Override
	public BaseResult createUser(UserCreateReq userCreateReq) {
		AdminUser adminUser = this.adminUserRepository.findByLoginName(userCreateReq.getLoginName());
		if (adminUser != null) {
			return BaseResult.error(userCreateReq.getLoginName() + "已存在");
		}
		adminUser = userCreateReq.toAdminUser();
		Role role = this.roleRepository.findById(userCreateReq.getRoleId()).orElse(null);
		adminUser.setRole(role);
		this.adminUserRepository.save(adminUser);
		return BaseResult.success();
	}

	/* (非 Javadoc)
	* <p>Title: editUser</p>
	* <p>Description: </p>
	* @param userEditReq
	* @return
	* @see com.guocan.service.impl.system.SystemService#editUser(com.guocan.service.model.req.UserEditReq)
	*/
	@Override
	public BaseResult editUser(UserEditReq userEditReq) {
		AdminUser adminUser = this.adminUserRepository.findById(userEditReq.getId()).orElse(null);
		if (adminUser != null) {
			userEditReq.toValue(adminUser);
			Role role = this.roleRepository.findById(userEditReq.getRoleId()).orElse(null);
			adminUser.setRole(role);
		}
		return BaseResult.success();
	}

	/* (非 Javadoc)
	* <p>Title: deleteUser</p>
	* <p>Description: </p>
	* @param userIds
	* @return
	* @see com.guocan.service.impl.system.SystemService#deleteUser(java.lang.Long[])
	*/
	@Override
	public BaseResult deleteUser(Long[] userIds) {
		for (Long userId : userIds) {
			this.adminUserRepository.deleteById(userId);
		}
		return BaseResult.success();
	}

	/* (非 Javadoc)
	* <p>Title: createRole</p>
	* <p>Description: </p>
	* @param createReq
	* @return
	* @see com.guocan.service.impl.system.SystemService#createRole(com.guocan.service.model.req.RoleCreateReq)
	*/
	@Override
	public BaseResult createRole(RoleCreateReq createReq) {
		Role role = this.roleRepository.findByName(createReq.getName());
		if (role != null) {
			return BaseResult.error(createReq.getName() + "已存在");
		}
		role = createReq.toRole();
		Long[] menuIds = createReq.getMenuIds();
		for (Long menuId : menuIds) {
			Menu menu = this.menuRepository.findById(menuId).orElse(null);
			if (menu != null) {
				role.addMenu(menu);
				Menu parentMenu = menu.getParentMenu();
				if(parentMenu != null) {
					role.addMenu(parentMenu);
					role.addMenu(parentMenu.getParentMenu());
				}
			}
		}
		this.roleRepository.save(role);
		return BaseResult.success();
	}

	/* (非 Javadoc)
	* <p>Title: editRole</p>
	* <p>Description: </p>
	* @param roleEditReq
	* @return
	* @see com.guocan.service.impl.system.SystemService#editRole(com.guocan.service.model.req.RoleEditReq)
	*/
	@Override
	public BaseResult editRole(RoleEditReq roleEditReq) {
		Specification<Role> specification = Specifications.<Role>and().eq("name", roleEditReq.getName())
				.notIn("id", roleEditReq.getId()).build();
		long count = this.roleRepository.count(specification);
		if (count > 0) {
			return BaseResult.error(roleEditReq.getName() + "已存在");
		}
		Role role = this.roleRepository.findById(roleEditReq.getId()).orElse(null);
		if (role != null) {
			roleEditReq.toValue(role);
			role.clearMenus();
			Long[] menuIds = roleEditReq.getMenuIds();
			for (Long menuId : menuIds) {
				Menu menu = this.menuRepository.findById(menuId).orElse(null);
				if (menu != null) {
					role.addMenu(menu);
					Menu parentMenu = menu.getParentMenu();
					if(parentMenu != null) {
						role.addMenu(parentMenu);
						role.addMenu(parentMenu.getParentMenu());
					}
				}
			}
		}

		return BaseResult.success();
	}

	/* (非 Javadoc)
	* <p>Title: createMenu</p>
	* <p>Description: </p>
	* @param menuCreateReq
	* @return
	* @see com.guocan.service.impl.system.SystemService#createMenu(com.guocan.service.model.req.MenuCreateReq)
	*/
	@Override
	public BaseResult createMenu(MenuCreateReq menuCreateReq) {
		Menu menu = menuCreateReq.toMenu();
		if (menuCreateReq.getParentIds().length > 1) {
			Long parentId = menuCreateReq.getParentIds()[1];
			Menu parentMenu = this.menuRepository.findById(parentId).orElse(null);
			menu.setParentMenu(parentMenu);
		} else if (menuCreateReq.getParentIds().length == 1) {
			Long parentId = menuCreateReq.getParentIds()[0];
			Menu parentMenu = this.menuRepository.findById(parentId).orElse(null);
			menu.setParentMenu(parentMenu);
		}
		this.menuRepository.save(menu);
		return BaseResult.success();
	}

	/* (非 Javadoc)
	* <p>Title: editMenu</p>
	* <p>Description: </p>
	* @param menuEditReq
	* @return
	* @see com.guocan.service.impl.system.SystemService#editMenu(com.guocan.service.model.req.MenuEditReq)
	*/
	@Override
	public BaseResult editMenu(MenuEditReq menuEditReq) {
		Menu menu = this.menuRepository.findById(menuEditReq.getId()).orElse(null);
		if (menu != null) {
			menuEditReq.toValue(menu);
		}
		return BaseResult.success();
	}

	/* (非 Javadoc)
	* <p>Title: deleteMenu</p>
	* <p>Description: </p>
	* @param array
	* @return
	* @see com.guocan.service.impl.system.SystemService#deleteMenu(java.lang.Long[])
	*/
	@Override
	public BaseResult deleteMenu(Long[] array) {
		for (Long menuId : array) {
			this.menuRepository.deleteById(menuId);
//    		Menu menu = this.menuRepository.findById(menuId).orElse(null);
//    		if(menu != null) {
//    			menu.markDeleted();
//    			menu.getChildMenus().forEach(cmenu->{
//    				cmenu.markDeleted();
//    			});
//    		}
		}
		return BaseResult.success();
	}

	/* (非 Javadoc)
	* <p>Title: deleteRole</p>
	* <p>Description: </p>
	* @param roleIds
	* @return
	* @see com.guocan.service.impl.system.SystemService#deleteRole(java.lang.Long[])
	*/
	@Override
	public BaseResult deleteRole(Long[] roleIds) {
		for (Long roleId : roleIds) {
			this.roleRepository.deleteById(roleId);
		}
		return BaseResult.success();
	}

}
