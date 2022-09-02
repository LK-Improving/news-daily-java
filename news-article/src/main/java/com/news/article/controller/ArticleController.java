package com.news.article.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

//import org.apache.shiro.authz.annotation.RequiresPermissions;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.article.entity.ArticleCategoryEntity;
import com.news.article.entity.ArticleCategoryValueEntity;
import com.news.article.entity.ArticleImagesEntity;
import com.news.article.feign.MemberFeignService;
import com.news.article.feign.RenrenFeignService;
import com.news.article.service.ArticleCategoryService;
import com.news.article.service.ArticleCategoryValueService;
import com.news.article.service.ArticleImagesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.news.article.entity.ArticleEntity;
import com.news.article.service.ArticleService;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;



/**
 * 发布的文章
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
@RestController
@RequestMapping("article")
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    @Autowired
    private ArticleCategoryValueService articleCategoryValueService;

    @Autowired
    private ArticleCategoryService articleCategoryService;

    @Autowired
    private MemberFeignService memberFeignService;

    /**
     * 审核列表
     */
    @RequestMapping("/audit/list")
//    @RequiresPermissions("article:article:list")
    public R auditList(@RequestParam Map<String, Object> params){
        params.put("isAudit",0);
        PageUtils page = articleService.queryPage(params);

        page = articleService.setOtherParams(page);

        return R.ok().put("page", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("article:article:list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = articleService.queryPage(params);

        page = articleService.setOtherParams(page);

        return R.ok().put("page", page);
    }

    /**
     * 团表数据
     */
    @RequestMapping("/chart")
//    @RequiresPermissions("article:article:list")
    public R chart(){
        List<ArticleCategoryEntity> categoryEntityList = articleCategoryService.list();
        for (ArticleCategoryEntity category : categoryEntityList){
            QueryWrapper<ArticleCategoryValueEntity> queryWrapper = new QueryWrapper<ArticleCategoryValueEntity>()
                    .eq("cat_id",category.getCatId());
            Integer count = articleCategoryValueService.getBaseMapper().selectCount(queryWrapper);
            category.setCount(count);
        }


        return R.ok().put("category", categoryEntityList);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{articleId}")
//    @RequiresPermissions("article:article:info")
    public R info(@PathVariable("articleId") Long articleId){
		ArticleEntity article = articleService.getById(articleId);
        article = articleService.setMember(article);
        article = articleService.setArticleCategory(article);
        article = articleService.setArticleCoverList(article);

        article.setLikeCount(memberFeignService.likeCountByArticleId(article.getArticleId()));
        article.setCollectionCount(memberFeignService.collectionCountByArticleId(article.getArticleId()));
        article.setCommentCount(memberFeignService.commentCountByArticleId(article.getArticleId()));
        return R.ok().put("article", article);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
//    @RequiresPermissions("article:article:save")
    public R save(@RequestBody ArticleEntity article){
		articleService.save(article);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
//    @RequiresPermissions("article:article:update")
    public R update(@RequestBody ArticleEntity article){
		articleService.updateById(article);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
//    @RequiresPermissions("article:article:delete")
    public R delete(@RequestBody Long[] articleIds){
		articleService.removeByIds(Arrays.asList(articleIds));

        return R.ok();
    }

}
