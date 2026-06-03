package com.cms.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cms.common.PageQuery;
import com.cms.common.PageResult;
import com.cms.entity.SysUser;
import com.cms.mapper.SysRoleMapper;
import com.cms.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class SysUserService {
    
    @Autowired
    private SysUserMapper sysUserMapper;
    
    @Autowired
    private SysRoleMapper sysRoleMapper;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public PageResult<SysUser> page(PageQuery query) {
        Page<SysUser> page = new Page<>(query.getPageNum(), query.getPageSize());
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(query.getKeyword())) {
            wrapper.like(SysUser::getUsername, query.getKeyword())
                   .or().like(SysUser::getNickname, query.getKeyword());
        }
        
        page = sysUserMapper.selectPage(page, wrapper);
        
        return new PageResult<>(page.getRecords(), page.getTotal(), 
                query.getPageNum(), query.getPageSize());
    }
    
    public SysUser getById(Long id) {
        SysUser user = sysUserMapper.selectById(id);
        if (user != null) {
            user.setRoles(sysRoleMapper.selectRolesByUserId(id));
            user.setRoleCodes(sysUserMapper.selectRoleCodesByUserId(id));
            user.setPermissions(sysUserMapper.selectPermissionsByUserId(id));
            user.setPassword(null);
        }
        return user;
    }
    
    public void add(SysUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        sysUserMapper.insert(user);
    }
    
    public void update(SysUser user) {
        if (StringUtils.hasText(user.getPassword())) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        sysUserMapper.updateById(user);
    }
    
    public void delete(Long id) {
        sysUserMapper.deleteById(id);
    }
}
