package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.entity.OrdersEntity;
import com.service.OrdersService;

import com.entity.NongfuchanpinEntity;
import com.entity.view.NongfuchanpinView;

import com.service.NongfuchanpinService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 农副产品
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-19 17:41:24
 */
@RestController
@RequestMapping("/nongfuchanpin")
public class NongfuchanpinController {
    @Autowired
    private NongfuchanpinService nongfuchanpinService;

    @Autowired
    private StoreupService storeupService;

    @Autowired
    private OrdersService ordersService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,NongfuchanpinEntity nongfuchanpin,
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("nonghu")) {
			nongfuchanpin.setNonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<NongfuchanpinEntity> ew = new EntityWrapper<NongfuchanpinEntity>();
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);


        //查询结果
		PageUtils page = nongfuchanpinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, nongfuchanpin), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,NongfuchanpinEntity nongfuchanpin, 
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<NongfuchanpinEntity> ew = new EntityWrapper<NongfuchanpinEntity>();
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);

        //查询结果
		PageUtils page = nongfuchanpinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, nongfuchanpin), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( NongfuchanpinEntity nongfuchanpin){
       	EntityWrapper<NongfuchanpinEntity> ew = new EntityWrapper<NongfuchanpinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( nongfuchanpin, "nongfuchanpin")); 
        return R.ok().put("data", nongfuchanpinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(NongfuchanpinEntity nongfuchanpin){
        EntityWrapper< NongfuchanpinEntity> ew = new EntityWrapper< NongfuchanpinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( nongfuchanpin, "nongfuchanpin")); 
		NongfuchanpinView nongfuchanpinView =  nongfuchanpinService.selectView(ew);
		return R.ok("查询农副产品成功").put("data", nongfuchanpinView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        NongfuchanpinEntity nongfuchanpin = nongfuchanpinService.selectById(id);
        if(null==nongfuchanpin.getClicknum()){
            nongfuchanpin.setClicknum(0);
        }
		nongfuchanpin.setClicknum(nongfuchanpin.getClicknum()+1);
		nongfuchanpin.setClicktime(new Date());
		nongfuchanpinService.updateById(nongfuchanpin);
        nongfuchanpin = nongfuchanpinService.selectView(new EntityWrapper<NongfuchanpinEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(nongfuchanpin,deSens);
        return R.ok().put("data", nongfuchanpin);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        NongfuchanpinEntity nongfuchanpin = nongfuchanpinService.selectById(id);
        if(null==nongfuchanpin.getClicknum()){
            nongfuchanpin.setClicknum(0);
        }
		nongfuchanpin.setClicknum(nongfuchanpin.getClicknum()+1);
		nongfuchanpin.setClicktime(new Date());
		nongfuchanpinService.updateById(nongfuchanpin);
        nongfuchanpin = nongfuchanpinService.selectView(new EntityWrapper<NongfuchanpinEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(nongfuchanpin,deSens);
        return R.ok().put("data", nongfuchanpin);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody NongfuchanpinEntity nongfuchanpin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(nongfuchanpin);
        nongfuchanpinService.insert(nongfuchanpin);
        return R.ok().put("data",nongfuchanpin.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody NongfuchanpinEntity nongfuchanpin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(nongfuchanpin);
        nongfuchanpinService.insert(nongfuchanpin);
        return R.ok().put("data",nongfuchanpin.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody NongfuchanpinEntity nongfuchanpin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(nongfuchanpin);
        //全部更新
        nongfuchanpinService.updateById(nongfuchanpin);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        nongfuchanpinService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,NongfuchanpinEntity nongfuchanpin, HttpServletRequest request,String pre){
        EntityWrapper<NongfuchanpinEntity> ew = new EntityWrapper<NongfuchanpinEntity>();
        ew.eq("onshelves","1");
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
		params.put("sort", "clicknum");
        params.put("order", "desc");

		PageUtils page = nongfuchanpinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, nongfuchanpin), params), params));
        return R.ok().put("data", page);
    }


    /**
     * 协同算法（按用户购买推荐）
     */
    @RequestMapping("/autoSort2")
    public R autoSort2(@RequestParam Map<String, Object> params,NongfuchanpinEntity nongfuchanpin, HttpServletRequest request){
        String userId = request.getSession().getAttribute("userId").toString();
        String goodtypeColumn = "chanpinmingcheng";
        //查询用户订单数据
        List<OrdersEntity> orders = ordersService.selectList(new EntityWrapper<OrdersEntity>().eq("userid", userId).eq("tablename", "nongfuchanpin").orderBy("addtime", false));
        List<String> goodtypes = new ArrayList<String>();
        Integer limit = params.get("limit")==null?10:Integer.parseInt(params.get("limit").toString());
        List<NongfuchanpinEntity> nongfuchanpinList = new ArrayList<NongfuchanpinEntity>();
	    //去重
    	List<OrdersEntity> ordersDist = new ArrayList<OrdersEntity>();
    	for(OrdersEntity o1 : orders) {
    		boolean addFlag = true;
    		for(OrdersEntity o2 : ordersDist) {
    			if(o1.getGoodid()==o2.getGoodid() || o1.getGoodtype().equals(o2.getGoodtype())) {
    				addFlag = false;
    				break;
    			}
    		}
    		if(addFlag) ordersDist.add(o1);
    	}
        if(ordersDist!=null && ordersDist.size()>0) {
            for(OrdersEntity o : ordersDist) {
                nongfuchanpinList.addAll(nongfuchanpinService.selectList(new EntityWrapper<NongfuchanpinEntity>().eq(goodtypeColumn, o.getGoodtype())));
            }
        }
        EntityWrapper<NongfuchanpinEntity> ew = new EntityWrapper<NongfuchanpinEntity>();
        params.put("sort", "id");
        params.put("order", "desc");
        // 查询数据并协同过滤，等到需要内容
        PageUtils page = nongfuchanpinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, nongfuchanpin), params), params));
        List<NongfuchanpinEntity> pageList = (List<NongfuchanpinEntity>)page.getList();
        if(nongfuchanpinList.size()<limit) {
                int toAddNum = (limit-nongfuchanpinList.size())<=pageList.size()?(limit-nongfuchanpinList.size()):pageList.size();
                for(NongfuchanpinEntity o1 : pageList) {
                    boolean addFlag = true;
                    for(NongfuchanpinEntity o2 : nongfuchanpinList) {
                        if(o1.getId().intValue()==o2.getId().intValue()) {
                            addFlag = false;
                            break;
                        }
                    }
                    if(addFlag) {
                        nongfuchanpinList.add(o1);
                        if(--toAddNum==0) break;
                    }   
                }
        } else if(nongfuchanpinList.size()>limit) {
            nongfuchanpinList = nongfuchanpinList.subList(0, limit);
        }
        //将新集合放入分页组件中并返回结果
        page.setList(nongfuchanpinList);
        return R.ok().put("data", page);
    }






}
