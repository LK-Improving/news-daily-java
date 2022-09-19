package com.news.article.entity;

import com.alibaba.nacos.common.utils.Observable;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.news.article.feign.MemberFeignService;
import lombok.Data;



/**
 * 发布的文章
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
@Data
@TableName(value = "article",excludeProperty = {"observerCnt","alreadyAddObserver"})
public class ArticleEntity extends Observable implements Serializable {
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
	private MemberEntity member;

	/**
	 * 封面
	 */
	@TableField(exist = false)
	private List<ArticleImagesEntity> coverList;

	/**
	 * 分类
	 */
	@TableField(exist = false)
	private List<Map<String,Object>> categoryList;
	/**
	 * 是否点赞
	 */
	@TableField(exist = false)
	private Integer isLike;
	/**
	 * 是否收藏
	 */
	@TableField(exist = false)
	private Integer isCollection;
	/**
	 * 是否关注
	 */
	@TableField(exist = false)
	private Integer isSubscribe;
	/**
	 * 点赞数量
	 */
	@TableField(exist = false)
	private Integer likeCount;
	/**
	 * 收藏数量
	 */
	@TableField(exist = false)
	private Integer collectionCount;
	/**
	 * 评论数量
	 */
	@TableField(exist = false)
	private Integer commentCount;

	/**
	 * 评论List
	 */
	@TableField(exist = false)
	private List<MemberCommentEntity> commentList;

	// 发布文章自动通知关注用户
	public void publish(MemberFeignService memberFeignService){
		super.setChanged();
		super.notifyObservers(memberFeignService);
	}
}
