package com.news.member.controller;

import java.util.*;

import com.news.member.entity.MemberLikeEntity;
import com.news.member.feign.ArticleFeignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.news.member.entity.MemberHistoryEntity;
import com.news.member.service.MemberHistoryService;
import com.news.common.utils.PageUtils;
import com.news.common.utils.R;



/**
 * 会员历史记录
 *
 * @author lk
 * @email 18569641151@163.com
 * @date 2022-09-12 16:08:47
 */
@RestController
@RequestMapping("member/history")
public class MemberHistoryController {
    @Autowired
    private MemberHistoryService memberHistoryService;

    @Autowired
    private ArticleFeignService articleFeignService;

    /**
     * 用户浏览历史
     */
    @RequestMapping("/article")
    public R historyArticle(@RequestParam Map<String, Object> params){
        PageUtils page = memberHistoryService.queryPage(params);
        String memberId = (String) params.get("memberId");
        if (page.getList().size() > 0){
            List<Object> list = new ArrayList<>();
            for (int i = 0; i < page.getList().size(); i++) {
                MemberHistoryEntity memberHistory = (MemberHistoryEntity) page.getList().get(i);
                Map<String, Object> params2 = new HashMap<>();
                params2.put("articleId", memberHistory.getArticleId());
                params2.put("memberId", memberId);
                list.add(articleFeignService.info(params2).get("article"));
            }
            page.setList(list);
        }
        return R.ok().put("page",page);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = memberHistoryService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{historyId}")
    public R info(@PathVariable("historyId") Long historyId){
		MemberHistoryEntity memberHistory = memberHistoryService.getById(historyId);

        return R.ok().put("memberHistory", memberHistory);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MemberHistoryEntity memberHistory){
		memberHistoryService.save(memberHistory);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody MemberHistoryEntity memberHistory){
		memberHistoryService.updateById(memberHistory);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] historyIds){
		memberHistoryService.removeByIds(Arrays.asList(historyIds));

        return R.ok();
    }

}
