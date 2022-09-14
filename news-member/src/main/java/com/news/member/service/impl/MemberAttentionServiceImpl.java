package com.news.member.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.member.dao.MemberAttentionDao;
import com.news.member.entity.MemberAttentionEntity;
import com.news.member.service.MemberAttentionService;


@Service("memberAttentionService")
public class MemberAttentionServiceImpl extends ServiceImpl<MemberAttentionDao, MemberAttentionEntity> implements MemberAttentionService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<MemberAttentionEntity> page = this.page(
                new Query<MemberAttentionEntity>().getPage(params),
                new QueryWrapper<MemberAttentionEntity>()
        );

        return new PageUtils(page);
    }

}