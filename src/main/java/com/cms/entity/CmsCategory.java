package com.cms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("cms_category")
public class CmsCategory extends BaseEntity {
    
    private Long parentId;
    
    private String name;
    
    private String description;
    
    private Integer sort;
    
    private Integer status;
    
    @TableField(exist = false)
    private List<CmsCategory> children;
}
