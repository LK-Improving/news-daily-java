package com.news.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.news.common.utils.PageUtils;
import com.news.member.entity.MemberCommentEntity;

import java.util.Map;

/**
 * 会员评论
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
public interface MemberCommentService extends IService<MemberCommentEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

