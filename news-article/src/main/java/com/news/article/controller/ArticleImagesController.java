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

import com.news.article.entity.ArticleImagesEntity;
import com.news.article.service.ArticleImagesService;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;



/**
 * 文章封面
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
@RestController
@RequestMapping("article/articleimages")
public class ArticleImagesController {
    @Autowired
    private ArticleImagesService articleImagesService;

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("article:articleimages:list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = articleImagesService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
//    @RequiresPermissions("article:articleimages:info")
    public R info(@PathVariable("id") Long id){
		ArticleImagesEntity articleImages = articleImagesService.getById(id);

        return R.ok().put("articleImages", articleImages);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
//    @RequiresPermissions("article:articleimages:save")
    public R save(@RequestBody ArticleImagesEntity articleImages){
		articleImagesService.save(articleImages);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
//    @RequiresPermissions("article:articleimages:update")
    public R update(@RequestBody ArticleImagesEntity articleImages){
		articleImagesService.updateById(articleImages);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
//    @RequiresPermissions("article:articleimages:delete")
    public R delete(@RequestBody Long[] ids){
		articleImagesService.removeByIds(Arrays.asList(ids));

        return R.ok();
    }

}
