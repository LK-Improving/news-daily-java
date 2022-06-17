package com.news.article.dao;

import com.news.article.entity.ArticleCategoryValueEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文章所属类别
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-06-17 22:14:34
 */
@Mapper
public interface ArticleCategoryValueDao extends BaseMapper<ArticleCategoryValueEntity> {
	
}
