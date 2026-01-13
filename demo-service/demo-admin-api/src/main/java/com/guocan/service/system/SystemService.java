package com.guocan.service.system;

import com.guocan.service.model.req.MenuCreateReq;
import com.guocan.service.model.req.MenuEditReq;
import com.guocan.service.model.req.RoleCreateReq;
import com.guocan.service.model.req.RoleEditReq;
import com.guocan.service.model.req.UserCreateReq;
import com.guocan.service.model.req.UserEditReq;
import com.guocan.service.result.BaseResult;

public interface SystemService {

	BaseResult createUser(UserCreateReq userCreateReq);

	BaseResult editUser(UserEditReq userEditReq);

	BaseResult deleteUser(Long[] userIds);

	BaseResult createRole(RoleCreateReq createReq);

	BaseResult editRole(RoleEditReq roleEditReq);

	BaseResult createMenu(MenuCreateReq menuCreateReq);

	BaseResult editMenu(MenuEditReq menuEditReq);

	BaseResult deleteMenu(Long[] array);

	BaseResult deleteRole(Long[] roleIds);

}