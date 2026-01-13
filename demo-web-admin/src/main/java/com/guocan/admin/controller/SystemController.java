package com.guocan.admin.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.guocan.admin.annotation.Permissions;
import com.guocan.service.model.req.MenuCreateReq;
import com.guocan.service.model.req.MenuEditReq;
import com.guocan.service.model.req.MenuViewReq;
import com.guocan.service.model.req.RoleCreateReq;
import com.guocan.service.model.req.RoleEditReq;
import com.guocan.service.model.req.RoleViewReq;
import com.guocan.service.model.req.UserCreateReq;
import com.guocan.service.model.req.UserEditReq;
import com.guocan.service.model.req.UserViewReq;
import com.guocan.service.model.vo.MenuVo;
import com.guocan.service.model.vo.RoleVo;
import com.guocan.service.model.vo.UserVo;
import com.guocan.service.result.BaseResult;
import com.guocan.service.result.PageResult;
import com.guocan.service.result.PlainResult;
import com.guocan.service.system.SystemService;
import com.guocan.service.system.SystemViewService;

/**
 * 
 * @ClassName: SystemController
 * @Description: 后台管理接口的http入口
 * @Permissionsor guocan
 * @date 2019年4月23日 上午11:56:17
 *
 */
@RestController
@RequestMapping("/system")
public class SystemController {

	@Autowired
	private SystemViewService systemViewService;

	@Autowired
	private SystemService systemService;

	// 获取用户列表分页
	@Permissions(verifyLogin = true, value = "system.user.list")
	@GetMapping("/user/list")
	public PageResult<UserVo> getUserList(@Valid UserViewReq userReq) {
		return this.systemViewService.findUser(userReq);
	}

	// 获取单个用户信息
	@Permissions(verifyLogin = true, value = "system.user.view")
	@GetMapping("/user/view/{userId}")
	public PlainResult<UserVo> getUserList(@PathVariable Long userId) {
		return this.systemViewService.findUserById(userId);
	}

	// 添加系统用户
	@Permissions(verifyLogin = true, value = "system.user.add")
	@PostMapping("/user/add")
	public BaseResult addUser(@RequestBody @Valid UserCreateReq userCreateReq) {
		return this.systemService.createUser(userCreateReq);
	}

	@Permissions(verifyLogin = true, value = "system.user.del")
	@PostMapping("/user/del")
	public BaseResult delUser(@RequestBody Long[] menuIds) {
		return systemService.deleteUser(menuIds);
	}

	@Permissions(verifyLogin = true, value = "system.user.edit")
	@PostMapping("/user/edit")
	public BaseResult editUser(@RequestBody @Valid UserEditReq userEditReq) {
		return this.systemService.editUser(userEditReq);
	}

	// 查询角色分页列表
	@Permissions(verifyLogin = true, value = "system.role.list")
	@GetMapping("/role/list")
	public PageResult<RoleVo> getRoleList(@Valid RoleViewReq roleViewReq) {
		return this.systemViewService.findRole(roleViewReq);
	}

	// 查询角色信息
	@Permissions(verifyLogin = true, value = "system.role.view")
	@GetMapping("/role/{roleId}")
	public PlainResult<RoleVo> getRole(@PathVariable("roleId") Long roleId) {
		return this.systemViewService.findRoleById(roleId);
	}

	// 添加角色
	@Permissions(verifyLogin = true, value = "system.role.add")
	@PostMapping("/role/add")
	public BaseResult addRole(@RequestBody @Valid RoleCreateReq createReq) {
		return this.systemService.createRole(createReq);
	}

	// 编辑角色
	@Permissions(verifyLogin = true, value = "system.role.edit")
	@PostMapping("/role/edit")
	public BaseResult editRole(@RequestBody @Valid RoleEditReq roleEditReq) {
		return this.systemService.editRole(roleEditReq);
	}

	// 分配角色权限
	@Permissions(verifyLogin = true, value = "system.role.del")
	@PostMapping("/role/del")
	public BaseResult delRole(@RequestBody Long[] roleIds) {
		return this.systemService.deleteRole(roleIds);
	}

	// 获取菜单分页列表(树结构)
	@Permissions(verifyLogin = true, value = "system.menu.list")
	@GetMapping("/menu/list")
	public PageResult<MenuVo> getMenuList(@Valid MenuViewReq menuViewReq) {
		return this.systemViewService.findMenu(menuViewReq);
	}

	// 查询菜单信息
	@Permissions(verifyLogin = true, value = "system.menu.view")
	@GetMapping("/menu/view/{menuId}")
	public PlainResult<MenuVo> getMenu(@PathVariable("menuId") Long menuId) {
		return this.systemViewService.findMenuById(menuId);
	}

	// 添加菜单
	@Permissions(verifyLogin = true, value = "system.menu.add")
	@PostMapping("/menu/add")
	public BaseResult addMenu(@RequestBody @Valid MenuCreateReq menuCreateReq) {
		return this.systemService.createMenu(menuCreateReq);
	}

	// 编辑菜单
	@Permissions(verifyLogin = true, value = "system.menu.edit")
	@PostMapping("/menu/edit")
	public BaseResult editMenu(@Valid MenuEditReq menuEditReq) {
		return this.systemService.editMenu(menuEditReq);
	}

	// 删除菜单
	@Permissions(verifyLogin = true, value = "system.menu.del")
	@PostMapping("/menu/del")
	public BaseResult delMenu(@RequestBody Long[] menuIds) {
		return systemService.deleteMenu(menuIds);
	}

}
