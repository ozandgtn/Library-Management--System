package com.ozandgtn.libraryManagement.Controller;

import org.springframework.web.bind.annotation.*;
import com.ozandgtn.libraryManagement.Business.IBookService;
import com.ozandgtn.libraryManagement.Business.ILoanService;
import com.ozandgtn.libraryManagement.Business.IMemberService;
import com.ozandgtn.libraryManagement.Entities.Book;
import com.ozandgtn.libraryManagement.Entities.Loan;
import com.ozandgtn.libraryManagement.Entities.Member;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private ILoanService loanService;
    private IBookService bookService;
    private IMemberService memberService;

    public LoanController(ILoanService loanService, IBookService bookService, IMemberService memberService) {
        this.loanService = loanService;
        this.bookService = bookService;
        this.memberService = memberService;
    }

    @GetMapping
    public List<Loan> getAll() {
        return this.loanService.getAll();
    }

    @PostMapping
    public String add(@RequestBody LoanRequest request) {
        Book book = this.bookService.gtById(request.getBookId());
        Member member = this.memberService.gtById(request.getMemberId());

        if (book == null || member == null) {
            return "Hata: Kitap veya Üye bulunamadı!";
        }

        Loan newLoan = new Loan();
        newLoan.setBook(book);
        newLoan.setMember(member);
        newLoan.setLoanDate(LocalDate.now());

        this.loanService.add(newLoan);

        return "İşlem Başarılı! Kitap ödünç verildi.";
    }

    static class LoanRequest {
        private int bookId;
        private int memberId;

        public int getBookId() {
            return bookId;
        }

        public void setBookId(int bookId) {
            this.bookId = bookId;
        }

        public int getMemberId() {
            return memberId;
        }

        public void setMemberId(int memberId) {
            this.memberId = memberId;
        }
    }
}