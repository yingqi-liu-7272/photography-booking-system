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

import com.entity.ZuopinjiEntity;
import com.entity.view.ZuopinjiView;

import com.service.ZuopinjiService;
import com.utils.Result;

/**
 * 作品集
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-01 22:06:10
 */
@RestController
@RequestMapping("/zuopinji")
public class ZuopinjiController {
    @Autowired
    private ZuopinjiService zuopinjiService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public Result page(@RequestParam Map<String, Object> params, ZuopinjiEntity zuopinji,
                       HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("sheyingshi")) {
			zuopinji.setSheyingshizhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			zuopinji.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ZuopinjiEntity> ew = new EntityWrapper<ZuopinjiEntity>();


        //查询结果
		PageUtils page = zuopinjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuopinji), params), params));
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
    public Result list(@RequestParam Map<String, Object> params, ZuopinjiEntity zuopinji,
                       HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZuopinjiEntity> ew = new EntityWrapper<ZuopinjiEntity>();

        //查询结果
		PageUtils page = zuopinjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuopinji), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return Result.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public Result list(ZuopinjiEntity zuopinji){
       	EntityWrapper<ZuopinjiEntity> ew = new EntityWrapper<ZuopinjiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zuopinji, "zuopinji")); 
        return Result.ok().put("data", zuopinjiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public Result query(ZuopinjiEntity zuopinji){
        EntityWrapper< ZuopinjiEntity> ew = new EntityWrapper< ZuopinjiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zuopinji, "zuopinji")); 
		ZuopinjiView zuopinjiView =  zuopinjiService.selectView(ew);
		return Result.ok("查询作品集成功").put("data", zuopinjiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public Result info(@PathVariable("id") Long id){
        ZuopinjiEntity zuopinji = zuopinjiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zuopinji,deSens);
        return Result.ok().put("data", zuopinji);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public Result detail(@PathVariable("id") Long id){
        ZuopinjiEntity zuopinji = zuopinjiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zuopinji,deSens);
        return Result.ok().put("data", zuopinji);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public Result save(@RequestBody ZuopinjiEntity zuopinji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zuopinji);
        zuopinjiService.insert(zuopinji);
        return Result.ok().put("data",zuopinji.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public Result add(@RequestBody ZuopinjiEntity zuopinji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zuopinji);
        zuopinjiService.insert(zuopinji);
        return Result.ok().put("data",zuopinji.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public Result update(@RequestBody ZuopinjiEntity zuopinji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zuopinji);
        //全部更新
        zuopinjiService.updateById(zuopinji);
        return Result.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public Result delete(@RequestBody Long[] ids){
        zuopinjiService.deleteBatchIds(Arrays.asList(ids));
        return Result.ok();
    }
    








}
