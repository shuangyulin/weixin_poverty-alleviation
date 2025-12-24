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


import com.dao.NongfuchanpinDao;
import com.entity.NongfuchanpinEntity;
import com.service.NongfuchanpinService;
import com.entity.vo.NongfuchanpinVO;
import com.entity.view.NongfuchanpinView;

@Service("nongfuchanpinService")
public class NongfuchanpinServiceImpl extends ServiceImpl<NongfuchanpinDao, NongfuchanpinEntity> implements NongfuchanpinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<NongfuchanpinEntity> page = this.selectPage(
                new Query<NongfuchanpinEntity>(params).getPage(),
                new EntityWrapper<NongfuchanpinEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<NongfuchanpinEntity> wrapper) {
		  Page<NongfuchanpinView> page =new Query<NongfuchanpinView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<NongfuchanpinVO> selectListVO(Wrapper<NongfuchanpinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public NongfuchanpinVO selectVO(Wrapper<NongfuchanpinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<NongfuchanpinView> selectListView(Wrapper<NongfuchanpinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public NongfuchanpinView selectView(Wrapper<NongfuchanpinEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
