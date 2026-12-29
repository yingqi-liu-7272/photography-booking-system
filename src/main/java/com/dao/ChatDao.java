package com.dao;

import com.entity.ChatEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChatVO;
import com.entity.view.ChatView;


/**
 * 智能AI
 * 属于数据访问对象（DAO）层，主要用于与数据库中 ChatEntity 相关的数据进行交互
 * @author 
 * @email 
 * @date 2025-04-01 22:06:10
 */
public interface ChatDao extends BaseMapper<ChatEntity> {
	//传入的查询条件 wrapper，查询并返回符合条件的ChatVO，ChatView列表
	List<ChatVO> selectListVO(@Param("ew") Wrapper<ChatEntity> wrapper);
	
	ChatVO selectVO(@Param("ew") Wrapper<ChatEntity> wrapper);
	//selectListView:第一个重载方法：根据查询条件 wrapper，查询并返回符合条件的 ChatView 列表。
	//第二个重载方法：除了查询条件 wrapper，还接收 Pagination对象page，用于实现分页查询，返回分页后的 ChatView 列表。
	List<ChatView> selectListView(@Param("ew") Wrapper<ChatEntity> wrapper);

	List<ChatView> selectListView(Pagination page,@Param("ew") Wrapper<ChatEntity> wrapper);

	
	ChatView selectView(@Param("ew") Wrapper<ChatEntity> wrapper);
	

}
