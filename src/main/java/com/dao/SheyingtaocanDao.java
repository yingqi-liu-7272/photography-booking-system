package com.dao;

import com.entity.SheyingtaocanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.SheyingtaocanVO;
import com.entity.view.SheyingtaocanView;


/**
 * 摄影套餐
 * 
 * @author 
 * @email 
 * @date 2025-04-01 22:06:10
 */
public interface SheyingtaocanDao extends BaseMapper<SheyingtaocanEntity> {
	
	List<SheyingtaocanVO> selectListVO(@Param("ew") Wrapper<SheyingtaocanEntity> wrapper);
	
	SheyingtaocanVO selectVO(@Param("ew") Wrapper<SheyingtaocanEntity> wrapper);
	
	List<SheyingtaocanView> selectListView(@Param("ew") Wrapper<SheyingtaocanEntity> wrapper);

	List<SheyingtaocanView> selectListView(Pagination page,@Param("ew") Wrapper<SheyingtaocanEntity> wrapper);

	
	SheyingtaocanView selectView(@Param("ew") Wrapper<SheyingtaocanEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<SheyingtaocanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<SheyingtaocanEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<SheyingtaocanEntity> wrapper);



}
