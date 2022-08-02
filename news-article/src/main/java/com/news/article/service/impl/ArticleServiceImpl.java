package com.news.article.service.impl;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.article.dao.ArticleDao;
import com.news.article.entity.ArticleEntity;
import com.news.article.service.ArticleService;


@Service("articleService")
public class ArticleServiceImpl extends ServiceImpl<ArticleDao, ArticleEntity> implements ArticleService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        String title = (String) params.get("title");
        String catId = (String) params.get("catId");
        String sql = "SELECT article_id FROM article_category a_c,article_category_value a_v WHERE A_v.cat_id = " + catId.toString();
        System.out.println(sql);
        IPage<ArticleEntity> page = this.page(
                new Query<ArticleEntity>().getPage(params),
                new QueryWrapper<ArticleEntity>()
                        .like(StringUtils.isNotBlank(title),"title",title)
                        .inSql(Integer.parseInt(catId) != 0,"article_id",sql)
        );

        return new PageUtils(page);
    }

}