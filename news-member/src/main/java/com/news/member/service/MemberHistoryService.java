package com.news.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.member.entity.MemberHistoryEntity;

import java.util.Map;

/**
 * 会员历史记录
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-12 16:08:47
 */
public interface MemberHistoryService extends IService<MemberHistoryEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

