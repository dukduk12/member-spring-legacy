package com.sample.myapp.constructor;

public class MemberController {
	IMemberService memberService;
	
	public MemberController(IMemberService memberService) {
		this.memberService=memberService;
	}
	
	public void printInfo() {
		Member member = memberService.getMemberInfo();
		System.out.println(member);
	}
}
