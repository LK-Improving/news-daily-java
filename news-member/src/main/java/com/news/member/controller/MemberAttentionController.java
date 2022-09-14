package com.news.member.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.common.utils.Query;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.news.member.entity.MemberAttentionEntity;
import com.news.member.service.MemberAttentionService;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;


/**
 * 会员关注
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-12 16:08:47
 */
@RestController
@RequestMapping("member/attention")
public class MemberAttentionController {
    @Autowired
    private MemberAttentionService memberAttentionService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params) {
        PageUtils page = memberAttentionService.queryPage(params);

        return R.ok().put("page", page);
    }

    /**
     * 查询所有关注/粉丝
     */
    @RequestMapping("/all")
    public R attentionAll(@RequestParam Map<String, Object> params) {
        String memberId = (String) params.get("memberId");
        String attentionId = (String) params.get("attentionId");
        QueryWrapper<MemberAttentionEntity> queryWrapper = new QueryWrapper<MemberAttentionEntity>()
                .eq(StringUtils.isNotBlank(memberId), "member_id", memberId)
                .eq(StringUtils.isNotBlank(attentionId), "attention_id", attentionId);
        List<MemberAttentionEntity> list = memberAttentionService.getBaseMapper().selectList(queryWrapper);

        return R.ok().put("list", list);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        MemberAttentionEntity memberAttention = memberAttentionService.getById(id);

        return R.ok().put("memberAttention", memberAttention);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberAttentionEntity memberAttention) {
        memberAttentionService.save(memberAttention);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberAttentionEntity memberAttention) {
        memberAttentionService.updateById(memberAttention);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        memberAttentionService.removeByIds(Arrays.asList(ids));

        return R.ok();
    }

}
