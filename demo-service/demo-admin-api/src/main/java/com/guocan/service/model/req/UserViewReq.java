package com.guocan.service.model.req;



import com.guocan.service.model.PageReq;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @ClassName: UserReq
 * @Description: 请求参数
 * @author guocan
 * @date 2020年4月1日 下午5:05:03
 *
 */
@Getter
@Setter
public class UserViewReq extends PageReq{

    private String loginName;

    private String phoneNum;

    private String realName;
}
