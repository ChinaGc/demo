package com.guocan.admin.interceptor;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import com.guocan.admin.annotation.Permissions;
import com.guocan.admin.config.ResponseData;
import com.guocan.service.model.Operator;
import com.guocan.service.model.UserHolder;
import com.guocan.service.model.vo.MenuVo;
import com.guocan.service.result.BaseResult;
import com.guocan.service.result.CommonResultCode;


/**
 * 
 * @ClassName: PermissionInterceptor
 * @Description: 全局拦截器
 * @author guocan
 * @date 2018年10月25日 下午7:20:16
 *
 */

public class PermissionInterceptor implements HandlerInterceptor {

	private ResponseData responseData;

	public PermissionInterceptor(ResponseData responseData) {
		this.responseData = responseData;
	}

	public static final String SESSION_USER = "session_user";

	// 线程安全，记录正在请求的用户
	// private List<Long> doUserIds = new ArrayList<>();

	// 拦截
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		// 仅拦截对方法的访问，对于其他静态资源不进行拦截
		if (handler instanceof HandlerMethod) {
			HandlerMethod handlerMethod = (HandlerMethod) handler;
			Permissions permissions = handlerMethod.getMethod().getAnnotation(Permissions.class);
			// 如果访问方法需要登录，则进行拦截
			if (permissions != null && permissions.verifyLogin()) {
				HttpSession session = request.getSession();
				Operator operator = (Operator) session.getAttribute(SESSION_USER);
				if (operator == null) {
					// 未登录
					responseData.returnJson(response, BaseResult.error(CommonResultCode.ILLEGAL_AUTH_NOLOGIN, ""));
					return false;
				}
				// 为当前线程绑定登录用户
				UserHolder.setOperator(operator);
				
				String permissionsCode = permissions.value();
				return checkPermssions(permissionsCode, operator, response);// &&
																			// checkReSubmit(request,response,operator);
			}
		}
		return true;
	}

	// 防重复提交校验
//    private boolean checkReSubmit(HttpServletRequest request, HttpServletResponse response, Operator user) {
//        if (request.getMethod().equals("POST")) {
//            Long userId = user.getId();
//            synchronized (user) {
//                if (this.doUserIds.contains(userId)) {
//                    responseData.returnJson(response, BaseResult.error(CommonResultCode.ILLEGAL_REQUEST_RESUBMIT.message));
//                    return false;
//                }
//                this.doUserIds.add(userId);
//            }
//        }
//        //为当前线程绑定登录用户
//        UserHolder.setOperator(user);
//        return true;
//    }

	private boolean checkPermssions(String permssion, Operator operator, HttpServletResponse response) {
		if (StringUtils.isEmpty(permssion)) {
			return true;
		}
		List<MenuVo> menus = operator.getOwnerMenus();
		for (MenuVo menu : menus) {
			if (permssion.equals(menu.getPermissionCode())) {
				return true;
			}
		}
		// 没有权限
		responseData.returnJson(response, BaseResult.error(CommonResultCode.ILLEGAL_AUTH_STATUS,
				" current user does not have permissions " + permssion));
		return false;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception {
		// do nothing
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
			throws Exception {
		//ex.printStackTrace();
	}

}
