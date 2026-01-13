package com.guocan.service.model;

/**
 * 
 * @ClassName: UserHolder
 * @Description: 当前线程用户持有者
 * @author guocan
 * @date 2020年3月23日 下午10:53:17
 *
 */
public class UserHolder {

	private static ThreadLocal<Operator> threadLocal = new ThreadLocal<>();

	public static Operator getCurrentOperator() {
		return threadLocal.get();
	}

	public static void setOperator(Operator operator) {
		threadLocal.set(operator);
	}
}
