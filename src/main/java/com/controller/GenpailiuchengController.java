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

import com.entity.GenpailiuchengEntity;
import com.entity.view.GenpailiuchengView;

import com.service.GenpailiuchengService;
import com.utils.Result;

/**
 * 跟拍流程
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-01 22:06:10
 */
@RestController
@RequestMapping("/genpailiucheng")
public class GenpailiuchengController {
    @Autowired
    private GenpailiuchengService genpailiuchengService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public Result page(@RequestParam Map<String, Object> params, GenpailiuchengEntity genpailiucheng,
                       HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			genpailiucheng.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("sheyingshi")) {
			genpailiucheng.setSheyingshizhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<GenpailiuchengEntity> ew = new EntityWrapper<GenpailiuchengEntity>();


        //查询结果
		PageUtils page = genpailiuchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, genpailiucheng), params), params));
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
    public Result list(@RequestParam Map<String, Object> params, GenpailiuchengEntity genpailiucheng,
                       HttpServletRequest request){
        //设置查询条件
        EntityWrapper<GenpailiuchengEntity> ew = new EntityWrapper<GenpailiuchengEntity>();

        //查询结果
		PageUtils page = genpailiuchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, genpailiucheng), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return Result.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public Result list(GenpailiuchengEntity genpailiucheng){
       	EntityWrapper<GenpailiuchengEntity> ew = new EntityWrapper<GenpailiuchengEntity>();
      	ew.allEq(MPUtil.allEQMapPre( genpailiucheng, "genpailiucheng")); 
        return Result.ok().put("data", genpailiuchengService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public Result query(GenpailiuchengEntity genpailiucheng){
        EntityWrapper< GenpailiuchengEntity> ew = new EntityWrapper< GenpailiuchengEntity>();
 		ew.allEq(MPUtil.allEQMapPre( genpailiucheng, "genpailiucheng")); 
		GenpailiuchengView genpailiuchengView =  genpailiuchengService.selectView(ew);
		return Result.ok("查询跟拍流程成功").put("data", genpailiuchengView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public Result info(@PathVariable("id") Long id){
        GenpailiuchengEntity genpailiucheng = genpailiuchengService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(genpailiucheng,deSens);
        return Result.ok().put("data", genpailiucheng);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public Result detail(@PathVariable("id") Long id){
        GenpailiuchengEntity genpailiucheng = genpailiuchengService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(genpailiucheng,deSens);
        return Result.ok().put("data", genpailiucheng);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public Result save(@RequestBody GenpailiuchengEntity genpailiucheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(genpailiucheng);
        genpailiuchengService.insert(genpailiucheng);
        return Result.ok().put("data",genpailiucheng.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public Result add(@RequestBody GenpailiuchengEntity genpailiucheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(genpailiucheng);
        genpailiuchengService.insert(genpailiucheng);
        return Result.ok().put("data",genpailiucheng.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public Result update(@RequestBody GenpailiuchengEntity genpailiucheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(genpailiucheng);
        //全部更新
        genpailiuchengService.updateById(genpailiucheng);
        return Result.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public Result update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<GenpailiuchengEntity> list = new ArrayList<GenpailiuchengEntity>();
        for(Long id : ids) {
            GenpailiuchengEntity genpailiucheng = genpailiuchengService.selectById(id);
            genpailiucheng.setSfsh(sfsh);
            genpailiucheng.setShhf(shhf);
            list.add(genpailiucheng);
        }
        genpailiuchengService.updateBatchById(list);
        return Result.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public Result delete(@RequestBody Long[] ids){
        genpailiuchengService.deleteBatchIds(Arrays.asList(ids));
        return Result.ok();
    }
    








}
