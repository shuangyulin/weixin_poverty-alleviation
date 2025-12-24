package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussnongfuchanpinEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussnongfuchanpinVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussnongfuchanpinView;


/**
 * 农副产品评论表
 *
 * @author 
 * @email 
 * @date 2025-03-19 17:41:25
 */
public interface DiscussnongfuchanpinService extends IService<DiscussnongfuchanpinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussnongfuchanpinVO> selectListVO(Wrapper<DiscussnongfuchanpinEntity> wrapper);
   	
   	DiscussnongfuchanpinVO selectVO(@Param("ew") Wrapper<DiscussnongfuchanpinEntity> wrapper);
   	
   	List<DiscussnongfuchanpinView> selectListView(Wrapper<DiscussnongfuchanpinEntity> wrapper);
   	
   	DiscussnongfuchanpinView selectView(@Param("ew") Wrapper<DiscussnongfuchanpinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussnongfuchanpinEntity> wrapper);

   	

}

