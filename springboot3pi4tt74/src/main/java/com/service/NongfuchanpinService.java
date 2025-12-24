package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.NongfuchanpinEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.NongfuchanpinVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.NongfuchanpinView;


/**
 * 农副产品
 *
 * @author 
 * @email 
 * @date 2025-03-19 17:41:24
 */
public interface NongfuchanpinService extends IService<NongfuchanpinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<NongfuchanpinVO> selectListVO(Wrapper<NongfuchanpinEntity> wrapper);
   	
   	NongfuchanpinVO selectVO(@Param("ew") Wrapper<NongfuchanpinEntity> wrapper);
   	
   	List<NongfuchanpinView> selectListView(Wrapper<NongfuchanpinEntity> wrapper);
   	
   	NongfuchanpinView selectView(@Param("ew") Wrapper<NongfuchanpinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<NongfuchanpinEntity> wrapper);

   	

}

