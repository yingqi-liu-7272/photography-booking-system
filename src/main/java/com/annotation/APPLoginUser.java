package com.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 登录用户信息
 */
@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
public @interface APPLoginUser {

}
//@Target明确该注解能够在哪些 Java 元素上使用,只能应用于方法的参数上。
//@Retention定义注解在不同阶段的存活时间,注解在运行时是可见的