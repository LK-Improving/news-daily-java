package com.news.member.controller;

import java.util.*;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.member.entity.MemberCommentEntity;
import com.news.member.entity.MemberLikeEntity;
import com.news.member.feign.ArticleFeignService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.news.member.entity.MemberCollectionEntity;
import com.news.member.service.MemberCollectionService;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;



/**
 * 会员收藏
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-08-23 15:32:37
 */
@RestController
@RequestMapping("member/collection")
public class MemberCollectionController {
    @Autowired
    private MemberCollectionService memberCollectionService;

    @Autowired
    private ArticleFeignService articleFeignService;

    /**
     * 用户收藏的文章
     */
    @RequestMapping("/article")
    public R collectionArticle(@RequestParam Map<String, Object> params){
        PageUtils page = memberCollectionService.queryPage(params);
        String memberId = (String) params.get("memberId");
        if (page.getList().size() > 0){
            List<Object> list = new ArrayList<>();
            for (int i = 0; i < page.getList().size(); i++) {
                MemberCollectionEntity memberCollection = (MemberCollectionEntity) page.getList().get(i);
                Map<String, Object> params2 = new HashMap<>();
                params2.put("articleId", memberCollection.getArticleId());
                params2.put("memberId", memberId);
                list.add(articleFeignService.info(params2).get("article"));
            }
            page.setList(list);
        }
        return R.ok().put("page",page);
    }

    /**
     * 查询是否收藏
     */
    @RequestMapping("/select")
    public Integer isCollection(@RequestParam Map<String,Object> params){
        String articleId = (String) params.get("articleId");
        String memberId = (String) params.get("memberId");
        QueryWrapper<MemberCollectionEntity> queryWrapper = new QueryWrapper<MemberCollectionEntity>()
                .eq(StringUtils.isNotBlank(articleId),"article_id",articleId)
                .eq(StringUtils.isNotBlank(memberId),"member_id",memberId);
        return memberCollectionService.count(queryWrapper);
    }
    
    /**
     * 根据文章ID获取收藏数量
     */
    @RequestMapping("/count/{articleId}")
    public Integer collectionCountByArticleId(@PathVariable("articleId") Long articleId){
        QueryWrapper<MemberCollectionEntity> queryWrapper = new QueryWrapper<MemberCollectionEntity>()
                .eq(articleId != null,"article_id",articleId);

        return memberCollectionService.getBaseMapper().selectCount(queryWrapper);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = memberCollectionService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{collectionId}")
    public R info(@PathVariable("collectionId") Long collectionId){
		MemberCollectionEntity memberCollection = memberCollectionService.getById(collectionId);

        return R.ok().put("memberCollection", memberCollection);
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody MemberCollectionEntity memberLike){
        QueryWrapper<MemberCollectionEntity> queryWrapper = new QueryWrapper<MemberCollectionEntity>()
                .eq(memberLike.getArticleId()!= null,"article_id",memberLike.getArticleId())
                .eq(memberLike.getMemberId()!= null,"member_id",memberLike.getMemberId());
        memberCollectionService.remove(queryWrapper);
        return R.ok();
    }
    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberCollectionEntity memberLike){
        QueryWrapper<MemberCollectionEntity> queryWrapper = new QueryWrapper<MemberCollectionEntity>()
                .eq(memberLike.getArticleId()!= null,"article_id",memberLike.getArticleId())
                .eq(memberLike.getMemberId()!= null,"member_id",memberLike.getMemberId());
        memberCollectionService.remove(queryWrapper);
        memberLike.setCreateTime(new Date());

        memberCollectionService.save(memberLike);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberCollectionEntity memberCollection){
		memberCollectionService.updateById(memberCollection);

        return R.ok();
    }

    /**
     * 根据ID删除
     */
    @RequestMapping("/deletebyid")
    public R deleteById(@RequestBody Long[] collectionIds){
		memberCollectionService.removeByIds(Arrays.asList(collectionIds));

        return R.ok();
    }

}
