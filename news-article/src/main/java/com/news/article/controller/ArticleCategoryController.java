package com.news.article.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

//import org.apache.shiro.authz.annotation.RequiresPermissions;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.news.article.entity.ArticleCategoryEntity;
import com.news.article.service.ArticleCategoryService;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;



/**
 * 文章类别
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-07-27 17:32:20
 */
@RestController
@RequestMapping("article/category")
public class ArticleCategoryController {
    @Autowired
    private ArticleCategoryService articleCategoryService;

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("article:articlecategory:list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = articleCategoryService.queryPage(params);

        return R.ok().put("page", page);
    }

    /**
     * 查询所有分类
     */
    @RequestMapping("/select")
//    @RequiresPermissions("article:articlecategory:list")
    public R select(){
        QueryWrapper<ArticleCategoryEntity> queryWrapper = new QueryWrapper<ArticleCategoryEntity>()
                .eq("show_status",1);
        List<ArticleCategoryEntity> categoryEntityList = articleCategoryService.getBaseMapper().selectList(null);

        return R.ok().put("categoryList", categoryEntityList);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{catId}")
//    @RequiresPermissions("article:articlecategory:info")
    public R info(@PathVariable("catId") Integer catId){
		ArticleCategoryEntity articleCategory = articleCategoryService.getById(catId);

        return R.ok().put("articleCategory", articleCategory);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
//    @RequiresPermissions("article:articlecategory:save")
    public R save(@RequestBody ArticleCategoryEntity articleCategory){
		articleCategoryService.save(articleCategory);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
//    @RequiresPermissions("article:articlecategory:update")
    public R update(@RequestBody ArticleCategoryEntity articleCategory){
		articleCategoryService.updateById(articleCategory);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
//    @RequiresPermissions("article:articlecategory:delete")
    public R delete(@RequestBody Integer[] catIds){
		articleCategoryService.removeByIds(Arrays.asList(catIds));

        return R.ok();
    }

}
