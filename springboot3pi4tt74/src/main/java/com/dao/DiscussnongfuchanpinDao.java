package com.dao;

import com.entity.DiscussnongfuchanpinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussnongfuchanpinVO;
import com.entity.view.DiscussnongfuchanpinView;


/**
 * 农副产品评论表
 * 
 * @author 
 * @email 
 * @date 2025-03-19 17:41:25
 */
public interface DiscussnongfuchanpinDao extends BaseMapper<DiscussnongfuchanpinEntity> {
	
	List<DiscussnongfuchanpinVO> selectListVO(@Param("ew") Wrapper<DiscussnongfuchanpinEntity> wrapper);
	
	DiscussnongfuchanpinVO selectVO(@Param("ew") Wrapper<DiscussnongfuchanpinEntity> wrapper);
	
	List<DiscussnongfuchanpinView> selectListView(@Param("ew") Wrapper<DiscussnongfuchanpinEntity> wrapper);

	List<DiscussnongfuchanpinView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussnongfuchanpinEntity> wrapper);

	
	DiscussnongfuchanpinView selectView(@Param("ew") Wrapper<DiscussnongfuchanpinEntity> wrapper);
	

}
