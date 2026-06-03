package com.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cms.entity.SysMenu;
import com.cms.mapper.SysMenuMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SysMenuService {
    
    @Autowired
    private SysMenuMapper sysMenuMapper;
    
    public List<SysMenu> tree() {
        List<SysMenu> all = sysMenuMapper.selectList(
            new LambdaQueryWrapper<SysMenu>().orderByAsc(SysMenu::getSort)
        );
        return buildTree(all, 0L);
    }
    
    public List<SysMenu> getUserMenus(Long userId) {
        List<SysMenu> all = sysMenuMapper.selectMenusByUserId(userId);
        return buildTree(all, 0L);
    }
    
    private List<SysMenu> buildTree(List<SysMenu> all, Long parentId) {
        List<SysMenu> children = all.stream()
            .filter(menu -> menu.getParentId().equals(parentId))
            .collect(Collectors.toList());
        
        if (children.isEmpty()) {
            return new ArrayList<>();
        }
        
        for (SysMenu menu : children) {
            menu.setChildren(buildTree(all, menu.getId()));
        }
        
        return children;
    }
    
    public void add(SysMenu menu) {
        sysMenuMapper.insert(menu);
    }
    
    public void update(SysMenu menu) {
        sysMenuMapper.updateById(menu);
    }
    
    public void delete(Long id) {
        sysMenuMapper.deleteById(id);
    }
}
