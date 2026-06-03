package com.cms.controller;

import com.cms.common.PageQuery;
import com.cms.common.PageResult;
import com.cms.common.Result;
import com.cms.entity.SysRole;
import com.cms.service.SysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/system/role")
public class SysRoleController {
    
    @Autowired
    private SysRoleService sysRoleService;
    
    @GetMapping("/page")
    public Result<PageResult<SysRole>> page(PageQuery query) {
        return Result.success(sysRoleService.page(query));
    }
    
    @GetMapping("/list")
    public Result<List<SysRole>> list() {
        return Result.success(sysRoleService.list());
    }
    
    @GetMapping("/{id}")
    public Result<SysRole> getById(@PathVariable Long id) {
        return Result.success(sysRoleService.getById(id));
    }
    
    @PostMapping
    public Result<Void> add(@RequestBody SysRole role) {
        sysRoleService.add(role);
        return Result.success();
    }
    
    @PutMapping
    public Result<Void> update(@RequestBody SysRole role) {
        sysRoleService.update(role);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sysRoleService.delete(id);
        return Result.success();
    }
}
