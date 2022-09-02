package com.news.member;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.news.member.entity.MemberCommentEntity;
import com.news.member.entity.MemberEntity;
import com.news.member.service.MemberService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class NewsMemberApplicationTests {

    @Autowired
    private MemberService memberService;

    @Test
    void contextLoads() {
    }
    @Test
    void test(){
        QueryWrapper<MemberEntity> queryWrapper = new QueryWrapper<MemberEntity>()
                .eq("member_id",1563343744953057282L);
        MemberEntity member = memberService.getOne(queryWrapper);
        System.out.println(member);
    }
}
