package com.news.article.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

//import org.apache.shiro.authz.annotation.RequiresPermissions;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.article.entity.ArticleCategoryEntity;
import com.news.article.entity.ArticleCategoryValueEntity;
import com.news.article.entity.ArticleImagesEntity;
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
    private ArticleImagesService articleImagesService;

    @Autowired
    private RenrenFeignService renrenFeignService;

    @RequestMapping("/test")
    public R test(){
        R r = renrenFeignService.info();
        return r;
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("article:article:list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = articleService.queryPage(params);
        for (int i = 0; i < page.getList().size(); i++) {
            ArticleEntity article = (ArticleEntity) page.getList().get(i);
            ArticleCategoryValueEntity articleCategoryValue = new ArticleCategoryValueEntity();
            articleCategoryValue.setArticleId(article.getArticleId());
            QueryWrapper<ArticleCategoryValueEntity> valueEntityQueryWrapper = new QueryWrapper<ArticleCategoryValueEntity>()
                    .eq("article_id",article.getArticleId());
            ArticleCategoryValueEntity articleCategoryValueEntity = articleCategoryValueService.getOne(valueEntityQueryWrapper);
            ArticleCategoryEntity category = new ArticleCategoryEntity();
            QueryWrapper<ArticleCategoryEntity> categoryEntityQueryWrapper = new QueryWrapper<ArticleCategoryEntity>()
                    .eq("cat_id",articleCategoryValueEntity.getCatId())
                    .eq("show_status",1);
            ArticleCategoryEntity articleCategoryEntity = articleCategoryService.getOne(categoryEntityQueryWrapper);
            article.setCatName(articleCategoryEntity.getCatName());
            ArticleImagesEntity imagesEntity = new ArticleImagesEntity();
            QueryWrapper<ArticleImagesEntity> imagesEntityQueryWrapper = new QueryWrapper<ArticleImagesEntity>()
                    .eq("article_id",article.getArticleId());
            List<ArticleImagesEntity> imagesEntityList = articleImagesService.list(imagesEntityQueryWrapper);
            article.setCoverList(imagesEntityList);

        }
        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{articleId}")
//    @RequiresPermissions("article:article:info")
    public R info(@PathVariable("articleId") Long articleId){
		ArticleEntity article = articleService.getById(articleId);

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
