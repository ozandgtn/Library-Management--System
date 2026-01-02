package com.ozandgtn.libraryManagement.DataAccess;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ozandgtn.libraryManagement.Entities.Member;

public interface MemberRepository extends JpaRepository <Member, Integer> {

}
