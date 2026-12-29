package com.controller;

import java.util.*;
import java.lang.*;
import javax.servlet.http.HttpServletRequest;

import com.utils.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.annotation.IgnoreAuth;

import com.entity.TaocanleixingEntity;
import com.entity.view.TaocanleixingView;

import com.service.TaocanleixingService;
import com.utils.Result;

/**
 * 套餐类型
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-16 22:06:09
 */
@RestController
@RequestMapping("/taocanleixing")
public class TaocanleixingController {
    @Autowired
    private TaocanleixingService taocanleixingService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public Result page(@RequestParam Map<String, Object> params, TaocanleixingEntity taocanleixing,
                       HttpServletRequest request){
        //设置查询条件
        EntityWrapper<TaocanleixingEntity> ew = new EntityWrapper<TaocanleixingEntity>();


        //查询结果
		PageUtils page = taocanleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, taocanleixing), params), params));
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
    public Result list(@RequestParam Map<String, Object> params, TaocanleixingEntity taocanleixing,
                       HttpServletRequest request){
        //设置查询条件
        EntityWrapper<TaocanleixingEntity> ew = new EntityWrapper<TaocanleixingEntity>();

        //查询结果
		PageUtils page = taocanleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, taocanleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return Result.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public Result list(TaocanleixingEntity taocanleixing){
       	EntityWrapper<TaocanleixingEntity> ew = new EntityWrapper<TaocanleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( taocanleixing, "taocanleixing")); 
        return Result.ok().put("data", taocanleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public Result query(TaocanleixingEntity taocanleixing){
        EntityWrapper< TaocanleixingEntity> ew = new EntityWrapper< TaocanleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( taocanleixing, "taocanleixing")); 
		TaocanleixingView taocanleixingView =  taocanleixingService.selectView(ew);
		return Result.ok("查询套餐类型成功").put("data", taocanleixingView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public Result info(@PathVariable("id") Long id){
        TaocanleixingEntity taocanleixing = taocanleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(taocanleixing,deSens);
        return Result.ok().put("data", taocanleixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public Result detail(@PathVariable("id") Long id){
        TaocanleixingEntity taocanleixing = taocanleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(taocanleixing,deSens);
        return Result.ok().put("data", taocanleixing);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public Result save(@RequestBody TaocanleixingEntity taocanleixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(taocanleixingService.selectCount(new EntityWrapper<TaocanleixingEntity>().eq("taocanleixing", taocanleixing.getTaocanleixing()))>0) {
            return Result.error("套餐类型已存在");
        }
        //ValidatorUtils.validateEntity(taocanleixing);
        taocanleixingService.insert(taocanleixing);
        return Result.ok().put("data",taocanleixing.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public Result add(@RequestBody TaocanleixingEntity taocanleixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(taocanleixingService.selectCount(new EntityWrapper<TaocanleixingEntity>().eq("taocanleixing", taocanleixing.getTaocanleixing()))>0) {
            return Result.error("套餐类型已存在");
        }
        //ValidatorUtils.validateEntity(taocanleixing);
        taocanleixingService.insert(taocanleixing);
        return Result.ok().put("data",taocanleixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public Result update(@RequestBody TaocanleixingEntity taocanleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(taocanleixing);
        //验证字段唯一性，否则返回错误信息
        if(taocanleixingService.selectCount(new EntityWrapper<TaocanleixingEntity>().ne("id", taocanleixing.getId()).eq("taocanleixing", taocanleixing.getTaocanleixing()))>0) {
            return Result.error("套餐类型已存在");
        }
        //全部更新
        taocanleixingService.updateById(taocanleixing);
        return Result.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public Result delete(@RequestBody Long[] ids){
        taocanleixingService.deleteBatchIds(Arrays.asList(ids));
        return Result.ok();
    }
    








}
