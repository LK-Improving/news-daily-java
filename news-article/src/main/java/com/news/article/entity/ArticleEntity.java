package com.news.article.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 发布的文章
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-06-17 22:14:34
 */
@Data
@TableName("article")
public class ArticleEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 文章ID
	 */
	@TableId
	private Long articleId;
	/**
	 * 标题
	 */
	private String title;
	/**
	 * 作者
	 */
	private Long author;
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
	private Long readNums;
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
	 * 修改时间
	 */
	private Date modifyTime;

}
