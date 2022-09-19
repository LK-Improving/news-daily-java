package com.news.member.controller;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.member.entity.MemberSubscribeEntity;
import com.news.member.service.MemberSubscribeService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.news.common.utils.PageUtils;
import com.news.common.utils.R;



/**
 * 会员订阅
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-17 09:58:19
 */
@RestController
@RequestMapping("member/subscribe")
public class MemberSubscribeController {

    @Autowired
    private MemberSubscribeService memberSubscribeService;

    /**
     * 查询所有关注/粉丝
     */
    @RequestMapping("/all")
    public R subscribeAll(@RequestParam Map<String, Object> params) {
        String memberId = (String) params.get("memberId");
        String subscribeId = (String) params.get("subscribeId");
        QueryWrapper<MemberSubscribeEntity> queryWrapper = new QueryWrapper<MemberSubscribeEntity>()
                .eq(StringUtils.isNotBlank(memberId), "member_id", memberId)
                .eq(StringUtils.isNotBlank(subscribeId), "subscribe_id", subscribeId);
        List<MemberSubscribeEntity> list = memberSubscribeService.list(queryWrapper);

        return R.ok().put("list", list);
    }

    /**
     * 查询是否关注
     */
    @RequestMapping("/select")
    public Integer isSubscribe(@RequestParam Map<String, Object> params) {
        String memberId = (String) params.get("memberId");
        String subscribeId = (String) params.get("subscribeId");
        QueryWrapper<MemberSubscribeEntity> queryWrapper = new QueryWrapper<MemberSubscribeEntity>()
                .eq(StringUtils.isNotBlank(memberId), "member_id", memberId)
                .eq(StringUtils.isNotBlank(subscribeId), "subscribe_id", subscribeId);
        return memberSubscribeService.count(queryWrapper);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = memberSubscribeService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        MemberSubscribeEntity memberSubscribe = memberSubscribeService.getById(id);

        return R.ok().put("memberSubscribe", memberSubscribe);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberSubscribeEntity memberSubscribe){
        memberSubscribe.setCreateTime(new Date());
        memberSubscribeService.save(memberSubscribe);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberSubscribeEntity memberSubscribe){
        memberSubscribeService.updateById(memberSubscribe);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Map<String,Object> map){
        memberSubscribeService.removeByMap(map);

        return R.ok();
    }

}
