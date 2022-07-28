package com.news.article.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.article.dao.ArticleImagesDao;
import com.news.article.entity.ArticleImagesEntity;
import com.news.article.service.ArticleImagesService;


@Service("articleImagesService")
public class ArticleImagesServiceImpl extends ServiceImpl<ArticleImagesDao, ArticleImagesEntity> implements ArticleImagesService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<ArticleImagesEntity> page = this.page(
                new Query<ArticleImagesEntity>().getPage(params),
                new QueryWrapper<ArticleImagesEntity>()
        );

        return new PageUtils(page);
    }

}