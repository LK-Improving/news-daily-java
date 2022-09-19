package com.news.article.controller;

import java.text.ParseException;
import java.util.*;

//import org.apache.shiro.authz.annotation.RequiresPermissions;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.article.entity.*;
import com.news.article.feign.MemberFeignService;
import com.news.article.service.ArticleCategoryService;
import com.news.article.service.ArticleCategoryValueService;
import com.news.article.service.ArticleImagesService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
    private MemberFeignService memberFeignService;

    /**
     * 热搜榜
     */
    @RequestMapping("/hot")
    public R hot(@RequestParam Map<String, Object> params) {
        PageUtils page = articleService.queryHotPage(params);
        if (page.getList().size() > 0){
            for (int i = 0; i < page.getList().size(); i++) {
                ArticleEntity article = (ArticleEntity) page.getList().get(i);
                articleService.setOtherParams(article, null);
            }
        }
        return R.ok().put("page", page);
    }

    /**
     * 关键字搜索
     */
    @RequestMapping("/search")
    public R search(@RequestParam Map<String,Object> params) {
        String key = (String) params.get("key");
        if (StringUtils.isNotBlank(key)){
            QueryWrapper<ArticleEntity> queryWrapper = new QueryWrapper<ArticleEntity>()
                    .like(StringUtils.isNotBlank(key), "title", key)
                    .last("limit 10");
            List<ArticleEntity> articleList = articleService.getBaseMapper().selectList(queryWrapper);
            List<Map<String, Object>> searchList = new ArrayList<>();
            if (articleList != null) {
                for (ArticleEntity article : articleList) {
                    Map<String, Object> objectMap = new HashMap<>();
                    objectMap.put("articleId", article.getArticleId());
                    objectMap.put("title", article.getTitle());
                    searchList.add(objectMap);
                }
            }
            return R.ok().put("searchList", searchList);
        }
        return R.error("参数为空或无效");
    }

    /**
     * 审核列表
     */
    @RequestMapping("/audit/list")
//    @RequiresPermissions("article:article:list")
    public R auditList(@RequestParam Map<String, Object> params) {
        params.put("isAudit", 0);
        PageUtils page = articleService.queryPage(params);
        if (page.getList().size() > 0){
            for (int i = 0; i < page.getList().size(); i++) {
                ArticleEntity article = (ArticleEntity) page.getList().get(i);
                articleService.setOtherParams(article, null);
            }
        }
        return R.ok().put("page", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("article:article:list")
    public R list(@RequestParam Map<String, Object> params) {
        params.put("isAudit", 1);
        PageUtils page = articleService.queryPage(params);
        String memberId = (String) params.get("memberId");
        if (page.getList().size() > 0){
            for (int i = 0; i < page.getList().size(); i++) {
                ArticleEntity article = (ArticleEntity) page.getList().get(i);
                articleService.setOtherParams(article, memberId);
            }
        }

        return R.ok().put("page", page);
    }

    /**
     * 团表数据
     */
    @RequestMapping("/chart")
//    @RequiresPermissions("article:article:list")
    public R chart() {
        List<ArticleCategoryEntity> categoryEntityList = articleCategoryService.list();
        for (ArticleCategoryEntity category : categoryEntityList) {
            QueryWrapper<ArticleCategoryValueEntity> queryWrapper = new QueryWrapper<ArticleCategoryValueEntity>()
                    .eq("cat_id", category.getCatId());
            Integer count = articleCategoryValueService.getBaseMapper().selectCount(queryWrapper);
            category.setCount(count);
        }


        return R.ok().put("category", categoryEntityList);
    }

    /**
     * 信息
     */
    @RequestMapping("/info")
    public R info(@RequestParam Map<String, Object> params) {
        String articleId = (String) params.get("articleId");
        String memberId =(String) params.get("memberId");
        ArticleEntity article = articleService.getById(articleId);

        articleService.setOtherParams(article, memberId);
        return R.ok().put("article", article);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
//    @RequiresPermissions("article:article:save")
    public R save(@RequestBody ArticleEntity article)  {
        article.setReadCount(0L);
        article.setIsAudit(0);
        article.setCreateTime(new Date());
        if (articleService.save(article)){
            List<ArticleCategoryValueEntity> valueEntityList = new ArrayList<>();
            for (Map<String,Object> map:article.getCategoryList()){
                ArticleCategoryValueEntity value = new ArticleCategoryValueEntity();
                value.setArticleId(article.getArticleId());
                value.setCatId((Integer) map.get("catId"));
                value.setCreateTime(new Date());
                valueEntityList.add(value);
            }
            List<ArticleImagesEntity> imagesEntityList = new ArrayList<>();
            for (ArticleImagesEntity articleImages:article.getCoverList()){
                articleImages.setArticleId(article.getArticleId());
                articleImages.setDefaultImg(0);
                articleImages.setImgSort(0);
                imagesEntityList.add(articleImages);
            }
            // 添加文章分类
            articleCategoryValueService.saveBatch(valueEntityList);
            // 添加文章封面
            articleImagesService.saveBatch(imagesEntityList);
            Map<String,Object> params = new HashMap<>();
            params.put("subscribeId",article.getAuthorId());
            // 获取所有粉丝
            R r = memberFeignService.subscribeAll(params);
            if (r != null){
                List<Map<String,Object>> list = (List<Map<String, Object>>) r.get("list");
                for (Map<String,Object> map:list){
                    MemberSubscribeEntity subscribe= new MemberSubscribeEntity();
                    subscribe.setMemberId(Long.valueOf((String) map.get("memberId")));
                    subscribe.setSubscribeId(Long.valueOf((String) map.get("subscribeId")));
                    // 添加观察者
                    article.addObserver(subscribe);
                }
                // 发布
                article.publish(memberFeignService);
            }
            return R.ok().put("article",article);
        }

        return R.error();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
//    @RequiresPermissions("article:article:update")
    public R update(@RequestBody ArticleEntity article) {
        articleService.updateById(article);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
//    @RequiresPermissions("article:article:delete")
    public R delete(@RequestBody Long[] articleIds) {
        articleService.removeByIds(Arrays.asList(articleIds));
        articleImagesService.removeByIds(Arrays.asList(articleIds));
        articleCategoryValueService.removeByIds(Arrays.asList(articleIds));
        return R.ok();
    }

}
