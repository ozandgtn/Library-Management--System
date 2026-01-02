package com.ozandgtn.libraryManagement.Business;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ozandgtn.libraryManagement.DataAccess.MemberRepository;
import com.ozandgtn.libraryManagement.Entities.Member;
@Service
public class MemberManager implements IMemberService{

	private MemberRepository memberRepository;
	
	public MemberManager(MemberRepository memberRepository) {
		this.memberRepository=memberRepository;
	}
	@Override
	public List<Member> getAll() {
		return this.memberRepository.findAll();
	}

	@Override
	public void add(Member member) {
		this.memberRepository.save(member);
	}

	@Override
	public void update(Member member) {
		this.memberRepository.save(member);
		
	}

	@Override
	public void delete(Member member) {
		this.memberRepository.delete(member);
		
	}

	@Override
	public Member gtById(int id) {
		return this.memberRepository.findById(id).orElse(null);
	}
	

}
