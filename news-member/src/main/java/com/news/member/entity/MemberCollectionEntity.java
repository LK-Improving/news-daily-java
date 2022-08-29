package com.news.member.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 会员收藏
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
@Data
@TableName("member_collection")
public class MemberCollectionEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 收藏id
	 */
	@TableId
	private Long collectionId;
	/**
	 * 文章id
	 */
	private Long articleId;
	/**
	 * 会员id
	 */
	private Long memberId;
	/**
	 * 收藏时间时间
	 */
	private Date createTime;

}
