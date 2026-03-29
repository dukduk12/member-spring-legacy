package com.sample.myapp.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class MemberController {
	@Autowired
	IMemberService memberService;
	
	public void printInfo() {
		Member member = memberService.getMemberInfo();
		System.out.println(member);
	}
}
