package com.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cms.common.PageQuery;
import com.cms.common.PageResult;
import com.cms.entity.CmsContent;
import com.cms.mapper.CmsContentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class CmsContentService {
    
    @Autowired
    private CmsContentMapper cmsContentMapper;
    
    public PageResult<CmsContent> page(PageQuery query, Long categoryId) {
        Page<CmsContent> page = new Page<>(query.getPageNum(), query.getPageSize());
        LambdaQueryWrapper<CmsContent> wrapper = new LambdaQueryWrapper<>();
        
        if (categoryId != null) {
            wrapper.eq(CmsContent::getCategoryId, categoryId);
        }
        
        if (StringUtils.hasText(query.getKeyword())) {
            wrapper.like(CmsContent::getTitle, query.getKeyword());
        }
        
        wrapper.orderByDesc(CmsContent::getIsTop)
               .orderByDesc(CmsContent::getCreateTime);
        
        page = cmsContentMapper.selectPage(page, wrapper);
        
        return new PageResult<>(page.getRecords(), page.getTotal(), 
                query.getPageNum(), query.getPageSize());
    }
    
    public CmsContent getById(Long id) {
        CmsContent content = cmsContentMapper.selectById(id);
        if (content != null && content.getViewCount() != null) {
            content.setViewCount(content.getViewCount() + 1);
            cmsContentMapper.updateById(content);
        }
        return content;
    }
    
    public void add(CmsContent content) {
        cmsContentMapper.insert(content);
    }
    
    public void update(CmsContent content) {
        cmsContentMapper.updateById(content);
    }
    
    public void delete(Long id) {
        cmsContentMapper.deleteById(id);
    }
}
