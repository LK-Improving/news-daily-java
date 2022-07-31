package com.news.article.service.impl;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.article.dao.ArticleCategoryDao;
import com.news.article.entity.ArticleCategoryEntity;
import com.news.article.service.ArticleCategoryService;


@Service("articleCategoryService")
public class ArticleCategoryServiceImpl extends ServiceImpl<ArticleCategoryDao, ArticleCategoryEntity> implements ArticleCategoryService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        String cat_name = (String) params.get("cat_name");
        IPage<ArticleCategoryEntity> page = this.page(
                new Query<ArticleCategoryEntity>().getPage(params),
                new QueryWrapper<ArticleCategoryEntity>()
                        .like(StringUtils.isNotBlank(cat_name),"cat_name",cat_name)
        );

        return new PageUtils(page);
    }

}