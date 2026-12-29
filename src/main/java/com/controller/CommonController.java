package com.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.utils.*;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.annotation.IgnoreAuth;
import com.baidu.aip.face.AipFace;
import com.service.CommonService;
import com.service.ConfigService;
import com.utils.Result;

import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import org.apache.commons.io.IOUtils;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
/**
 * 通用接口
 */
@RestController
public class CommonController{
	@Autowired
	private CommonService commonService;

    private static AipFace client = null;
    
    @Autowired
    private ConfigService configService;

	private final RestTemplate restTemplate;

	@Autowired
	public CommonController(RestTemplateBuilder restTemplateBuilder) {
		this.restTemplate = restTemplateBuilder.build();
	}

	/**
	 * 获取table表中的column列表(联动接口)
	 * @param table
	 * @param column
	 * @return
	 */
	@IgnoreAuth
	@RequestMapping("/option/{tableName}/{columnName}")
	public Result getOption(@PathVariable("tableName") String tableName, @PathVariable("columnName") String columnName, @RequestParam(required = false) String conditionColumn, @RequestParam(required = false) String conditionValue, String level, String parent) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("table", tableName);
		params.put("column", columnName);
		if(StringUtils.isNotBlank(level)) {
			params.put("level", level);
		}
		if(StringUtils.isNotBlank(parent)) {
			params.put("parent", parent);
		}
        if(StringUtils.isNotBlank(conditionColumn)) {
            params.put("conditionColumn", conditionColumn);
        }
        if(StringUtils.isNotBlank(conditionValue)) {
            params.put("conditionValue", conditionValue);
        }
		List<String> data = commonService.getOption(params);
		return Result.ok().put("data", data);
	}
	
	/**
	 * 根据table中的column获取单条记录
	 * @param table
	 * @param column
	 * @return
	 */
	@IgnoreAuth
	@RequestMapping("/follow/{tableName}/{columnName}")
	public Result getFollowByOption(@PathVariable("tableName") String tableName, @PathVariable("columnName") String columnName, @RequestParam String columnValue) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("table", tableName);
		params.put("column", columnName);
		params.put("columnValue", columnValue);
		Map<String, Object> result = commonService.getFollowByOption(params);
        Object o = null;
        try {
            Class<?> c1 = Class.forName("com.entity."+tableName.substring(0, 1).toUpperCase()+tableName.substring(1)+"Entity");
            o = MapUtils.mapToObject(result, c1);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e) {
            e.printStackTrace();
        }
        return Result.ok().put("data", o);
	}
	
	/**
	 * 修改table表的sfsh状态
	 * @param table
	 * @param map
	 * @return
	 */
	@RequestMapping("/sh/{tableName}")
	public Result sh(@PathVariable("tableName") String tableName, @RequestBody Map<String, Object> map) {
		map.put("table", tableName);
		commonService.sh(map);
		return Result.ok();
	}
	
	/**
	 * 获取需要提醒的记录数
	 * @param tableName
	 * @param columnName
	 * @param type 1:数字 2:日期
	 * @param map
	 * @return
	 */
	@IgnoreAuth
	@RequestMapping("/remind/{tableName}/{columnName}/{type}")
	public Result remindCount(@PathVariable("tableName") String tableName, @PathVariable("columnName") String columnName,
                              @PathVariable("type") String type, @RequestParam Map<String, Object> map) {
		map.put("table", tableName);
		map.put("column", columnName);
		map.put("type", type);
		
		if(type.equals("2")) {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar c = Calendar.getInstance();
			Date remindStartDate = null;
			Date remindEndDate = null;
			if(map.get("remindstart")!=null) {
				Integer remindStart = Integer.parseInt(map.get("remindstart").toString());
				c.setTime(new Date()); 
				c.add(Calendar.DAY_OF_MONTH,remindStart);
				remindStartDate = c.getTime();
				map.put("remindstart", sdf.format(remindStartDate));
			}
			if(map.get("remindend")!=null) {
				Integer remindEnd = Integer.parseInt(map.get("remindend").toString());
				c.setTime(new Date());
				c.add(Calendar.DAY_OF_MONTH,remindEnd);
				remindEndDate = c.getTime();
				map.put("remindend", sdf.format(remindEndDate));
			}
		}
		
		int count = commonService.remindCount(map);
		return Result.ok().put("count", count);
	}
	
	/**
	 * 单列求和
	 */
	@IgnoreAuth
	@RequestMapping("/cal/{tableName}/{columnName}")
	public Result cal(@PathVariable("tableName") String tableName, @PathVariable("columnName") String columnName) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("table", tableName);
		params.put("column", columnName);
		Map<String, Object> result = commonService.selectCal(params);
		return Result.ok().put("data", result);
	}
	
	/**
	 * 分组统计
	 */
	@IgnoreAuth
	@RequestMapping("/group/{tableName}/{columnName}")
	public Result group(@PathVariable("tableName") String tableName, @PathVariable("columnName") String columnName) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("table", tableName);
		params.put("column", columnName);
		List<Map<String, Object>> result = commonService.selectGroup(params);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		for(Map<String, Object> m : result) {
			for(String k : m.keySet()) {
				if(m.get(k) instanceof Date) {
					m.put(k, sdf.format((Date)m.get(k)));
				}
			}
		}
		return Result.ok().put("data", result);
	}
	
	/**
	 * （按值统计）
	 */
	@IgnoreAuth
	@RequestMapping("/value/{tableName}/{xColumnName}/{yColumnName}")
	public Result value(@PathVariable("tableName") String tableName, @PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("table", tableName);
		params.put("xColumn", xColumnName);
		params.put("yColumn", yColumnName);
		List<Map<String, Object>> result = commonService.selectValue(params);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		for(Map<String, Object> m : result) {
			for(String k : m.keySet()) {
				if(m.get(k) instanceof Date) {
					m.put(k, sdf.format((Date)m.get(k)));
				}
			}
		}
		return Result.ok().put("data", result);
	}

	/**
 	 * （按值统计）时间统计类型
	 */
	@IgnoreAuth
	@RequestMapping("/value/{tableName}/{xColumnName}/{yColumnName}/{timeStatType}")
	public Result valueDay(@PathVariable("tableName") String tableName, @PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("table", tableName);
		params.put("xColumn", xColumnName);
		params.put("yColumn", yColumnName);
		params.put("timeStatType", timeStatType);
		List<Map<String, Object>> result = commonService.selectTimeStatValue(params);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		for(Map<String, Object> m : result) {
			for(String k : m.keySet()) {
				if(m.get(k) instanceof Date) {
					m.put(k, sdf.format((Date)m.get(k)));
				}
			}
		}
		return Result.ok().put("data", result);
	}
	


    /**
    * MySQL数据库导出
    */
    @RequestMapping("/mysqldump")
    public void exportDatabaseTool(HttpServletResponse response)throws InterruptedException {
        String fileName = "mysql.dmp";
        try {
            Runtime runtime = Runtime.getRuntime();
            String path = "D:\\biyesheji\\mysql-5.7.32-winx64\\bin";
            String cmd = "mysqldump -h127.0.0.1 -uroot -P33061 -p123456 springboot515";
            cmd = path +"/" + cmd;
            Process process = runtime.exec(cmd);
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024*4];
            int n = 0;
            while (-1 != (n = process.getInputStream().read(buffer))) {
                output.write(buffer, 0, n);
            }
            response.reset();
            response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName+"\"");
            response.setHeader("Cache-Control", "no-cache");
            response.setHeader("Access-Control-Allow-Credentials", "true");
            response.setContentType("application/octet-stream; charset=UTF-8");
            IOUtils.write(output.toByteArray(), response.getOutputStream());
        }catch (IOException e) {
            e.printStackTrace();
        }
    }


	/*
	 * deepseek(接收用户的提问，将其封装成 JSON 格式的请求，
	 * 发送到 DeepSeek AI 的 API 接口，获取 AI 的回复，并将回复内容返回给前端。)
	 *实际上有个验证信息，带上验证信息请求deepseek的URL
	 */
	//当前端发送一个请求到/deepseek/askai路径时，会调用dsAskai方法来处理该请求
	//@IgnoreAuth忽略该接口的身份验证
	@RequestMapping("/deepseek/askai")
	@IgnoreAuth
	public Result dsAskai(@RequestBody requestBody ask) {
		//定义了一个公共方法dsAskai，返回类型为Result
		//@RequestBody表示从 HTTP 请求的主体中读取数据，并将接收到的JSON字符串其反序列化为requestBody对象
		//根据JSON中的键值对和requestBody类的属性进行匹配
		// "ask"对应的值赋值给requestBody对象的ask属性
		//requestBody类用于存储用户的提问内容
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Bearer sk-4b0311f3b22e4c09917be3541c74dca8");
		//创建一个HttpHeaders对象，用于设置 HTTP 请求的头部信息
		//设置请求的内容类型为 JSON
		//设置请求的授权信息,使用Bearer Token进行身份验证,sk...为令牌
        //使用JSONObject和JSONArray构建一个 JSON 格式的请求数据
		String requestJson = new JSONObject()
				.put("model", "deepseek-chat")
				.put("messages", new JSONArray()
						.put(new JSONObject().put("role", "user").put("content", ask.getAsk()))
				).toString();
        //指定要使用的 AI 模型为deepseek-chat
		//设置对话消息,只有用户消息,角色为user,内容为用户通过requestBody传递的提问内容
		//最后转为字符串
		HttpEntity<String> entity = new HttpEntity<>(requestJson, headers);
        //创建一个HttpEntity对象，将请求的JSON数据和头部信息封装在一起
		//指定要请求的 API 地址
		String url = "https://api.deepseek.com/chat/completions";
		String response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class).getBody();
        //使用RestTemplate发送一个POST请求
		//将请求创建的实体entity发送到指定的URL，并期望返回一个字符串类型的响应。
		//.getBody()获取响应的主体内容
		//对响应的 JSON 数据进行解析，提取出 AI 模型返回的回复内容
		String content = new JSONObject(response).getJSONArray("choices").getJSONObject(0).getJSONObject("message").getString("content");
		return Result.ok().put("data", content);
		//创建一个表示成功的结果对象，并将 AI 模型的回复内容存储在data字段中，最后返回该结果对象。
	}
}
class requestBody {
	//用于存储用户的提问内容
	private String ask;

	public String getAsk() {
		return ask;
	}

	public void setAsk(String ask) {
		this.ask = ask;
	}
	//用于设置 ask 变量的值,this用于区分成员变量ask和方法参数ask,表示当前对象的引用。
}
