package com.news.member.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.member.dao.MemberSubscribeDao;
import com.news.member.entity.MemberSubscribeEntity;
import com.news.member.service.MemberSubscribeService;


@Service("memberSubscribeService")
public class MemberSubscribeServiceImpl extends ServiceImpl<MemberSubscribeDao, MemberSubscribeEntity> implements MemberSubscribeService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<MemberSubscribeEntity> page = this.page(
                new Query<MemberSubscribeEntity>().getPage(params),
                new QueryWrapper<MemberSubscribeEntity>()
        );

        return new PageUtils(page);
    }

}