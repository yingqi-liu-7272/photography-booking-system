package com.controller;

import java.text.SimpleDateFormat;
import java.util.*;
import java.lang.*;
import javax.servlet.http.HttpServletRequest;

import com.alibaba.fastjson.JSONObject;
import com.alipay.api.domain.AlipayTradeQueryModel;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradeQueryResponse;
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

import com.entity.SheyingyuyueEntity;
import com.entity.view.SheyingyuyueView;

import com.service.SheyingyuyueService;
import com.utils.Result;

import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import com.alipay.api.AlipayClient;
import com.alipay.api.AlipayApiException;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.config.AlipayConfig;

/**
 * 摄影预约
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-01 22:06:10
 */
@RestController
@RequestMapping("/sheyingyuyue")
//用于映射 HTTP 请求的注解
public class SheyingyuyueController {
    @Autowired
    private SheyingyuyueService sheyingyuyueService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public Result page(@RequestParam Map<String, Object> params, SheyingyuyueEntity sheyingyuyue,
                       HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			sheyingyuyue.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("sheyingshi")) {
			sheyingyuyue.setSheyingshizhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();


        //查询结果
		PageUtils page = sheyingyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingyuyue), params), params));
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
    public Result list(@RequestParam Map<String, Object> params, SheyingyuyueEntity sheyingyuyue,
                       HttpServletRequest request){
        //设置查询条件
        EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();

        //查询结果
		PageUtils page = sheyingyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingyuyue), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏(敏感信息)
        DeSensUtil.desensitize(page,deSens);
        return Result.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public Result list(SheyingyuyueEntity sheyingyuyue){
       	EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();
      	ew.allEq(MPUtil.allEQMapPre( sheyingyuyue, "sheyingyuyue")); 
        return Result.ok().put("data", sheyingyuyueService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public Result query(SheyingyuyueEntity sheyingyuyue){
        EntityWrapper< SheyingyuyueEntity> ew = new EntityWrapper< SheyingyuyueEntity>();
 		ew.allEq(MPUtil.allEQMapPre( sheyingyuyue, "sheyingyuyue")); 
		SheyingyuyueView sheyingyuyueView =  sheyingyuyueService.selectView(ew);
		return Result.ok("查询摄影预约成功").put("data", sheyingyuyueView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public Result info(@PathVariable("id") Long id){
        SheyingyuyueEntity sheyingyuyue = sheyingyuyueService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(sheyingyuyue,deSens);
        return Result.ok().put("data", sheyingyuyue);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public Result detail(@PathVariable("id") Long id){
        SheyingyuyueEntity sheyingyuyue = sheyingyuyueService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(sheyingyuyue,deSens);
        return Result.ok().put("data", sheyingyuyue);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public Result save(@RequestBody SheyingyuyueEntity sheyingyuyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(sheyingyuyue);
        sheyingyuyueService.insert(sheyingyuyue);
        return Result.ok().put("data",sheyingyuyue.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public Result add(@RequestBody SheyingyuyueEntity sheyingyuyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(sheyingyuyue);
        sheyingyuyueService.insert(sheyingyuyue);
        return Result.ok().put("data",sheyingyuyue.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public Result update(@RequestBody SheyingyuyueEntity sheyingyuyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(sheyingyuyue);
        //全部更新
        sheyingyuyueService.updateById(sheyingyuyue);
        return Result.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public Result update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<SheyingyuyueEntity> list = new ArrayList<SheyingyuyueEntity>();
        for(Long id : ids) {
            SheyingyuyueEntity sheyingyuyue = sheyingyuyueService.selectById(id);
            sheyingyuyue.setSfsh(sfsh);
            sheyingyuyue.setShhf(shhf);
            list.add(sheyingyuyue);
        }
        sheyingyuyueService.updateBatchById(list);
        return Result.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public Result delete(@RequestBody Long[] ids){
        sheyingyuyueService.deleteBatchIds(Arrays.asList(ids));
        return Result.ok();
    }
    




    /**
    * 支付宝支付
    */
    @RequestMapping("/alipay")
    public Result payController(HttpServletRequest request, HttpServletResponse response, @RequestParam(required = false) Integer isFront) throws IOException {
        //从请求参数中获取订单编号
        String out_trade_no = new String(request.getParameter("tradeno"));
        // 根据订单编号查询摄影预约订单信息
        SheyingyuyueEntity sheyingyuyue = sheyingyuyueService.selectOne(new EntityWrapper<SheyingyuyueEntity>().eq("dingdanbianhao", out_trade_no));
        if(sheyingyuyue == null){
            return Result.error("未查询到订单");
        }
        //设置请求和响应的字符编码
        request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");
        //构建支付宝支付对象
        AlipayClient alipayClient = new DefaultAlipayClient(AlipayConfig.gatewayUrl, AlipayConfig.app_id, AlipayConfig.merchant_private_key, "json", AlipayConfig.charset, AlipayConfig.alipay_public_key, AlipayConfig.sign_type);
        //构建支付宝请求参数
        AlipayTradePagePayRequest alipayRequest = new AlipayTradePagePayRequest();
        //设置详情页面地址
        //isFront 主要用于区分前端支付和后端支付场景
        // 根据isFront参数设置支付成功后的返回URL
        if(isFront!=null && isFront==1) {
            //前端支付场景
            alipayRequest.setReturnUrl(String.format(AlipayConfig.return_url_f, sheyingyuyue.getId()));
        } else {
            //后端支付场景或其他情况
            alipayRequest.setReturnUrl(AlipayConfig.return_url_b+"sheyingyuyue");
        }
        //设置回调地址
        alipayRequest.setNotifyUrl(AlipayConfig.notify_url+"sheyingyuyue"+"/notify");
        // 获取订单总金额和主题，并处理字符编码
        String total_amount = new String(request.getParameter("totalamount").getBytes("ISO-8859-1"),"UTF-8");
        String subject = new String(request.getParameter("subject"));
        String body = "";
        //设置支付宝请求内容
        alipayRequest.setBizContent("{\"out_trade_no\":\"" + out_trade_no + "\","
                + "\"total_amount\":\"" + total_amount + "\","
                + "\"subject\":\"" + subject + "\","
                + "\"body\":\"" + body + "\","
                + "\"product_code\":\"FAST_INSTANT_TRADE_PAY\"}");

        String form = "";
        try {
            //调用支付宝SDK生成支付表单
            form = alipayClient.pageExecute(alipayRequest).getBody();
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
        //返回包含支付表单的成功结果
        return Result.ok().put("data",form);
    }

    /**
     * 功能：支付宝服务器异步通知页面
     *************************页面功能说明*************************
     * 创建该页面文件时，请留心该页面文件中无任何HTML代码及空格。
     * 该页面不能在本机电脑测试，请到服务器上做测试。请确保外部可以访问该页面。
     * 如果没有收到该页面返回的 success
     * 建议该页面只做支付成功的业务逻辑处理，退款的处理请以调用退款查询接口的结果为准。
     */
    //这个方法主要用于接收支付宝发送的支付结果通知，并根据通知中的交易状态更新系统中的订单状态
    @IgnoreAuth
    @RequestMapping("notify")
    public Result nofity(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //获取支付宝POST过来反馈信息
        // 接收并解析支付宝通知参数
        Map<String,String> params = new HashMap<String,String>();
        Map<String,String[]> requestParams = request.getParameterMap();
        for (Iterator<String> iter = requestParams.keySet().iterator(); iter.hasNext();) {
            String name = (String) iter.next();
            String[] values = (String[]) requestParams.get(name);
            String valueStr = "";
            for (int i = 0; i < values.length; i++) {
                valueStr = (i == values.length - 1) ? valueStr + values[i]
                        : valueStr + values[i] + ",";
            }
            //乱码解决，这段代码在出现乱码时使用，处理字符编码
            valueStr = new String(valueStr.getBytes("ISO-8859-1"), "utf-8");
            params.put(name, valueStr);
        }
        //获取商户订单号
        String out_trade_no = new String(request.getParameter("out_trade_no").getBytes("ISO-8859-1"),"UTF-8");
        //获取支付宝交易号
        String trade_no = new String(request.getParameter("trade_no").getBytes("ISO-8859-1"),"UTF-8");
        //获取交易状态
        String trade_status = new String(request.getParameter("trade_status").getBytes("ISO-8859-1"),"UTF-8");
        if(trade_status.equals("TRADE_FINISHED")){
            //判断该笔订单是否在商户网站中已经做过处理
            //如果没有做过处理，根据订单号（out_trade_no）在商户网站的订单系统中查到该笔订单的详细，并执行商户的业务程序
            //如果有做过处理，不执行商户的业务程序

            //注意：
            //退款日期超过可退款期限后（如三个月可退款），支付宝系统发送该交易状态通知
        }else if (trade_status.equals("TRADE_SUCCESS")){
            //判断该笔订单是否在商户网站中已经做过处理
            //如果没有做过处理，根据订单号（out_trade_no）在商户网站的订单系统中查到该笔订单的详细，并执行商户的业务程序
            //如果有做过处理，不执行商户的业务程序

            //注意：
            //付款完成后，支付宝系统发送该交易状态通知
            //根据订单编号查询摄影预约订单信息,
            // 调用方法，将订单支付状态属性 ispay 设置为 "已支付"，更新后sheyingyuyue对象保存到数据库中
            SheyingyuyueEntity sheyingyuyue = sheyingyuyueService.selectOne(new EntityWrapper<SheyingyuyueEntity>().eq("dingdanbianhao", out_trade_no));
            if(sheyingyuyue!=null) {
                sheyingyuyue.setIspay("已支付");
                sheyingyuyueService.updateById(sheyingyuyue);
            }
        }
        // 返回成功结果
        return Result.ok();
    }

    @IgnoreAuth
    @RequestMapping("queryPay")
    public Result queryPay(@RequestParam(name = "orderNo", defaultValue = "") String orderNo) {
        //StringUtils.isBlank()用于检查一个字符串是否为空,为null，空字符串，返回true,则执行参数缺失代码
        if(StringUtils.isBlank(orderNo)) {
            return Result.error("参数缺失");
        }
        // 根据订单号查询摄影预约订单信息，如果未查询到订单，返回错误信息
        SheyingyuyueEntity sheyingyuyue = sheyingyuyueService.selectOne(new EntityWrapper<SheyingyuyueEntity>().eq("dingdanbianhao", orderNo));
        if(sheyingyuyue == null){
            return Result.error("未查询到订单");
        }
        // 初始化SDK，初始化支付宝客户端
        AlipayClient alipayClient = new DefaultAlipayClient(AlipayConfig.gatewayUrl, AlipayConfig.app_id, AlipayConfig.merchant_private_key, "json", AlipayConfig.charset, AlipayConfig.alipay_public_key, AlipayConfig.sign_type);

        // 构造请求参数以调用接口，构造支付宝交易查询请求
        AlipayTradeQueryRequest request = new AlipayTradeQueryRequest();
        AlipayTradeQueryModel model = new AlipayTradeQueryModel();

        // 设置订单支付时传入的商户订单号
        model.setOutTradeNo(orderNo);
        request.setBizModel(model);
        try {
            //执行查询请求,解析响应结果
            AlipayTradeQueryResponse response = alipayClient.execute(request);
            JSONObject resp = JSONObject.parseObject(response.getBody());
            JSONObject respData = resp.getJSONObject("alipay_trade_query_response");
            if(respData == null) {
                return Result.error("支付查询失败");
            }
            //获取交易状态
            String tradeStatus = respData.getString("trade_status");
            //创建HashMap对象，键的类型为String，值的类型为 Object，赋值给dataMap变量
            //1为传递给HashMap构造函数的初始容量参数
            // 把查询到的支付结果状态码放入到map中，并通过Result.ok方法将其返回给前端
            Map<String, Object> dataMap = new HashMap<>(1);
            dataMap.put("tradeStatus", tradeStatus);
            return Result.ok(dataMap);
        }catch (Exception e) {
            //处理异常，返回错误信息
            return Result.error("查询支付结果失败");
        }
    }


    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public Result value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        // @PathVariable:将 URL 路径中的两个变量{}{} 绑定到对应方法参数上
        //构建缓存文件的路径,检查该文件是否存在,转换为字符串
        //将读取的JSON数组内容转换为Java列表，并封装到 Result 对象中返回
        java.nio.file.Path path = java.nio.file.Paths.get("value_sheyingyuyue_" + xColumnName + "_" + yColumnName + "_timeType.json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return Result.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        //构建查询统计条件
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        //创建一个HashMap对象params,并将xColumnName和yColumnName作为键值对添加到 params 中
        ////创建对象，用于构建查询条件(创建ew),从会话中获取 tableName，if是，添加查询条件
        //每个角色只能查询到与其相关的数据
        EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
                                                if(tableName.equals("yonghu")) {
            ew.eq("yonghuzhanghao", (String)request.getSession().getAttribute("username"));
        }
                        if(tableName.equals("sheyingshi")) {
            ew.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
        }
                                    //获取结果
        //调用的selectValue方法,传入查询参数params和查询条件ew，并将查询结果存储在result列表中。
        List<Map<String, Object>> result = sheyingyuyueService.selectValue(params, ew);
                        //格式化日期数据(定义对象调用方法传入ymd餐数)
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        //对结果进行排序
        Collections.sort(result, (map1, map2) -> {
            //Collections.sort用于对列表进行排序
            //result为需要排序的列表，列表中的每个元素是一个 Map<String, Object>
            // map1 和 map2 是列表中要比较的两个元素，获取键为 "total" 的值，转为number型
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
            //将total2和total1转换为double类型(适合对精度要求较高的计算,更精确),进行比较
            //total2>1,返回一个正数，等于返回0，小于返回负数
        });
        return Result.ok().put("data", result);
        //查询结果封装到Result对象中，并返回给前端
    }
    
    /**
     * （按值统计(多)）
     */
    @RequestMapping("/valueMul/{xColumnName}")
    public Result valueMul(@PathVariable("xColumnName") String xColumnName, @RequestParam String yColumnNameMul, HttpServletRequest request)  throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_sheyingyuyue_" + xColumnName + "_" + yColumnNameMul + "_timeType.json");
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
        EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            ew.eq("yonghuzhanghao", (String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("sheyingshi")) {
            ew.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
        }
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = sheyingyuyueService.selectValue(params, ew);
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
        //@PathVariable用于从请求的路径中提取变量值，并将其赋值给对应的方法参数
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_sheyingyuyue_" + xColumnName + "_" + yColumnName + "_"+timeStatType+".json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return Result.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("timeStatType", timeStatType);
        //构建查询统计条件
        EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            ew.eq("yonghuzhanghao", (String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("sheyingshi")) {
            ew.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
        }
        List<Map<String, Object>> result = sheyingyuyueService.selectTimeStatValue(params, ew);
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
        java.nio.file.Path path = java.nio.file.Paths.get("value_sheyingyuyue_" + xColumnName + "_" + yColumnNameMul + "_" + timeStatType + ".json");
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
        EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            ew.eq("yonghuzhanghao", (String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("sheyingshi")) {
            ew.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
        }
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = sheyingyuyueService.selectTimeStatValue(params, ew);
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
    //定义一个请求映射,用于将 HTTP 请求映射到该方法
    public Result group(@PathVariable("columnName") String columnName,
                        @RequestParam(name = "year", defaultValue = "") String year,
                        HttpServletRequest request) throws IOException {
        //定义了一个公共方法 group，返回类型为 Result，Result 是自定义的响应结果类，用于封装返回给前端的数据和状态信息。
        // @PathVariable 注解:将 URL 路径中的{columnName}绑定到方法参数columnName上(用于从请求的路径中提取变量值，并将其赋值给对应的方法参数)
        //@RequestParam 注解:获取请求参数 year，name 指定参数名，defaultValue 指定参数的默认值为空字符串。
        // 如果前端请求中没有传递 year 参数，则使用默认值。
        //读取文件，如果文件存在，则优先返回文件内容
//        java.nio.file.Path path = java.nio.file.Paths.get("group_sheyingyuyue_" + columnName + "_timeType.json");
//        if(java.nio.file.Files.exists(path)){
//            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
//            return Result.ok().put("data", (new org.json.JSONArray(content)).toList());
//        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("column", columnName);
        //一个 Map 对象 params，放入一个键值对，column为键，并将 columnName(值)放入其中
        //构建查询统计条件
        EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();
        //创建一个 EntityWrapper 对象，用于构建数据库查询条件
        String tableName = request.getSession().getAttribute("tableName").toString();
        //从会话中获取 tableName，根据不同的 tableName 构建不同的查询条件
        //判断身份(eq 方法的作用是增加一个等于条件到查询条件里)增加一个查询条件
        //StringUtils是个工具类，isNotBlank是该类的一个静态方法。
        //该方法用于判断传入的字符串是否不为空且不只包含空白字符。若 year 满足条件，返回 true；反之返回 false。
        //lt 方法用于在查询条件里添加小于条件 gt相反
        if(tableName.equals("yonghu")) {
            ew.eq("yonghuzhanghao", (String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("sheyingshi")) {
            ew.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
        }
        if(StringUtils.isNotBlank(year)) {
            ew.gt("yuyueshijian", year + "-01-01");
            ew.lt("yuyueshijian", year + "-12-31");
        }
        List<Map<String, Object>> result = sheyingyuyueService.selectGroup(params, ew);
        //selectGroup 方法进行数据查询,两个对象(params传递所需参数(前面将columnName放入)，ew构建数据库查询条件)
        //调用方法，传入参数，结果返回赋值给result变量
        //返回一个 List<Map<String, Object>> 类型的结果集
        //创建类的对象，调用类的构造方法（参数ymd）
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        //创建日期格式化对象
        //遍历查询结果,循坏每条记录然后是每个字段，将日期数据格式化为以上的ymd,重新放入
        //instanceof:运算符判断当前字段的值是否为 Date 类型
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return Result.ok().put("data", result);
        //封装查询结果到自定义的响应结果类 Result 中，并返回给前端
        // 创建一个表示操作成功的 Result 对象
    }    




    /**
     * 总数量
     */
    @RequestMapping("/count")
    public Result count(@RequestParam Map<String, Object> params, SheyingyuyueEntity sheyingyuyue, HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            sheyingyuyue.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("sheyingshi")) {
            sheyingyuyue.setSheyingshizhanghao((String)request.getSession().getAttribute("username"));
        }
        EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();
        int count = sheyingyuyueService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingyuyue), params), params));
        return Result.ok().put("data", count);
    }

}
