package com.news.article;

import com.news.article.entity.ArticleEntity;
import com.news.article.entity.MemberEntity;
import com.news.article.entity.MemberNotifyEntity;
import com.news.article.feign.MemberFeignService;
import com.news.article.feign.RenrenFeignService;
import com.news.common.utils.R;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.Map;

@SpringBootTest
class NewsArticleApplicationTests {

    @Autowired
    MemberFeignService memberFeignService;

    @Autowired
    RenrenFeignService renrenFeignService;

    @Test
    void contextLoads() {
    }

    @Test
    void renRenFeignTest(){
        // todo:请求失败，人人服务需要权限
        System.out.println(renrenFeignService.logout());
    }

    @Test
    void memberFeignTest(){
        MemberEntity member = memberFeignService.info(1563343744953057282L);
        System.out.println(member);
    }
}
