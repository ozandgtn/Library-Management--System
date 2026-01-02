package com.ozandgtn.libraryManagement.Business;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ozandgtn.libraryManagement.DataAccess.LoanRepository;
import com.ozandgtn.libraryManagement.Entities.Loan;
@Service
public class LoanManager implements ILoanService {
	
	private LoanRepository loanRepository;
	
	public LoanManager(LoanRepository loanRepository) {
		this.loanRepository=loanRepository;
	}

	@Override
	public void add(Loan loan) {
		this.loanRepository.save(loan);
		
	}

	@Override
	public List<Loan> getAll() {
		return loanRepository.findAll();
	}

	
}
