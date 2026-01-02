package com.ozandgtn.libraryManagement.DataAccess;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ozandgtn.libraryManagement.Entities.Loan;

public interface LoanRepository extends JpaRepository <Loan, Integer> {

}
