package com.news.article.feign;

import com.news.common.utils.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "renren-fast",path = "renren-fast")
public interface RenrenFeignService {

    /**
     * 退出
     */
    @PostMapping("sys/logout")
    R logout();
    /**
     * 用户信息
     */
    @GetMapping("/user/info")
    R info();
}
