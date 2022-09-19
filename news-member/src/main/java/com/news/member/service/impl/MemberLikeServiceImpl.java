package com.news.member.service.impl;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.member.dao.MemberLikeDao;
import com.news.member.entity.MemberLikeEntity;
import com.news.member.service.MemberLikeService;


@Service("memberLikeService")
public class MemberLikeServiceImpl extends ServiceImpl<MemberLikeDao, MemberLikeEntity> implements MemberLikeService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        String memberId = (String) params.get("memberId");
        IPage<MemberLikeEntity> page = this.page(
                new Query<MemberLikeEntity>().getPage(params),
                new QueryWrapper<MemberLikeEntity>()
                        .eq(StringUtils.isNotBlank(memberId),"member_id",memberId)
        );

        return new PageUtils(page);
    }

}