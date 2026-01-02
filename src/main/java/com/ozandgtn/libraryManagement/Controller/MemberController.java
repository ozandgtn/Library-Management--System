package com.ozandgtn.libraryManagement.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ozandgtn.libraryManagement.Business.IMemberService;
import com.ozandgtn.libraryManagement.Entities.Member;

@RestController
@RequestMapping("/api/members")
public class MemberController {
	
	private IMemberService memberService;
	
	public MemberController(IMemberService memberService) {
		this.memberService=memberService;
	}
	
	@GetMapping
	public List<Member> getAll(){
		return memberService.getAll();
	}
	@PostMapping
	public void add (@RequestBody Member member) {
		memberService.add(member);
	}
	@PutMapping
	public void update (@RequestBody Member member) {
		memberService.update(member);
	}
	@DeleteMapping
	public void delete (@RequestBody Member member) {
		memberService.delete(member);
	}
	@GetMapping("/{id}")
	public Member getById (@PathVariable int id ) {
		return memberService.gtById(id);
	}
	

}
