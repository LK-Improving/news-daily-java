package com.news.article.service.impl;

import com.news.article.entity.*;
import com.news.article.feign.MemberFeignService;
import com.news.article.service.ArticleCategoryService;
import com.news.article.service.ArticleCategoryValueService;
import com.news.article.service.ArticleImagesService;
import com.news.article.entity.MemberEntity;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.article.dao.ArticleDao;
import com.news.article.service.ArticleService;


@Service("articleService")
public class ArticleServiceImpl extends ServiceImpl<ArticleDao, ArticleEntity> implements ArticleService {

    @Autowired
    private ArticleCategoryValueService articleCategoryValueService;

    @Autowired
    private ArticleCategoryService articleCategoryService;

    @Autowired
    private ArticleImagesService articleImagesService;

    @Autowired
    private MemberFeignService memberFeignService;

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        String title = (String) params.get("title");
        String catId = (String) params.get("catId");
        Integer isAudit = (Integer) params.get("isAudit");
        String sql = "SELECT article_id FROM article_category a_c,article_category_value a_v WHERE A_v.cat_id = " + catId;
        IPage<ArticleEntity> page = this.page(
                new Query<ArticleEntity>().getPage(params),
                new QueryWrapper<ArticleEntity>()
                        .like(StringUtils.isNotBlank(title), "title", title)
                        .eq(isAudit != null, "is_audit", isAudit)
                        .inSql(StringUtils.isNotBlank(catId) && !catId.equals("0"), "article_id", sql)
        );

        return new PageUtils(page);
    }

    @Override
    public PageUtils queryHotPage(Map<String, Object> params) {
        IPage<ArticleEntity> page = this.page(
                new Query<ArticleEntity>().getPage(params),
                new QueryWrapper<ArticleEntity>()
                        .orderByDesc("read_count")
        );

        return new PageUtils(page);
    }

    // 添加参数
    @Override
    public ArticleEntity setOtherParams(ArticleEntity article, String memberId) {
        // 文章分类
        article = setArticleCategory(article);
        // 文章封面
        article = setArticleCoverList(article);
        // 会员信息
        article = setMember(article);
        Map<String, Object> params = new HashMap<>();
        if(StringUtils.isNotBlank(memberId)){
            params.put("subscribeId", article.getMember().getMemberId());
            params.put("memberId", memberId);
            params.put("articleId", article.getArticleId());
            // 是否点赞
            article.setIsLike(memberFeignService.isLike(params));
            // 是否收藏
            article.setIsCollection(memberFeignService.isCollection(params));
            // 是否关注
            article.setIsSubscribe(memberFeignService.isSubscribe(params));
        }
        // 点赞数量
        article.setLikeCount(memberFeignService.likeCountByArticleId(article.getArticleId()));
        // 收藏数量
        article.setCollectionCount(memberFeignService.collectionCountByArticleId(article.getArticleId()));
        // 评论数量
        article.setCommentCount(memberFeignService.commentCountByArticleId(article.getArticleId()));
        return article;
    }

    // 设置文章分类
    @Override
    public ArticleEntity setArticleCategory(ArticleEntity article) {
        ArticleCategoryValueEntity articleCategoryValue = new ArticleCategoryValueEntity();
        articleCategoryValue.setArticleId(article.getArticleId());
        QueryWrapper<ArticleCategoryValueEntity> valueEntityQueryWrapper = new QueryWrapper<ArticleCategoryValueEntity>()
                .eq("article_id", article.getArticleId());
        List<ArticleCategoryValueEntity> valueEntityList = articleCategoryValueService.list(valueEntityQueryWrapper);
        List<Map<String, Object>> categoryList = new ArrayList<>();
        for (ArticleCategoryValueEntity value : valueEntityList) {
            QueryWrapper<ArticleCategoryEntity> categoryEntityQueryWrapper = new QueryWrapper<ArticleCategoryEntity>()
                    .eq("cat_id", value.getCatId())
                    .eq("show_status", 1);
            ArticleCategoryEntity category = articleCategoryService.getOne(categoryEntityQueryWrapper);
            Map<String, Object> map = new HashMap<>();
            map.put("catId", category.getCatId());
            map.put("catName", category.getCatName());
            categoryList.add(map);
        }
        article.setCategoryList(categoryList);
        return article;
    }

    // 设置文章封面
    @Override
    public ArticleEntity setArticleCoverList(ArticleEntity article) {
        QueryWrapper<ArticleImagesEntity> imagesEntityQueryWrapper = new QueryWrapper<ArticleImagesEntity>()
                .eq("article_id", article.getArticleId());
        List<ArticleImagesEntity> imagesEntityList = articleImagesService.list(imagesEntityQueryWrapper);
        article.setCoverList(imagesEntityList);
        return article;
    }

    // 设置会员信息
    @Override
    public ArticleEntity setMember(ArticleEntity article) {
        MemberEntity member = memberFeignService.info(article.getAuthorId());
        article.setMember(member);
        return article;
    }
}