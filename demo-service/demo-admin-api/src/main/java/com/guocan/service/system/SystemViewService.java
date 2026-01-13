package com.guocan.service.system;



import com.guocan.dao.entity.admin.AdminUser;
import com.guocan.service.model.req.LoginReq;
import com.guocan.service.model.req.MenuViewReq;
import com.guocan.service.model.req.RoleViewReq;
import com.guocan.service.model.req.UserViewReq;
import com.guocan.service.model.vo.MenuVo;
import com.guocan.service.model.vo.RoleVo;
import com.guocan.service.model.vo.UserVo;
import com.guocan.service.result.PageResult;
import com.guocan.service.result.PlainResult;

public interface SystemViewService {

	PageResult<UserVo> findUser(UserViewReq userViewReq);

	PlainResult<UserVo> findUserById(Long userId);

	PageResult<RoleVo> findRole(RoleViewReq roleViewReq);

	PlainResult<RoleVo> findRoleById(Long roleId);

	PageResult<MenuVo> findMenu(MenuViewReq menuViewReq);

	PlainResult<MenuVo> findMenuById(Long menuId);

	AdminUser findOne(LoginReq loginReq);

}