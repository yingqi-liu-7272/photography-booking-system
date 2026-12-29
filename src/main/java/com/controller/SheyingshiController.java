package com.controller;

import java.util.*;
import java.lang.*;
import javax.servlet.http.HttpServletRequest;
import com.entity.TokenEntity;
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

import com.entity.SheyingshiEntity;
import com.entity.view.SheyingshiView;

import com.service.SheyingshiService;
import com.service.TokenService;
import com.utils.Result;

/**
 * 摄影师
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-16 22:06:09
 */
@RestController
@RequestMapping("/sheyingshi")
public class SheyingshiController {
    @Autowired
    private SheyingshiService sheyingshiService;
    @Autowired
    private RedisUtils redisUtils;






    
	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public Result login(String username, String password, String captcha, HttpServletRequest request) {
		// 根据登录查询用户信息
        SheyingshiEntity u = sheyingshiService.selectOne(new EntityWrapper<SheyingshiEntity>().eq("sheyingshizhanghao", username));
        // 当用户不存在或验证密码不通过时
		if(u==null || !u.getMima().equals(password)) {
            //账号或密码不正确提示
			return Result.error("账号或密码不正确");
		}
		
        // 获取登录token
		String token = tokenService.generateToken(u.getId(), username,"sheyingshi",  "摄影师" );
        // 将token缓存到redis
        redisUtils.set("sheyingshi"+username, token, 3600);
        //返回token
		return Result.ok().put("token", token);
	}


	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public Result register(@RequestBody SheyingshiEntity sheyingshi){
    	//ValidatorUtils.validateEntity(sheyingshi);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	SheyingshiEntity u = sheyingshiService.selectOne(new EntityWrapper<SheyingshiEntity>().eq("sheyingshizhanghao", sheyingshi.getSheyingshizhanghao()));
		if(u!=null) {
			return Result.error("注册用户已存在");
		}
        //判断是否存在相同摄影师账号，否则返回错误信息
        if(sheyingshiService.selectCount(new EntityWrapper<SheyingshiEntity>().eq("sheyingshizhanghao", sheyingshi.getSheyingshizhanghao()))>0) {
            return Result.error("摄影师账号已存在");
        }
		Long uId = new Date().getTime();
		sheyingshi.setId(uId);
        //保存用户
        sheyingshiService.insert(sheyingshi);
        return Result.ok();
    }

	
	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public Result logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return Result.ok("退出成功");
	}
	
	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public Result getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        SheyingshiEntity u = sheyingshiService.selectById(id);
        return Result.ok().put("data", u);
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public Result resetPass(String username, HttpServletRequest request){
    	//根据登录账号判断是否存在用户信息，否则返回错误信息
        SheyingshiEntity u = sheyingshiService.selectOne(new EntityWrapper<SheyingshiEntity>().eq("sheyingshizhanghao", username));
    	if(u==null) {
    		return Result.error("账号不存在");
    	}
        //重置密码为123456
        u.setMima("123456");
        sheyingshiService.updateById(u);
        return Result.ok("密码已重置为：123456");
    }



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public Result page(@RequestParam Map<String, Object> params, SheyingshiEntity sheyingshi,
                       HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("sheyingshi")) {
			sheyingshi.setSheyingshizhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<SheyingshiEntity> ew = new EntityWrapper<SheyingshiEntity>();


        //查询结果
		PageUtils page = sheyingshiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingshi), params), params));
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
    public Result list(@RequestParam Map<String, Object> params, SheyingshiEntity sheyingshi,
                       HttpServletRequest request){
        //设置查询条件
        EntityWrapper<SheyingshiEntity> ew = new EntityWrapper<SheyingshiEntity>();

        //查询结果
		PageUtils page = sheyingshiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingshi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return Result.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public Result list(SheyingshiEntity sheyingshi){
       	EntityWrapper<SheyingshiEntity> ew = new EntityWrapper<SheyingshiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( sheyingshi, "sheyingshi")); 
        return Result.ok().put("data", sheyingshiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public Result query(SheyingshiEntity sheyingshi){
        EntityWrapper< SheyingshiEntity> ew = new EntityWrapper< SheyingshiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( sheyingshi, "sheyingshi")); 
		SheyingshiView sheyingshiView =  sheyingshiService.selectView(ew);
		return Result.ok("查询摄影师成功").put("data", sheyingshiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public Result info(@PathVariable("id") Long id){
        SheyingshiEntity sheyingshi = sheyingshiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(sheyingshi,deSens);
        return Result.ok().put("data", sheyingshi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public Result detail(@PathVariable("id") Long id){
        SheyingshiEntity sheyingshi = sheyingshiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(sheyingshi,deSens);
        return Result.ok().put("data", sheyingshi);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public Result save(@RequestBody SheyingshiEntity sheyingshi, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(sheyingshiService.selectCount(new EntityWrapper<SheyingshiEntity>().eq("sheyingshizhanghao", sheyingshi.getSheyingshizhanghao()))>0) {
            return Result.error("摄影师账号已存在");
        }
        //ValidatorUtils.validateEntity(sheyingshi);
        //验证账号唯一性，否则返回错误信息
        SheyingshiEntity u = sheyingshiService.selectOne(new EntityWrapper<SheyingshiEntity>().eq("sheyingshizhanghao", sheyingshi.getSheyingshizhanghao()));
        if(u!=null) {
            return Result.error("用户已存在");
        }
    	sheyingshi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		sheyingshi.setId(new Date().getTime());
        sheyingshiService.insert(sheyingshi);
        return Result.ok().put("data",sheyingshi.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public Result add(@RequestBody SheyingshiEntity sheyingshi, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(sheyingshiService.selectCount(new EntityWrapper<SheyingshiEntity>().eq("sheyingshizhanghao", sheyingshi.getSheyingshizhanghao()))>0) {
            return Result.error("摄影师账号已存在");
        }
        //ValidatorUtils.validateEntity(sheyingshi);
        //验证账号唯一性，否则返回错误信息
        SheyingshiEntity u = sheyingshiService.selectOne(new EntityWrapper<SheyingshiEntity>().eq("sheyingshizhanghao", sheyingshi.getSheyingshizhanghao()));
        if(u!=null) {
            return Result.error("用户已存在");
        }
    	sheyingshi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		sheyingshi.setId(new Date().getTime());
        sheyingshiService.insert(sheyingshi);
        return Result.ok().put("data",sheyingshi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public Result update(@RequestBody SheyingshiEntity sheyingshi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(sheyingshi);
        //验证字段唯一性，否则返回错误信息
        if(sheyingshiService.selectCount(new EntityWrapper<SheyingshiEntity>().ne("id", sheyingshi.getId()).eq("sheyingshizhanghao", sheyingshi.getSheyingshizhanghao()))>0) {
            return Result.error("摄影师账号已存在");
        }
        //全部更新
        sheyingshiService.updateById(sheyingshi);
        if(null!=sheyingshi.getSheyingshizhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(sheyingshi.getSheyingshizhanghao());
            tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", sheyingshi.getId()));
        }
        return Result.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public Result delete(@RequestBody Long[] ids){
        sheyingshiService.deleteBatchIds(Arrays.asList(ids));
        return Result.ok();
    }
    








}
