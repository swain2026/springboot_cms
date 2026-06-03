package com.cms.controller;

import com.cms.common.PageQuery;
import com.cms.common.PageResult;
import com.cms.common.Result;
import com.cms.entity.CmsContent;
import com.cms.service.CmsContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/content")
public class CmsContentController {
    
    @Autowired
    private CmsContentService cmsContentService;
    
    @GetMapping("/page")
    public Result<PageResult<CmsContent>> page(PageQuery query, 
                                               @RequestParam(required = false) Long categoryId) {
        return Result.success(cmsContentService.page(query, categoryId));
    }
    
    @GetMapping("/{id}")
    public Result<CmsContent> getById(@PathVariable Long id) {
        return Result.success(cmsContentService.getById(id));
    }
    
    @PostMapping
    public Result<Void> add(@RequestBody CmsContent content) {
        cmsContentService.add(content);
        return Result.success();
    }
    
    @PutMapping
    public Result<Void> update(@RequestBody CmsContent content) {
        cmsContentService.update(content);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        cmsContentService.delete(id);
        return Result.success();
    }
}
