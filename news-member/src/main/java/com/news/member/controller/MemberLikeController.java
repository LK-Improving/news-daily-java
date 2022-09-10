package com.news.member.controller;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.member.entity.MemberCollectionEntity;
import org.apache.commons.lang.StringUtils;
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
     * 判断用户是否点赞该文章
     */
    @RequestMapping("/islike")
    public R isLike(@RequestParam Map<String,Object> params){
        String articleId = (String) params.get("articleId");
        String memberId = (String) params.get("memberId");
        QueryWrapper<MemberLikeEntity> queryWrapper = new QueryWrapper<MemberLikeEntity>()
                .eq(StringUtils.isNotBlank(articleId),"article_id",articleId)
                .eq(StringUtils.isNotBlank(memberId),"member_id",memberId);
        MemberLikeEntity memberLike = memberLikeService.getOne(queryWrapper);
        return R.ok().put("isLike",memberLike != null);
    }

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
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody MemberLikeEntity memberLike){
        QueryWrapper<MemberLikeEntity> queryWrapper = new QueryWrapper<MemberLikeEntity>()
                .eq(memberLike.getArticleId()!= null,"article_id",memberLike.getArticleId())
                .eq(memberLike.getMemberId()!= null,"member_id",memberLike.getMemberId());
        memberLikeService.remove(queryWrapper);
        return R.ok();
    }
    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberLikeEntity memberLike){
        QueryWrapper<MemberLikeEntity> queryWrapper = new QueryWrapper<MemberLikeEntity>()
                .eq(memberLike.getArticleId()!= null,"article_id",memberLike.getArticleId())
                .eq(memberLike.getMemberId()!= null,"member_id",memberLike.getMemberId());
        memberLikeService.remove(queryWrapper);
        memberLike.setCreateTime(new Date());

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
     * 根据ID删除
     */
    @RequestMapping("/deletebyid")
    public R deleteById(@RequestBody Long[] likeIds){
		memberLikeService.removeByIds(Arrays.asList(likeIds));

        return R.ok();
    }

}
