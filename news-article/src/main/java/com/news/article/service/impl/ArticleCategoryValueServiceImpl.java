package com.news.article.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.article.dao.ArticleCategoryValueDao;
import com.news.article.entity.ArticleCategoryValueEntity;
import com.news.article.service.ArticleCategoryValueService;


@Service("articleCategoryValueService")
public class ArticleCategoryValueServiceImpl extends ServiceImpl<ArticleCategoryValueDao, ArticleCategoryValueEntity> implements ArticleCategoryValueService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<ArticleCategoryValueEntity> page = this.page(
                new Query<ArticleCategoryValueEntity>().getPage(params),
                new QueryWrapper<ArticleCategoryValueEntity>()
        );

        return new PageUtils(page);
    }

}