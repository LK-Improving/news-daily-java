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

import com.news.article.entity.ArticleCategoryValueEntity;
import com.news.article.service.ArticleCategoryValueService;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;



/**
 * 文章所属类别
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
@RestController
@RequestMapping("article/articlecategoryvalue")
public class ArticleCategoryValueController {
    @Autowired
    private ArticleCategoryValueService articleCategoryValueService;

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("article:articlecategoryvalue:list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = articleCategoryValueService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
//    @RequiresPermissions("article:articlecategoryvalue:info")
    public R info(@PathVariable("id") Long id){
		ArticleCategoryValueEntity articleCategoryValue = articleCategoryValueService.getById(id);

        return R.ok().put("articleCategoryValue", articleCategoryValue);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
//    @RequiresPermissions("article:articlecategoryvalue:save")
    public R save(@RequestBody ArticleCategoryValueEntity articleCategoryValue){
		articleCategoryValueService.save(articleCategoryValue);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
//    @RequiresPermissions("article:articlecategoryvalue:update")
    public R update(@RequestBody ArticleCategoryValueEntity articleCategoryValue){
		articleCategoryValueService.updateById(articleCategoryValue);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
//    @RequiresPermissions("article:articlecategoryvalue:delete")
    public R delete(@RequestBody Long[] ids){
		articleCategoryValueService.removeByIds(Arrays.asList(ids));

        return R.ok();
    }

}
