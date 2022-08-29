package com.news.member.dao;

import com.news.member.entity.MemberLikeEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 会员点赞
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
@Mapper
public interface MemberLikeDao extends BaseMapper<MemberLikeEntity> {
	
}
