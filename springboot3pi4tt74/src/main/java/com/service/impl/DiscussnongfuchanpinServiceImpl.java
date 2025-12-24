package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DiscussnongfuchanpinDao;
import com.entity.DiscussnongfuchanpinEntity;
import com.service.DiscussnongfuchanpinService;
import com.entity.vo.DiscussnongfuchanpinVO;
import com.entity.view.DiscussnongfuchanpinView;

@Service("discussnongfuchanpinService")
public class DiscussnongfuchanpinServiceImpl extends ServiceImpl<DiscussnongfuchanpinDao, DiscussnongfuchanpinEntity> implements DiscussnongfuchanpinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussnongfuchanpinEntity> page = this.selectPage(
                new Query<DiscussnongfuchanpinEntity>(params).getPage(),
                new EntityWrapper<DiscussnongfuchanpinEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussnongfuchanpinEntity> wrapper) {
		  Page<DiscussnongfuchanpinView> page =new Query<DiscussnongfuchanpinView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussnongfuchanpinVO> selectListVO(Wrapper<DiscussnongfuchanpinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussnongfuchanpinVO selectVO(Wrapper<DiscussnongfuchanpinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussnongfuchanpinView> selectListView(Wrapper<DiscussnongfuchanpinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussnongfuchanpinView selectView(Wrapper<DiscussnongfuchanpinEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
