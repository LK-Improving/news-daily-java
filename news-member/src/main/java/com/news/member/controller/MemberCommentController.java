package com.news.member.controller;

import java.util.*;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.member.entity.MemberEntity;
import com.news.member.entity.MemberLikeEntity;
import com.news.member.feign.ArticleFeignService;
import com.news.member.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.news.member.entity.MemberCommentEntity;
import com.news.member.service.MemberCommentService;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;



/**
 * 会员评论
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
@RestController
@RequestMapping("member/comment")
public class MemberCommentController {
    @Autowired
    private MemberCommentService memberCommentService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private ArticleFeignService articleFeignService;

    /**
     * 用户评论的文章
     */
    @RequestMapping("/article")
    public R commentArticle(@RequestParam Map<String, Object> params){
        PageUtils page = memberCommentService.queryPage(params);
        String memberId = (String) params.get("memberId");
        if (page.getList().size() > 0){
            for (int i = 0; i < page.getList().size(); i++) {
                MemberCommentEntity memberComment = (MemberCommentEntity) page.getList().get(i);
                Map<String, Object> params2 = new HashMap<>();
                params2.put("articleId", memberComment.getArticleId());
                params2.put("memberId", memberId);
                memberComment.setArticle(articleFeignService.info(params2).get("article"));
            }
        }
        return R.ok().put("page",page);
    }

    /**
     * 根据文章ID获取评论
     */
    @RequestMapping("/list/{articleId}")
    public R commentLIstByArticleId(@PathVariable("articleId") Long articleId){
        QueryWrapper<MemberCommentEntity> queryWrapper = new QueryWrapper<MemberCommentEntity>()
                .eq(articleId != null,"article_id",articleId);
        List<MemberCommentEntity> commentEntityList = memberCommentService.getBaseMapper().selectList(queryWrapper);
        for (MemberCommentEntity memberComment: commentEntityList){
            MemberEntity member = memberService.getById(memberComment.getMemberId());
            memberComment.setMember(member);
        }
        return R.ok().put("commentEntityList",commentEntityList);
    }
    /**
     * 根据文章ID获取评论数量
     */
    @RequestMapping("/count/{articleId}")
    public Integer commentCountByArticleId(@PathVariable("articleId") Long articleId){
        QueryWrapper<MemberCommentEntity> queryWrapper = new QueryWrapper<MemberCommentEntity>()
                .eq(articleId != null,"article_id",articleId);

        return memberCommentService.getBaseMapper().selectCount(queryWrapper);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = memberCommentService.queryPage(params);

        for(MemberCommentEntity memberComment:(List<MemberCommentEntity>)page.getList()){
            MemberEntity member = memberService.getById(memberComment.getMemberId());
            memberComment.setMember(member);
        }
        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{commentId}")
    public R info(@PathVariable("commentId") Long commentId){
		MemberCommentEntity memberComment = memberCommentService.getById(commentId);

        return R.ok().put("memberComment", memberComment);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberCommentEntity memberComment){
        memberComment.setCreateTime(new Date());
		memberCommentService.save(memberComment);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberCommentEntity memberComment){
		memberCommentService.updateById(memberComment);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] commentIds){
		memberCommentService.removeByIds(Arrays.asList(commentIds));

        return R.ok();
    }

}
