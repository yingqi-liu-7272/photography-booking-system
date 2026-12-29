package com.utils;

import java.util.HashMap;
import java.util.Map;

/**
 * 返回数据
 * 返回的结果类
 * Result类具备HashMap的特性，可存储键值对，且键为String类型，值为Object类型。
 */
public class Result extends HashMap<String, Object> {
	private static final long serialVersionUID = 1L;
	//一个序列化版本号，用于确保在对象序列化和反序列化时，类的版本一致
	public Result() {
		put("code", 0);
	}
	//Result类的无参构造方法。在创建Result对象时，会自动调用该方法
	public static Result error() {
		return error(500, "未知异常，请联系管理员");
	}
	//静态方法，返回一个表示错误的Result对象,默认状态码为500，表示服务器内部错误，错误消息为 “未知异常，请联系管理员”。
	public static Result error(String msg) {
		return error(500, msg);
	}
	//重载的静态方法，接受一个错误消息作为参数，返回一个表示错误的Result对象，默认状态码为500。
	public static Result error(int code, String msg) {
		Result result = new Result();
		result.put("code", code);
		result.put("msg", msg);
		return result;
	}
	//一个重载的静态方法，接受状态码和错误消息作为参数，创建一个Result对象，并将状态码和错误消息添加到该对象中，最后返回该对象。
	public static Result ok(String msg) {
		Result result = new Result();
		result.put("msg", msg);
		return result;
	}
	//静态方法，返回一个表示操作成功的Result对象，并将传入的消息添加到该对象中。
	public static Result ok(Map<String, Object> map) {
		Result result = new Result();
		result.putAll(map);
		return result;
	}
	//重载的静态方法，接受一个Map<String, Object>对象作为参数，创建一个Result对象，并将传入的Map中的所有键值对添加到该对象中，最后返回该对象。
	public static Result ok() {
		return new Result();
	}
    //静态方法，返回一个表示操作成功的Result对象，使用默认的状态码0
	public Result put(String key, Object value) {
		super.put(key, value);
		return this;
	}
	//重写了HashMap的put方法，将键值对添加到Result对象中，并返回当前的Result对象。
	//这样可以实现链式调用
}
