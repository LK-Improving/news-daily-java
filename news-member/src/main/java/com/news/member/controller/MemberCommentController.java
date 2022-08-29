package com.news.member.controller;

import java.util.Arrays;
import java.util.Map;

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

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = memberCommentService.queryPage(params);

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
