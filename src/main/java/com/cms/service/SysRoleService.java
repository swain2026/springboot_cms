package com.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cms.common.PageQuery;
import com.cms.common.PageResult;
import com.cms.entity.SysRole;
import com.cms.mapper.SysRoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class SysRoleService {
    
    @Autowired
    private SysRoleMapper sysRoleMapper;
    
    public PageResult<SysRole> page(PageQuery query) {
        Page<SysRole> page = new Page<>(query.getPageNum(), query.getPageSize());
        LambdaQueryWrapper<SysRole> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(query.getKeyword())) {
            wrapper.like(SysRole::getName, query.getKeyword());
        }
        
        page = sysRoleMapper.selectPage(page, wrapper);
        
        return new PageResult<>(page.getRecords(), page.getTotal(), 
                query.getPageNum(), query.getPageSize());
    }
    
    public List<SysRole> list() {
        return sysRoleMapper.selectList(null);
    }
    
    public SysRole getById(Long id) {
        return sysRoleMapper.selectById(id);
    }
    
    public void add(SysRole role) {
        sysRoleMapper.insert(role);
    }
    
    public void update(SysRole role) {
        sysRoleMapper.updateById(role);
    }
    
    public void delete(Long id) {
        sysRoleMapper.deleteById(id);
    }
}
