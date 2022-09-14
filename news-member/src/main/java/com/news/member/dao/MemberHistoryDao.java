package com.news.member.dao;

import com.news.member.entity.MemberHistoryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 会员历史记录
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-12 16:08:47
 */
@Mapper
public interface MemberHistoryDao extends BaseMapper<MemberHistoryEntity> {
	
}
