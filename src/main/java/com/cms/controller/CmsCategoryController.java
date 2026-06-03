package com.cms.controller;

import com.cms.common.Result;
import com.cms.entity.CmsCategory;
import com.cms.service.CmsCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/content/category")
public class CmsCategoryController {
    
    @Autowired
    private CmsCategoryService cmsCategoryService;
    
    @GetMapping("/tree")
    public Result<List<CmsCategory>> tree() {
        return Result.success(cmsCategoryService.tree());
    }
    
    @GetMapping("/list")
    public Result<List<CmsCategory>> list() {
        return Result.success(cmsCategoryService.list());
    }
    
    @PostMapping
    public Result<Void> add(@RequestBody CmsCategory category) {
        cmsCategoryService.add(category);
        return Result.success();
    }
    
    @PutMapping
    public Result<Void> update(@RequestBody CmsCategory category) {
        cmsCategoryService.update(category);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        cmsCategoryService.delete(id);
        return Result.success();
    }
}
