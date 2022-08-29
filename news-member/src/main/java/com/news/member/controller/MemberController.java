package com.news.member.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.news.member.entity.MemberEntity;
import com.news.member.service.MemberService;



/**
 * 会员信息
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:36
 */
@RestController
@RequestMapping("member")
public class MemberController {
    @Autowired
    private MemberService memberService;

    /**
     * 密码登录
     */
    @PostMapping("/login/password")
    public Map<String, Object> login(@RequestBody Map<String, Object> params) {

        //用户信息
        String mobile = (String) params.get("mobile");
        String password = (String) params.get("password");
        QueryWrapper<MemberEntity> queryWrapper = new QueryWrapper<MemberEntity>()
                .eq(StringUtils.isNotBlank(mobile),"mobile",mobile)
                .eq(StringUtils.isNotBlank(password),"password",password);
        MemberEntity member = memberService.getOne(queryWrapper);
        // todo：密码解密对比
        System.out.println(member);
        //账号不存在、密码错误
        if(member == null || !member.getPassword().equals(params.get("password"))) {
            return R.error("账号或密码不正确");
        }

        //账号锁定
        if(member.getStatus() == 0){
            return R.error("您的账号已冻结！");
        }

        //生成token，并保存到数据库
//        R r = sysUserTokenService.createToken(user.getUserId());
        return R.ok().put("member",member);
    }

    /**
     * 手机号登录/注册
     */
    @RequestMapping("/login/mobile")
    public R register(@RequestBody Map<String,Object> params){
        String mobile = (String) params.get("mobile");
        String smsCode = (String) params.get("smsCode");
        QueryWrapper<MemberEntity> queryWrapper = new QueryWrapper<MemberEntity>()
                .eq(StringUtils.isNotBlank(mobile),"mobile",mobile);
        MemberEntity MemberEntity = memberService.getOne(queryWrapper);
        // 判断手机号是否存在
        if (MemberEntity != null){
            return R.ok().put("member",MemberEntity);
        }
        MemberEntity member = new MemberEntity();
        member.setMobile(mobile);
        member.setUsername(mobile);
        member.setNickname(mobile);
        member.setCreateTime(new Date());
        member.setStatus(1);

        memberService.save(member);

        return R.ok().put("member",member);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = memberService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{memberId}")
    public MemberEntity info(@PathVariable("memberId") Long memberId){
		MemberEntity member = memberService.getById(memberId);

        return member;
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberEntity member){
		memberService.save(member);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberEntity member){
		memberService.updateById(member);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] memberIds){
		memberService.removeByIds(Arrays.asList(memberIds));

        return R.ok();
    }

}
