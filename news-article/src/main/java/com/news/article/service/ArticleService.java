package com.news.article.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.article.entity.ArticleEntity;

import java.util.Map;

/**
 * 发布的文章
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-06-17 22:14:34
 */
public interface ArticleService extends IService<ArticleEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

