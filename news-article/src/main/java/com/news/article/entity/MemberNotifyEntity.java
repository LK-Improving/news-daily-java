package com.news.article.entity;

import com.alibaba.nacos.common.utils.Observable;
import com.alibaba.nacos.common.utils.Observer;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 会员通知
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-14 20:02:32
 */
@Data
@TableName("member_notify")
public class MemberNotifyEntity implements Serializable, Observer {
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

	@Override
	public void update(Observable observable, Object o) {
		System.out.println( "发布新文章了:文章ID为" + o);
	}
}
