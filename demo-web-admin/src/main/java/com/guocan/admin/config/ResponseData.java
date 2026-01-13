package com.guocan.admin.config;

import java.io.PrintWriter;

import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;

import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 
 * @ClassName: ResponeJson
 * @Description: response返回json
 * @author guocan
 * @date 2017年12月26日 上午11:30:45
 *
 */
@Slf4j
@Component
public class ResponseData {

	public void returnJson(HttpServletResponse response, Object model) {
		try {
			response.setHeader("Content-type", "application/json;charset=UTF-8");
			response.setCharacterEncoding("UTF-8");
			PrintWriter out = response.getWriter();
			String json = JSONUtil.toJsonStr(model);
			out.print(json);
			out.flush();
			out.close();
		} catch (Exception e) {
			log.error("ResponeJson 异常{}", e);
		}
	}

	public void returnJson(HttpServletResponse response, String json) {
		try {
			response.setHeader("Content-type", "application/json;charset=UTF-8");
			response.setCharacterEncoding("UTF-8");
			PrintWriter out = response.getWriter();
			out.print(json);
			out.flush();
			out.close();
		} catch (Exception e) {
			log.error("ResponeJson 异常{}", e);
		}
	}

	public void returnHtml(HttpServletResponse response, String html) {
		try {
			response.setHeader("Content-type", "text/html;charset=UTF-8");
			response.setCharacterEncoding("UTF-8");
			PrintWriter out = response.getWriter();
			out.print(html);
			out.flush();
			out.close();
		} catch (Exception e) {
			log.error("returnHtml 异常{}", e);
		}
	}
}
