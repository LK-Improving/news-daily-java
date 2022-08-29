package com.news.article.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.article.entity.ArticleCategoryEntity;

import java.util.List;
import java.util.Map;

/**
 * 文章类别
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
public interface ArticleCategoryService extends IService<ArticleCategoryEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<Map<String,Object>> selectAll();
}

