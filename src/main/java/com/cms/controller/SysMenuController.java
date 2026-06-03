package com.cms.controller;

import com.cms.common.Result;
import com.cms.entity.SysMenu;
import com.cms.service.SysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/system/menu")
public class SysMenuController {
    
    @Autowired
    private SysMenuService sysMenuService;
    
    @GetMapping("/tree")
    public Result<List<SysMenu>> tree() {
        return Result.success(sysMenuService.tree());
    }
    
    @PostMapping
    public Result<Void> add(@RequestBody SysMenu menu) {
        sysMenuService.add(menu);
        return Result.success();
    }
    
    @PutMapping
    public Result<Void> update(@RequestBody SysMenu menu) {
        sysMenuService.update(menu);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sysMenuService.delete(id);
        return Result.success();
    }
}
