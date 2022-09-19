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
 * @date 2022-07-27 17:32:20
 */
public interface ArticleService extends IService<ArticleEntity> {

    PageUtils queryPage(Map<String, Object> params);

    PageUtils queryHotPage(Map<String, Object> params);

    // 添加参数
    ArticleEntity setOtherParams(ArticleEntity article, String memberId);

    ArticleEntity setArticleCategory(ArticleEntity article);

    ArticleEntity setArticleCoverList(ArticleEntity article);

    ArticleEntity setMember(ArticleEntity article);
}

