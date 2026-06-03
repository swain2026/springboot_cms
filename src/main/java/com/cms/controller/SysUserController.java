package com.cms.controller;

import com.cms.common.PageQuery;
import com.cms.common.PageResult;
import com.cms.common.Result;
import com.cms.entity.SysUser;
import com.cms.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/system/user")
public class SysUserController {
    
    @Autowired
    private SysUserService sysUserService;
    
    @GetMapping("/page")
    public Result<PageResult<SysUser>> page(PageQuery query) {
        return Result.success(sysUserService.page(query));
    }
    
    @GetMapping("/{id}")
    public Result<SysUser> getById(@PathVariable Long id) {
        return Result.success(sysUserService.getById(id));
    }
    
    @PostMapping
    public Result<Void> add(@RequestBody SysUser user) {
        sysUserService.add(user);
        return Result.success();
    }
    
    @PutMapping
    public Result<Void> update(@RequestBody SysUser user) {
        sysUserService.update(user);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sysUserService.delete(id);
        return Result.success();
    }
}
