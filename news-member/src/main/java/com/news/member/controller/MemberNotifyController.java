package com.news.member.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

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

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = memberNotifyService.queryPage(params);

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
        boolean result = memberNotifyService.save(memberNotify);
        return result;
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
