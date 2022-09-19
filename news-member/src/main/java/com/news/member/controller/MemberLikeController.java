package com.news.member.controller;

import java.util.*;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.member.entity.MemberCollectionEntity;
import com.news.member.feign.ArticleFeignService;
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

    @Autowired
    private ArticleFeignService articleFeignService;

    /**
     * 用户点赞的文章
     */
    @RequestMapping("/article")
    public R likeArticle(@RequestParam Map<String, Object> params){
        PageUtils page = memberLikeService.queryPage(params);
        String memberId = (String) params.get("memberId");
        if (page.getList().size() > 0){
            List<Object> list = new ArrayList<>();
            for (int i = 0; i < page.getList().size(); i++) {
                MemberLikeEntity memberLike = (MemberLikeEntity) page.getList().get(i);
                Map<String, Object> params2 = new HashMap<>();
                params2.put("articleId", memberLike.getArticleId());
                params2.put("memberId", memberId);
                list.add(articleFeignService.info(params2).get("article"));
            }
            page.setList(list);
        }
        return R.ok().put("page",page);
    }

    /**
     * 查询是否点赞
     */
    @RequestMapping("/select")
    public Integer isLike(@RequestParam Map<String,Object> params){
        String articleId = (String) params.get("articleId");
        String memberId = (String) params.get("memberId");
        QueryWrapper<MemberLikeEntity> queryWrapper = new QueryWrapper<MemberLikeEntity>()
                .eq(StringUtils.isNotBlank(articleId),"article_id",articleId)
                .eq(StringUtils.isNotBlank(memberId),"member_id",memberId);
        return memberLikeService.count(queryWrapper);
    }

    /**
     * 根据文章ID获取点赞数量
     */
    @RequestMapping("/count/{articleId}")
    public Integer likeCountByArticleId(@PathVariable("articleId") Long articleId){
        QueryWrapper<MemberLikeEntity> queryWrapper = new QueryWrapper<MemberLikeEntity>()
                .eq(articleId != null,"article_id",articleId);

        return memberLikeService.count(queryWrapper);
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
