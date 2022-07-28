package com.news.article.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.article.entity.ArticleCategoryValueEntity;

import java.util.Map;

/**
 * 文章所属类别
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
public interface ArticleCategoryValueService extends IService<ArticleCategoryValueEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

