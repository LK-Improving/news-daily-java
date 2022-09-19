package com.news.member.service.impl;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.member.dao.MemberNotifyDao;
import com.news.member.entity.MemberNotifyEntity;
import com.news.member.service.MemberNotifyService;


@Service("memberNotifyService")
public class MemberNotifyServiceImpl extends ServiceImpl<MemberNotifyDao, MemberNotifyEntity> implements MemberNotifyService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        String memberId = (String) params.get("MemberId");
        IPage<MemberNotifyEntity> page = this.page(
                new Query<MemberNotifyEntity>().getPage(params),
                new QueryWrapper<MemberNotifyEntity>()
                        .eq(StringUtils.isNotBlank(memberId),"member_id",memberId)
        );

        return new PageUtils(page);
    }

}