package com.news.article.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import lombok.Data;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;

/**
 * 发布的文章
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
@Data
@TableName("article")
public class ArticleEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 文章ID
	 */
	@TableId(type = IdType.ASSIGN_ID)
	private Long articleId;
	/**
	 * 标题
	 */
	private String title;
	/**
	 * 作者ID
	 */
	private Long authorId;
	/**
	 * 标签
	 */
	private String tag;
	/**
	 * 文章正文
	 */
	private String content;
	/**
	 * 阅读数量
	 */
	private Long readCount;
	/**
	 * 是否审核，0审核中，1审核通过，2审核不通过
	 */
	private Integer isAudit;
	/**
	 * 审核人
	 */
	private Long userId;
	/**
	 * 创建时间
	 */
	private Date createTime;
	/**
	 * 发布时间
	 */
	private Date publishTime;

	/**
	 * 用户信息
	 */
	@TableField(exist = false)
	private Map<String,Object> user;

	/**
	 * 封面
	 */
	@TableField(exist = false)
	private List<ArticleImagesEntity> coverList;

	/**
	 * 分类名
	 */
	@TableField(exist = false)
	private String catName;
}
