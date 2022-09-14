package com.news.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.member.entity.MemberAttentionEntity;

import java.util.Map;

/**
 * 会员关注
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-12 16:08:47
 */
public interface MemberAttentionService extends IService<MemberAttentionEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

