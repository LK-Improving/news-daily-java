package com.news.article.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 文章类别
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
@Data
@TableName("article_category")
public class ArticleCategoryEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 分类id
	 */
	@TableId
	private Integer catId;
	/**
	 * 分类名称
	 */
	private String catName;
	/**
	 * 显示状态[0-不显示,1显示]
	 */
	private Integer showStatus;
	/**
	 * 创建时间
	 */
	private Date createTime;
	/**
	 * 修改时间
	 */
	private Date modifyTime;

	/**
	 * 数量
	 */
	@TableField(exist = false)
	private Integer count;

}
