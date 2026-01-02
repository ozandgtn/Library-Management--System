package com.ozandgtn.libraryManagement.Business;

import java.util.List;

import com.ozandgtn.libraryManagement.Entities.Member;

public interface IMemberService {
	
	List<Member> getAll();
	void add (Member member);
	void update (Member member);
	void delete (Member member);
	Member gtById(int id);

}
