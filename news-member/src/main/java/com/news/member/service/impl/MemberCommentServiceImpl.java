package com.news.member.service.impl;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.news.common.utils.PageUtils;
import com.news.common.utils.Query;

import com.news.member.dao.MemberCommentDao;
import com.news.member.entity.MemberCommentEntity;
import com.news.member.service.MemberCommentService;


@Service("memberCommentService")
public class MemberCommentServiceImpl extends ServiceImpl<MemberCommentDao, MemberCommentEntity> implements MemberCommentService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        String articleId = (String) params.get("articleId");
        IPage<MemberCommentEntity> page = this.page(
                new Query<MemberCommentEntity>().getPage(params),
                new QueryWrapper<MemberCommentEntity>()
                        .eq(StringUtils.isNotBlank(articleId),"article_id",articleId)
        );

        return new PageUtils(page);
    }

}