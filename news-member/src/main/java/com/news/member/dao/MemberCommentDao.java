package com.news.member.dao;

import com.news.member.entity.MemberCommentEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 会员评论
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
@Mapper
public interface MemberCommentDao extends BaseMapper<MemberCommentEntity> {
	
}
