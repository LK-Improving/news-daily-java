package com.news.member.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 会员订阅
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-17 09:58:19
 */
@Data
@TableName("member_subscribe")
public class MemberSubscribeEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 关注d
	 */
	@TableId
	private Long id;
	/**
	 * 订阅id
	 */
	private Long subscribeId;
	/**
	 * 会员id
	 */
	private Long memberId;
	/**
	 * 创建时间
	 */
	private Date createTime;

}
