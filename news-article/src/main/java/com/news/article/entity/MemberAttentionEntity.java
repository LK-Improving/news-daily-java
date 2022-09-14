package com.news.article.entity;

import com.alibaba.nacos.common.utils.Observable;
import com.alibaba.nacos.common.utils.Observer;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.news.article.feign.MemberFeignService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.Date;

/**
 * 会员关注
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-12 16:08:47
 */
@Data
@TableName("member_attention")
public class MemberAttentionEntity implements Serializable, Observer {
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

	/**
	 * @title update
	 * @description 更新用户通知
	 * @author LK
	 * @updateTime 2022/9/14 21:54
	 */
	@Override
	public void update(Observable observable, Object o) {
		MemberNotifyEntity memberNotify = new MemberNotifyEntity();
		memberNotify.setMemberId(this.memberId);
		memberNotify.setAttentionId(this.attentionId);
		memberNotify.setArticleId(((ArticleEntity)observable).getArticleId());
		memberNotify.setCreateTime(new Date());
		memberNotify.setStatus(0);
		((MemberFeignService)o).saveNotify(memberNotify);
	}
}
