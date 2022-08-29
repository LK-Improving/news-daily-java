package com.news.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.member.entity.MemberLikeEntity;

import java.util.Map;

/**
 * 会员点赞
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
public interface MemberLikeService extends IService<MemberLikeEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

