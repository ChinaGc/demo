package com.guocan.admin.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Documented
@Inherited
public @interface Permissions {

    /**
     * 是否验证登陆 true=验证 ,false = 不验证
     * 
     * @return
     */
    public boolean verifyLogin() default false;

    /**
     * 验证数据访问权限
     * 
     * @return
     */
    public String value() default "";
}
