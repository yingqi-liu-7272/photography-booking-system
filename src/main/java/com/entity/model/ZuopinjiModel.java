package com.entity.model;

import com.entity.ZuopinjiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 作品集
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-04-01 22:06:10
 */
public class ZuopinjiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 作品封面
	 */
	
	private String zuopinfengmian;
		
	/**
	 * 作品介绍
	 */
	
	private String zuopinjieshao;
		
	/**
	 * 照片相册
	 */
	
	private String zhaopianxiangce;
		
	/**
	 * 制作情况
	 */
	
	private String zhizuoqingkuang;
		
	/**
	 * 发布时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date fabushijian;
		
	/**
	 * 摄影师账号
	 */
	
	private String sheyingshizhanghao;
		
	/**
	 * 摄影师姓名
	 */
	
	private String sheyingshixingming;
		
	/**
	 * 摄影师级别
	 */
	
	private String sheyingshijibie;
		
	/**
	 * 用户账号
	 */
	
	private String yonghuzhanghao;
		
	/**
	 * 用户姓名
	 */
	
	private String yonghuxingming;
		
	/**
	 * 用户电话
	 */
	
	private String yonghudianhua;
				
	
	/**
	 * 设置：作品封面
	 */
	 
	public void setZuopinfengmian(String zuopinfengmian) {
		this.zuopinfengmian = zuopinfengmian;
	}
	
	/**
	 * 获取：作品封面
	 */
	public String getZuopinfengmian() {
		return zuopinfengmian;
	}
				
	
	/**
	 * 设置：作品介绍
	 */
	 
	public void setZuopinjieshao(String zuopinjieshao) {
		this.zuopinjieshao = zuopinjieshao;
	}
	
	/**
	 * 获取：作品介绍
	 */
	public String getZuopinjieshao() {
		return zuopinjieshao;
	}
				
	
	/**
	 * 设置：照片相册
	 */
	 
	public void setZhaopianxiangce(String zhaopianxiangce) {
		this.zhaopianxiangce = zhaopianxiangce;
	}
	
	/**
	 * 获取：照片相册
	 */
	public String getZhaopianxiangce() {
		return zhaopianxiangce;
	}
				
	
	/**
	 * 设置：制作情况
	 */
	 
	public void setZhizuoqingkuang(String zhizuoqingkuang) {
		this.zhizuoqingkuang = zhizuoqingkuang;
	}
	
	/**
	 * 获取：制作情况
	 */
	public String getZhizuoqingkuang() {
		return zhizuoqingkuang;
	}
				
	
	/**
	 * 设置：发布时间
	 */
	 
	public void setFabushijian(Date fabushijian) {
		this.fabushijian = fabushijian;
	}
	
	/**
	 * 获取：发布时间
	 */
	public Date getFabushijian() {
		return fabushijian;
	}
				
	
	/**
	 * 设置：摄影师账号
	 */
	 
	public void setSheyingshizhanghao(String sheyingshizhanghao) {
		this.sheyingshizhanghao = sheyingshizhanghao;
	}
	
	/**
	 * 获取：摄影师账号
	 */
	public String getSheyingshizhanghao() {
		return sheyingshizhanghao;
	}
				
	
	/**
	 * 设置：摄影师姓名
	 */
	 
	public void setSheyingshixingming(String sheyingshixingming) {
		this.sheyingshixingming = sheyingshixingming;
	}
	
	/**
	 * 获取：摄影师姓名
	 */
	public String getSheyingshixingming() {
		return sheyingshixingming;
	}
				
	
	/**
	 * 设置：摄影师级别
	 */
	 
	public void setSheyingshijibie(String sheyingshijibie) {
		this.sheyingshijibie = sheyingshijibie;
	}
	
	/**
	 * 获取：摄影师级别
	 */
	public String getSheyingshijibie() {
		return sheyingshijibie;
	}
				
	
	/**
	 * 设置：用户账号
	 */
	 
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	
	/**
	 * 获取：用户账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
				
	
	/**
	 * 设置：用户姓名
	 */
	 
	public void setYonghuxingming(String yonghuxingming) {
		this.yonghuxingming = yonghuxingming;
	}
	
	/**
	 * 获取：用户姓名
	 */
	public String getYonghuxingming() {
		return yonghuxingming;
	}
				
	
	/**
	 * 设置：用户电话
	 */
	 
	public void setYonghudianhua(String yonghudianhua) {
		this.yonghudianhua = yonghudianhua;
	}
	
	/**
	 * 获取：用户电话
	 */
	public String getYonghudianhua() {
		return yonghudianhua;
	}
			
}
