package com.news.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.member.entity.MemberCollectionEntity;

import java.util.Map;

/**
 * 会员收藏
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
public interface MemberCollectionService extends IService<MemberCollectionEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

