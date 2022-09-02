package com.news.member.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.member.entity.MemberCollectionEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.news.member.entity.MemberLikeEntity;
import com.news.member.service.MemberLikeService;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;



/**
 * 会员点赞
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
@RestController
@RequestMapping("member/like")
public class MemberLikeController {
    @Autowired
    private MemberLikeService memberLikeService;

    /**
     * 根据文章ID获取点赞数量
     */
    @RequestMapping("/count/{articleId}")
    public Integer likeCountByArticleId(@PathVariable("articleId") Long articleId){
        QueryWrapper<MemberLikeEntity> queryWrapper = new QueryWrapper<MemberLikeEntity>()
                .eq(articleId != null,"article_id",articleId);

        return memberLikeService.getBaseMapper().selectCount(queryWrapper);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = memberLikeService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{likeId}")
    public R info(@PathVariable("likeId") Long likeId){
		MemberLikeEntity memberLike = memberLikeService.getById(likeId);

        return R.ok().put("memberLike", memberLike);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberLikeEntity memberLike){
		memberLikeService.save(memberLike);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberLikeEntity memberLike){
		memberLikeService.updateById(memberLike);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] likeIds){
		memberLikeService.removeByIds(Arrays.asList(likeIds));

        return R.ok();
    }

}
