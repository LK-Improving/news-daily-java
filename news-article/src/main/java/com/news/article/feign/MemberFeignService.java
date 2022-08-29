package com.news.article.feign;

import com.news.article.entity.MemberEntity;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@FeignClient(name = "news-member",path = "member")
public interface MemberFeignService {

    /**
     * 信息
     */
    @RequestMapping("/info/{memberId}")
    MemberEntity info(@PathVariable("memberId") Long memberId);
}
