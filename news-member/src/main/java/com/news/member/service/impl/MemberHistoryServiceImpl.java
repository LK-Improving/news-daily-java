package com.news.member.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.member.dao.MemberHistoryDao;
import com.news.member.entity.MemberHistoryEntity;
import com.news.member.service.MemberHistoryService;


@Service("memberHistoryService")
public class MemberHistoryServiceImpl extends ServiceImpl<MemberHistoryDao, MemberHistoryEntity> implements MemberHistoryService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<MemberHistoryEntity> page = this.page(
                new Query<MemberHistoryEntity>().getPage(params),
                new QueryWrapper<MemberHistoryEntity>()
        );

        return new PageUtils(page);
    }

}