package com.news.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.member.entity.MemberEntity;

import java.util.Map;

/**
 * 会员信息
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:36
 */
public interface MemberService extends IService<MemberEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

