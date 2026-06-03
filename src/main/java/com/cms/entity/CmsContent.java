package com.cms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("cms_content")
public class CmsContent extends BaseEntity {
    
    private Long categoryId;
    
    private String title;
    
    private String summary;
    
    private String content;
    
    private String coverImage;
    
    private String author;
    
    private Integer viewCount;
    
    private Integer likeCount;
    
    private Integer commentCount;
    
    private Integer isTop;
    
    private Integer isHot;
    
    private Integer status;
    
    private Long createBy;
    
    private Long updateBy;
    
    private LocalDateTime publishTime;
    
    @TableField(exist = false)
    private String categoryName;
}
