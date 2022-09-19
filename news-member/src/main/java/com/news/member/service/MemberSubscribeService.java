package com.news.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.member.entity.MemberSubscribeEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 会员订阅
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-17 09:58:19
 */
public interface MemberSubscribeService extends IService<MemberSubscribeEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

