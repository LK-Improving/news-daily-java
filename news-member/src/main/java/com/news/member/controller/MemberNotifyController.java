package com.news.member.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.member.service.MemberService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.news.member.entity.MemberNotifyEntity;
import com.news.member.service.MemberNotifyService;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;



/**
 * 会员通知
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-14 20:02:32
 */
@RestController
@RequestMapping("member/notify")
public class MemberNotifyController {
    @Autowired
    private MemberNotifyService memberNotifyService;

    @Autowired
    private MemberService memberService;

    /**
     * 获取所有未读信息
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params){
        String memberId = (String) params.get("memberId");
        QueryWrapper<MemberNotifyEntity> queryWrapper = new QueryWrapper<MemberNotifyEntity>()
                .eq(StringUtils.isNotBlank(memberId),"member_id",memberId);
        Integer count = memberNotifyService.count(queryWrapper);


        return R.ok().put("count", count);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = memberNotifyService.queryPage(params);
        if (page.getList().size() > 0){
            for (MemberNotifyEntity notify:(List<MemberNotifyEntity>)page.getList()) {
                notify.setSubscribeInfo(memberService.getById(notify.getSubscribeId()));
            }
        }
        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
		MemberNotifyEntity memberNotify = memberNotifyService.getById(id);

        return R.ok().put("memberNotify", memberNotify);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public boolean save(@RequestBody MemberNotifyEntity memberNotify){
        return  memberNotifyService.save(memberNotify);
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberNotifyEntity memberNotify){
		memberNotifyService.updateById(memberNotify);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
		memberNotifyService.removeByIds(Arrays.asList(ids));

        return R.ok();
    }

}
