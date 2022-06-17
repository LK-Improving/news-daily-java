package com.news.article.controller;

import java.util.Arrays;
import java.util.Map;

//import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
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
 * @date 2022-06-17 22:14:34
 */
@RestController
//@RequestMapping("article/article")
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("article:article:list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = articleService.queryPage(params);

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
