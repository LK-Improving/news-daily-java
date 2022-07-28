package com.news.article.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 文章所属类别
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
@Data
@TableName("article_category_value")
public class ArticleCategoryValueEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 文章所属类别id
	 */
	@TableId
	private Long id;
	/**
	 * 文章id
	 */
	private String articleId;
	/**
	 * 类别id
	 */
	private Integer catId;
	/**
	 * 创建时间
	 */
	private Date createTime;

}
