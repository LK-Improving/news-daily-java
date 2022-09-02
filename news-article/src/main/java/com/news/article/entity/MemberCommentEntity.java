package com.news.article.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 会员评论
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
@Data
@TableName("member_comment")
public class MemberCommentEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 评论id
	 */
	@TableId
	private Long commentId;
	/**
	 * 文章id
	 */
	private Long articleId;
	/**
	 * 会员id
	 */
	private Long memberId;
	/**
	 * 评论时间
	 */
	private Date createTime;
	/**
	 * 评论内容
	 */
	private String content;

}
