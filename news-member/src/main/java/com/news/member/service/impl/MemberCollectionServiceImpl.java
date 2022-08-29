package com.news.member.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.member.dao.MemberCollectionDao;
import com.news.member.entity.MemberCollectionEntity;
import com.news.member.service.MemberCollectionService;


@Service("memberCollectionService")
public class MemberCollectionServiceImpl extends ServiceImpl<MemberCollectionDao, MemberCollectionEntity> implements MemberCollectionService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<MemberCollectionEntity> page = this.page(
                new Query<MemberCollectionEntity>().getPage(params),
                new QueryWrapper<MemberCollectionEntity>()
        );

        return new PageUtils(page);
    }

}