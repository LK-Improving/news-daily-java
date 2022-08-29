package com.news.article.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 会员信息
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:36
 */
@Data
@TableName("member")
public class MemberEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 会员id
	 */
	@TableId
	private Long memberId;
	/**
	 * 会员名
	 */
	private String username;
	/**
	 * 密码
	 */
	private String password;
	/**
	 * 昵称
	 */
	private String nickname;
	/**
	 * 手机号码
	 */
	private String mobile;
	/**
	 * 头像
	 */
	private String portrait;
	/**
	 * 性别
	 */
	private Integer gender;
	/**
	 * 生日
	 */
	private Date birth;
	/**
	 * 所在城市
	 */
	private String city;
	/**
	 * 个性签名
	 */
	private String sign;
	/**
	 * 状态
	 */
	private Integer status;
	/**
	 * 注册时间
	 */
	@TableField(fill = FieldFill.INSERT)//创建注解
	private Date createTime;
	/**
	 * 访问令牌
	 */
	private String accessToken;
	/**
	 * 访问令牌的时间
	 */
	private String expiresIn;
	/**
	 * 备注
	 */
	private String remark;

}
