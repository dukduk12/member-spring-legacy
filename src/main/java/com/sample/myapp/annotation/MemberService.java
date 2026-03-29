package com.sample.myapp.annotation;

import org.springframework.stereotype.Service;

@Service
public class MemberService implements IMemberService {
	@Override
	public Member getMemberInfo() {
		Member member = new Member();
		member.setMemberId("1234");
		member.setName("notone");
		member.setAge(20);
		member.setEmail("notone@gmail.com");
		return member;
	}
}
