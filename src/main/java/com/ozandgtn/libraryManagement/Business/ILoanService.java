package com.ozandgtn.libraryManagement.Business;

import java.util.List;

import com.ozandgtn.libraryManagement.Entities.Loan;
import com.ozandgtn.libraryManagement.Entities.Member;

public interface ILoanService {

	void add (Loan loan);
	List<Loan> getAll();
}
