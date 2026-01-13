package com.guocan.service.model.req;

import javax.validation.constraints.NotBlank;

import com.guocan.dao.entity.admin.Menu;

import lombok.Data;

@Data
public class MenuCreateReq {

    @NotBlank
    private String name;

    private String url;

    private String icon;

    private Long[] parentIds = new Long [0];

    private String permissionCode;

    public Menu toMenu() {
        Menu menu = new Menu();
        menu.setBtn(parentIds.length == 2);
        menu.setIcon(icon);
        menu.setName(name);
        menu.setPermissionCode(permissionCode);
        menu.setRoot(parentIds.length == 0);
        menu.setUrl(url);
        return menu;
    }
    
    
}
