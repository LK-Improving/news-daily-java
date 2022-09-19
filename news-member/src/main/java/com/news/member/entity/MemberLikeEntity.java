package com.news.member.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

import lombok.Data;

/**
 * 会员点赞
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
@Data
@TableName("member_like")
public class MemberLikeEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 点赞id
	 */
	@TableId
	private Long likeId;
	/**
	 * 文章id
	 */
	private Long articleId;
	/**
	 * 会员id
	 */
	private Long memberId;
	/**
	 * 点赞时间
	 */
	private Date createTime;
}
