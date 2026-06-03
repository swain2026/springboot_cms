package com.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cms.entity.CmsCategory;
import com.cms.mapper.CmsCategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CmsCategoryService {
    
    @Autowired
    private CmsCategoryMapper cmsCategoryMapper;
    
    public List<CmsCategory> tree() {
        List<CmsCategory> all = cmsCategoryMapper.selectList(
            new LambdaQueryWrapper<CmsCategory>().orderByAsc(CmsCategory::getSort)
        );
        return buildTree(all, 0L);
    }
    
    public List<CmsCategory> list() {
        return cmsCategoryMapper.selectList(
            new LambdaQueryWrapper<CmsCategory>().orderByAsc(CmsCategory::getSort)
        );
    }
    
    private List<CmsCategory> buildTree(List<CmsCategory> all, Long parentId) {
        List<CmsCategory> children = all.stream()
            .filter(category -> category.getParentId().equals(parentId))
            .collect(Collectors.toList());
        
        if (children.isEmpty()) {
            return new ArrayList<>();
        }
        
        for (CmsCategory category : children) {
            category.setChildren(buildTree(all, category.getId()));
        }
        
        return children;
    }
    
    public void add(CmsCategory category) {
        cmsCategoryMapper.insert(category);
    }
    
    public void update(CmsCategory category) {
        cmsCategoryMapper.updateById(category);
    }
    
    public void delete(Long id) {
        cmsCategoryMapper.deleteById(id);
    }
}
