package com.news.member.entity;

import com.alibaba.nacos.common.utils.Observable;
import com.alibaba.nacos.common.utils.Observer;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 会员通知
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-14 20:02:32
 */
@Data
@TableName("member_notify")
public class MemberNotifyEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 通知id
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
	 * 文章id
	 */
	private Long articleId;
	/**
	 * 状态(0:未读，1:已读)
	 */
	private Integer status;
	/**
	 * 创建时间
	 */
	private Date createTime;
	/**
	 * 主题对象信息
	 */
	@TableField(exist = false)
	private MemberEntity subscribeInfo;
}
