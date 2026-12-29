package com.controller;

import java.util.*;
import java.lang.*;
import javax.servlet.http.HttpServletRequest;

import com.utils.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.annotation.IgnoreAuth;

import com.entity.DiscusssheyingtaocanEntity;
import com.entity.view.DiscusssheyingtaocanView;

import com.service.DiscusssheyingtaocanService;
import com.utils.Result;

/**
 * 摄影套餐评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-16 22:06:11
 */
@RestController
@RequestMapping("/discusssheyingtaocan")
public class DiscusssheyingtaocanController {
    @Autowired
    private DiscusssheyingtaocanService discusssheyingtaocanService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public Result page(@RequestParam Map<String, Object> params, DiscusssheyingtaocanEntity discusssheyingtaocan,
                       HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DiscusssheyingtaocanEntity> ew = new EntityWrapper<DiscusssheyingtaocanEntity>();


        //查询结果
		PageUtils page = discusssheyingtaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusssheyingtaocan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return Result.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public Result list(@RequestParam Map<String, Object> params, DiscusssheyingtaocanEntity discusssheyingtaocan,
                       HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DiscusssheyingtaocanEntity> ew = new EntityWrapper<DiscusssheyingtaocanEntity>();

        //查询结果
		PageUtils page = discusssheyingtaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusssheyingtaocan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return Result.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public Result list(DiscusssheyingtaocanEntity discusssheyingtaocan){
       	EntityWrapper<DiscusssheyingtaocanEntity> ew = new EntityWrapper<DiscusssheyingtaocanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discusssheyingtaocan, "discusssheyingtaocan")); 
        return Result.ok().put("data", discusssheyingtaocanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public Result query(DiscusssheyingtaocanEntity discusssheyingtaocan){
        EntityWrapper< DiscusssheyingtaocanEntity> ew = new EntityWrapper< DiscusssheyingtaocanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discusssheyingtaocan, "discusssheyingtaocan")); 
		DiscusssheyingtaocanView discusssheyingtaocanView =  discusssheyingtaocanService.selectView(ew);
		return Result.ok("查询摄影套餐评论表成功").put("data", discusssheyingtaocanView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public Result info(@PathVariable("id") Long id){
        DiscusssheyingtaocanEntity discusssheyingtaocan = discusssheyingtaocanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discusssheyingtaocan,deSens);
        return Result.ok().put("data", discusssheyingtaocan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public Result detail(@PathVariable("id") Long id){
        DiscusssheyingtaocanEntity discusssheyingtaocan = discusssheyingtaocanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discusssheyingtaocan,deSens);
        return Result.ok().put("data", discusssheyingtaocan);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public Result save(@RequestBody DiscusssheyingtaocanEntity discusssheyingtaocan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusssheyingtaocan);
        discusssheyingtaocanService.insert(discusssheyingtaocan);
        return Result.ok().put("data",discusssheyingtaocan.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public Result add(@RequestBody DiscusssheyingtaocanEntity discusssheyingtaocan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusssheyingtaocan);
        discusssheyingtaocanService.insert(discusssheyingtaocan);
        return Result.ok().put("data",discusssheyingtaocan.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public Result security(@RequestParam String username){
        DiscusssheyingtaocanEntity discusssheyingtaocan = discusssheyingtaocanService.selectOne(new EntityWrapper<DiscusssheyingtaocanEntity>().eq("", username));
        return Result.ok().put("data", discusssheyingtaocan);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public Result update(@RequestBody DiscusssheyingtaocanEntity discusssheyingtaocan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusssheyingtaocan);
        //全部更新
        discusssheyingtaocanService.updateById(discusssheyingtaocan);
        return Result.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public Result delete(@RequestBody Long[] ids){
        discusssheyingtaocanService.deleteBatchIds(Arrays.asList(ids));
        return Result.ok();
    }
    
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public Result autoSort(@RequestParam Map<String, Object> params, DiscusssheyingtaocanEntity discusssheyingtaocan, HttpServletRequest request, String pre){
        EntityWrapper<DiscusssheyingtaocanEntity> ew = new EntityWrapper<DiscusssheyingtaocanEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = discusssheyingtaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusssheyingtaocan), params), params));
        return Result.ok().put("data", page);
    }








}
