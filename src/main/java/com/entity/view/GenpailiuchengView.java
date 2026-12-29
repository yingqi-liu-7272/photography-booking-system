package com.entity.view;

import com.entity.GenpailiuchengEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 跟拍流程
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-01 22:06:10
 */
@TableName("genpailiucheng")
public class GenpailiuchengView  extends GenpailiuchengEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public GenpailiuchengView(){
	}
 
 	public GenpailiuchengView(GenpailiuchengEntity genpailiuchengEntity){
 	try {
			BeanUtils.copyProperties(this, genpailiuchengEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
