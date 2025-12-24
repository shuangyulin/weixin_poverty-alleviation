package com.dao;

import com.entity.NongfuchanpinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.NongfuchanpinVO;
import com.entity.view.NongfuchanpinView;


/**
 * 农副产品
 * 
 * @author 
 * @email 
 * @date 2025-03-19 17:41:24
 */
public interface NongfuchanpinDao extends BaseMapper<NongfuchanpinEntity> {
	
	List<NongfuchanpinVO> selectListVO(@Param("ew") Wrapper<NongfuchanpinEntity> wrapper);
	
	NongfuchanpinVO selectVO(@Param("ew") Wrapper<NongfuchanpinEntity> wrapper);
	
	List<NongfuchanpinView> selectListView(@Param("ew") Wrapper<NongfuchanpinEntity> wrapper);

	List<NongfuchanpinView> selectListView(Pagination page,@Param("ew") Wrapper<NongfuchanpinEntity> wrapper);

	
	NongfuchanpinView selectView(@Param("ew") Wrapper<NongfuchanpinEntity> wrapper);
	

}
