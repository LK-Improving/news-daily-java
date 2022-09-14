package com.news.member.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 会员历史记录
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-12 16:08:47
 */
@Data
@TableName("member_history")
public class MemberHistoryEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 历史记录id
	 */
	@TableId
	private Long historyId;
	/**
	 * 文章id
	 */
	private Long articleId;
	/**
	 * 会员id
	 */
	private Long memberId;
	/**
	 * 创建时间
	 */
	private Date createTime;

}
