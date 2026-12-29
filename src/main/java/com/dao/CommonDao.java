
package com.dao;

import java.util.List;
import java.util.Map;

/**
 * 通用接口
 */
public interface CommonDao{
	//根据传入的参数 params 查询并返回一个字符串列表/键值对映射
	List<String> getOption(Map<String, Object> params);
	
	Map<String, Object> getFollowByOption(Map<String, Object> params);
	
	List<String> getFollowByOption2(Map<String, Object> params);
	//根据传入的参数 params 执行操作，更新、删除等操作
	void sh(Map<String, Object> params);
	//返回提醒的数量
	int remindCount(Map<String, Object> params);
	//计算相关的查询
	Map<String, Object> selectCal(Map<String, Object> params);
	//多个键值对映射的列表,用于分组查询
	List<Map<String, Object>> selectGroup(Map<String, Object> params);
	//查询特定的值
	List<Map<String, Object>> selectValue(Map<String, Object> params);
    //时间统计相关的查询
	List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params);
}
