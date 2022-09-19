package com.news.member.feign;


import com.news.common.utils.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;


@FeignClient(name = "news-article",path = "article")
public interface ArticleFeignService {

    /**
     * 信息
     */
    @RequestMapping("/info")
    R info(@RequestParam Map<String, Object> params);

}
