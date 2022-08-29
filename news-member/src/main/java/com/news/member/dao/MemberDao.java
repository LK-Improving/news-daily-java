package com.news.member.dao;

import com.news.member.entity.MemberEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 会员信息
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:36
 */
@Mapper
public interface MemberDao extends BaseMapper<MemberEntity> {
	
}
