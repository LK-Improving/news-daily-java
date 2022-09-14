package com.news.article.feign;

import com.news.article.entity.MemberEntity;
import com.news.article.entity.MemberCommentEntity;
import com.news.article.entity.MemberNotifyEntity;
import com.news.common.utils.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@FeignClient(name = "news-member",path = "member")
public interface MemberFeignService {

    /**
     * 获取用户信息
     * @param memberId 会员ID
     * @return MemberEntity
     */
    @RequestMapping("/info/{memberId}")
    MemberEntity info(@PathVariable("memberId") Long memberId);

    /**
     * 根据文章ID获取评论数量
     * @param articleId 文章ID
     * @return Integer
     */
    @RequestMapping("/comment/count/{articleId}")
    Integer commentCountByArticleId(@PathVariable("articleId") Long articleId);

    /**
     * 根据文章ID获取收藏数量
     * @param articleId 文章ID
     * @return Integer
     */
    @RequestMapping("/collection/count/{articleId}")
    Integer collectionCountByArticleId(@PathVariable("articleId") Long articleId);

    /**
     * 根据文章ID获取点赞数量
     * @param articleId 文章ID
     * @return Integer
     */
    @RequestMapping("/like/count/{articleId}")
    Integer likeCountByArticleId(@PathVariable("articleId") Long articleId);

    /**
     * 查询所有关注/粉丝
     */
    @RequestMapping("/attention/all")
    R attentionAll(@RequestParam Map<String, Object> params);

    /**
     * 通知更新
     */
    @RequestMapping("/notify/save")
    boolean saveNotify(@RequestBody MemberNotifyEntity memberNotify);
}
