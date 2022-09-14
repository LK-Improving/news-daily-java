package com.news.article;

import com.news.article.entity.ArticleEntity;
import com.news.article.entity.MemberAttentionEntity;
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
        Map<String,Object> params = new HashMap<>();
        params.put("attentionId",1565710980955049985L);
        R r = memberFeignService.attentionAll(params);
//        ArticleEntity article = new ArticleEntity();
//        article.setArticleId(4184894894848L);
//        article.setTitle("11111");
//        MemberAttentionEntity attention = new MemberAttentionEntity();
//        attention.setMemberId(46146546546L);
//        article.addObserver(attention);
//        article.publish();
//        MemberEntity member = memberFeignService.info(1563343744953057282L);
//        System.out.println(member);
    }
}
