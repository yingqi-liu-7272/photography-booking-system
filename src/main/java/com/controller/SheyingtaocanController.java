package com.controller;

import java.text.SimpleDateFormat;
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

import com.entity.SheyingtaocanEntity;
import com.entity.view.SheyingtaocanView;

import com.service.SheyingtaocanService;
import com.utils.Result;

import java.io.IOException;
import com.service.StoreupService;

/**
 * 摄影套餐
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-01 22:06:10
 */
@RestController
@RequestMapping("/sheyingtaocan")
public class SheyingtaocanController {
    @Autowired
    private SheyingtaocanService sheyingtaocanService;

    @Autowired
    private StoreupService storeupService;





    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public Result page(@RequestParam Map<String, Object> params, SheyingtaocanEntity sheyingtaocan,
                       HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("sheyingshi")) {
			sheyingtaocan.setSheyingshizhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<SheyingtaocanEntity> ew = new EntityWrapper<SheyingtaocanEntity>();


        //查询结果
		PageUtils page = sheyingtaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingtaocan), params), params));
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
    public Result list(@RequestParam Map<String, Object> params, SheyingtaocanEntity sheyingtaocan,
                       HttpServletRequest request){
        //设置查询条件
        EntityWrapper<SheyingtaocanEntity> ew = new EntityWrapper<SheyingtaocanEntity>();

        //查询结果
		PageUtils page = sheyingtaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingtaocan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return Result.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public Result list(SheyingtaocanEntity sheyingtaocan){
       	EntityWrapper<SheyingtaocanEntity> ew = new EntityWrapper<SheyingtaocanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( sheyingtaocan, "sheyingtaocan")); 
        return Result.ok().put("data", sheyingtaocanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public Result query(SheyingtaocanEntity sheyingtaocan){
        EntityWrapper< SheyingtaocanEntity> ew = new EntityWrapper< SheyingtaocanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( sheyingtaocan, "sheyingtaocan")); 
		SheyingtaocanView sheyingtaocanView =  sheyingtaocanService.selectView(ew);
		return Result.ok("查询摄影套餐成功").put("data", sheyingtaocanView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public Result info(@PathVariable("id") Long id){
        SheyingtaocanEntity sheyingtaocan = sheyingtaocanService.selectById(id);
        if(null==sheyingtaocan.getClicknum()){
            sheyingtaocan.setClicknum(0);
        }
		sheyingtaocan.setClicknum(sheyingtaocan.getClicknum()+1);
		sheyingtaocan.setClicktime(new Date());
		sheyingtaocanService.updateById(sheyingtaocan);
        sheyingtaocan = sheyingtaocanService.selectView(new EntityWrapper<SheyingtaocanEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(sheyingtaocan,deSens);
        return Result.ok().put("data", sheyingtaocan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public Result detail(@PathVariable("id") Long id){
        SheyingtaocanEntity sheyingtaocan = sheyingtaocanService.selectById(id);
        if(null==sheyingtaocan.getClicknum()){
            sheyingtaocan.setClicknum(0);
        }
		sheyingtaocan.setClicknum(sheyingtaocan.getClicknum()+1);
		sheyingtaocan.setClicktime(new Date());
		sheyingtaocanService.updateById(sheyingtaocan);
        sheyingtaocan = sheyingtaocanService.selectView(new EntityWrapper<SheyingtaocanEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(sheyingtaocan,deSens);
        return Result.ok().put("data", sheyingtaocan);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public Result save(@RequestBody SheyingtaocanEntity sheyingtaocan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(sheyingtaocan);
        sheyingtaocanService.insert(sheyingtaocan);
        return Result.ok().put("data",sheyingtaocan.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public Result add(@RequestBody SheyingtaocanEntity sheyingtaocan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(sheyingtaocan);
        sheyingtaocanService.insert(sheyingtaocan);
        return Result.ok().put("data",sheyingtaocan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public Result update(@RequestBody SheyingtaocanEntity sheyingtaocan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(sheyingtaocan);
        //全部更新
        sheyingtaocanService.updateById(sheyingtaocan);
        return Result.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public Result delete(@RequestBody Long[] ids){
        sheyingtaocanService.deleteBatchIds(Arrays.asList(ids));
        return Result.ok();
    }
    
	/**
     * 前台智能排序
     */
	//忽略身份验证
    //将 HTTP 请求映射到该方法
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public Result autoSort(@RequestParam Map<String, Object> params, SheyingtaocanEntity sheyingtaocan, HttpServletRequest request, String pre){
	    //通过 @RequestParam 注解将请求中的参数封装到一个 Map 中
        // 接收一个 SheyingtaocanEntity 类型的对象
        //创建一个EntityWrapper对象，用于构建 SQL查询条件
        //建两个 Map 对象
        // newMap 用于存储处理后的参数，param 目前为空，后续会用来存储特定的参数。
        EntityWrapper<SheyingtaocanEntity> ew = new EntityWrapper<SheyingtaocanEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
        //将param中的参数按照pre的规则进行处理后存储到newMap中
        //但param初始为空，所以这段代码目前不会有实际效果
        // 需要根据实际情况对 param 进行赋值。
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
		//将请求参数中的sort设置为clicknum,order设置为desc,表示按照浏览次数降序排序
		params.put("sort", "clicknum");
        params.put("order", "desc");
        //调用sheyingtaocanService的queryPage方法进行分页查询
        //MPUtil自定义工具类
        //MPUtil.likeOrEq用于构建模糊查询或相等查询条件,将 sheyingtaocan 对象中的属性值作为查询条件添加到 ew 中
        //MPUtil.between用于构建范围查询条件,根据 params 中的信息在 EntityWrapper 中添加范围查询条件
        //MPUtil.sort用于对查询结果进行排序。
		PageUtils page = sheyingtaocanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingtaocan), params), params));
        return Result.ok().put("data", page);
    }






    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public Result value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_sheyingtaocan_" + xColumnName + "_" + yColumnName + "_timeType.json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return Result.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        //构建查询统计条件
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        EntityWrapper<SheyingtaocanEntity> ew = new EntityWrapper<SheyingtaocanEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
                                                if(tableName.equals("sheyingshi")) {
            ew.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
        }
                                        //获取结果
        List<Map<String, Object>> result = sheyingtaocanService.selectValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        Collections.sort(result, (map1, map2) -> {
            // 假设 total 总是存在并且是数值类型
            Number total1 = (Number) map1.get("total");
            Number total2 = (Number) map2.get("total");
            if(total1==null)
            {
                total1 = 0;
            }
            if(total2==null)
            {
                total2 = 0;
            }
            return Double.compare(total2.doubleValue(), total1.doubleValue());
        });
        return Result.ok().put("data", result);
    }
    
    /**
     * （按值统计(多)）
     */
    @RequestMapping("/valueMul/{xColumnName}")
    public Result valueMul(@PathVariable("xColumnName") String xColumnName, @RequestParam String yColumnNameMul, HttpServletRequest request)  throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_sheyingtaocan_" + xColumnName + "_" + yColumnNameMul + "_timeType.json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return Result.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        //构建查询统计条件
        EntityWrapper<SheyingtaocanEntity> ew = new EntityWrapper<SheyingtaocanEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("sheyingshi")) {
            ew.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
        }
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = sheyingtaocanService.selectValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return Result.ok().put("data", result2);
    }
    
    /**
     * （按值统计）时间统计类型
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}/{timeStatType}")
    public Result valueDay(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType, HttpServletRequest request) throws IOException {
        //根据路径变量构建一个 JSON 文件的路径
        // 读取文件，如果文件存在，则优先返回文件内容
        //内容转换为JSONArray，再将JSONArray转换为Java列表，最后将其封装在Result对象中返回。
        java.nio.file.Path path = java.nio.file.Paths.get("value_sheyingtaocan_" + xColumnName + "_" + yColumnName + "_"+timeStatType+".json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return Result.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("timeStatType", timeStatType);
        //构建查询统计条件
        EntityWrapper<SheyingtaocanEntity> ew = new EntityWrapper<SheyingtaocanEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("sheyingshi")) {
            ew.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
        }
        List<Map<String, Object>> result = sheyingtaocanService.selectTimeStatValue(params, ew);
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
     * （按值统计）时间统计类型(多)
     */
    @RequestMapping("/valueMul/{xColumnName}/{timeStatType}")
    public Result valueMulDay(@PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType, @RequestParam String yColumnNameMul, HttpServletRequest request) throws IOException
    {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_sheyingtaocan_" + xColumnName + "_" + yColumnNameMul + "_" + timeStatType + ".json");
        if (java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return Result.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("timeStatType", timeStatType);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        //构建查询统计条件
        EntityWrapper<SheyingtaocanEntity> ew = new EntityWrapper<SheyingtaocanEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("sheyingshi")) {
            ew.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
        }
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = sheyingtaocanService.selectTimeStatValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return Result.ok().put("data", result2);
    }
    
    /**
     * 分组统计
     */
    @RequestMapping("/group/{columnName}")
    //将该方法映射到 /group/{columnName} 路径
    //@PathVariable注解明确了要从 URL 里提取 columnName 这个参数
    //用于从请求的路径中提取变量值，并将其赋值给对应的方法参数
    public Result group(@PathVariable("columnName") String columnName, HttpServletRequest request) throws IOException {
        //根据给定的columnName构建一个 JSON 文件的路径，检查该文件是否存在，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("group_sheyingtaocan_" + columnName + "_timeType.json");
        //构建缓存文件的路径,然后检查文件是否存在，读取文件，转换为字符串
        //将读取的 JSON 数组内容转换为 Java 列表，结果封装到 Result 对象中并返回
        if(java.nio.file.Files.exists(path)){
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return Result.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("column", columnName);
        //创建一个 HashMap 对象 params，并将传入的列名作为键值对添加到 params 中
        //构建查询统计条件(创建对象ew完成)
        //从会话中获取 tableName,
        // 为sheyingshi时，增加一个查询条件，sheyingshizhanghao 等于会话中的 username
        EntityWrapper<SheyingtaocanEntity> ew = new EntityWrapper<SheyingtaocanEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("sheyingshi")) {
            ew.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
        }
        //执行查询,调用selectGroup方法,传入查询参数 params 和查询条件 ew,结果存储在 result 列表中
        //格式化日期数据，instanceof:运算符判断当前字段的值是否为 Date 类型
        //创建一个表示操作成功的 Result 对象
        //查询结果封装到 Result 对象中，并返回给前端
        List<Map<String, Object>> result = sheyingtaocanService.selectGroup(params, ew);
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
     * 总数量
     */
    @RequestMapping("/count")
    public Result count(@RequestParam Map<String, Object> params, SheyingtaocanEntity sheyingtaocan, HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("sheyingshi")) {
            sheyingtaocan.setSheyingshizhanghao((String)request.getSession().getAttribute("username"));
        }
        EntityWrapper<SheyingtaocanEntity> ew = new EntityWrapper<SheyingtaocanEntity>();
        int count = sheyingtaocanService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingtaocan), params), params));
        return Result.ok().put("data", count);
    }

}
