package com.news.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.member.entity.MemberNotifyEntity;

import java.util.Map;

/**
 * 会员通知
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-14 20:02:32
 */
public interface MemberNotifyService extends IService<MemberNotifyEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

