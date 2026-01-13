package com.guocan.service.model;

import java.util.List;

import com.guocan.dao.entity.admin.AdminUser;
import com.guocan.service.model.vo.MenuVo;
import com.guocan.service.model.vo.RoleVo;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @ClassName: Operator
 * @Description: 操作人
 * @author guocan
 * @date 2020年3月23日 下午10:32:21
 *
 */
@Getter
@Setter
public class Operator {
	
	public Operator() {
        super();
    }

    public Operator(AdminUser user) {
        super();
        this.id = user.getId();
        this.loginName = user.getLoginName();
        if(user.getRole()!=null) {
        	this.roleName = user.getRole().getName();
        	this.ownerMenus = MenuVo.toVo(user.getRole().getMenus());
        	this.ownerTreeMenus = RoleVo.buildTree(user.getRole().getMenus());
        }
    }

	private Long id;
	
	private String loginName;

	private String roleName;
	
    private List<MenuVo> ownerTreeMenus; //拥有菜单权限 树状结构
    
    private List<MenuVo> ownerMenus; //拥有菜单权限 非树状结构
}
