package com.news.article.dao;

import com.news.article.entity.ArticleEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 发布的文章
 * 
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
@Mapper
public interface ArticleDao extends BaseMapper<ArticleEntity> {
	
}
