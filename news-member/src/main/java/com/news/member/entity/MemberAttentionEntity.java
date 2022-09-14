package com.news.member.entity;

import com.alibaba.nacos.common.utils.Observable;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 会员关注
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-12 16:08:47
 */
@Data
@TableName("member_attention")
public class MemberAttentionEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 关注d
	 */
	@TableId
	private Long id;
	/**
	 * 被关注的会员id
	 */
	private Long attentionId;
	/**
	 * 会员id
	 */
	private Long memberId;
	/**
	 * 创建时间
	 */
	private Date createTime;

}
