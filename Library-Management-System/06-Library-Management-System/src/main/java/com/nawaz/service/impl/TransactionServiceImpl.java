package com.nawaz.service.impl;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

import com.nawaz.dto.TransactionDto;
import com.nawaz.entity.Book;
import com.nawaz.entity.Member;
import com.nawaz.entity.Transaction;
import com.nawaz.enums.TransactionStatus;
import com.nawaz.exception.BadRequestException;
import com.nawaz.exception.ResourceNotFoundException;
import com.nawaz.repo.BookRepository;
import com.nawaz.repo.MemberRepository;
import com.nawaz.repo.TransactionRepository;
import com.nawaz.service.TransactionService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService{

	private final TransactionRepository transactionRepository;
	private final BookRepository bookRepository;
	private final MemberRepository memberRepository;
	
	private static final int LOAN_DAYS = 14;
	private static final double FINE_PER_DAY = 5.0;
	
	private TransactionDto entityToDto(Transaction t) {
		return TransactionDto.builder()
				.id(t.getId())
				.bookId(t.getBook().getId())
				.memberId(t.getMember().getId())
				.issuedDate(t.getIssuedDate())
				.dueDate(t.getDueDate())
				.returnDate(t.getReturnDate())
				.fineAmount(t.getFineAmount())
				.status(t.getStatus() == null?null:t.getStatus().name())
				.build();
	}
	@Override
	@Transactional
	public TransactionDto issueBook(Long bookId, Long memberId) {
		Book book = bookRepository.findById(bookId).orElseThrow(
				()-> new ResourceNotFoundException("Book not found with id :: "+bookId));
		Member member = memberRepository.findById(memberId).orElseThrow(
				()-> new ResourceNotFoundException("Member Not Found with id ::"+memberId)
				);
		if(book.getAvailableCopies() == null || book.getAvailableCopies() <= 0) {
			throw new BadRequestException("No copies available");
		}
		book.setAvailableCopies(book.getAvailableCopies() - 1);
		bookRepository.save(book);
		
		Transaction transaction = Transaction.builder()
		.book(book)
		.member(member)
		.issuedDate(LocalDate.now())
		.dueDate(LocalDate.now().plusDays(LOAN_DAYS))
		.status(TransactionStatus.ISSUED)
		.fineAmount(0.0)
		.build();
		
		return entityToDto(transactionRepository.save(transaction));
	}
	
	
	@Override
	@Transactional
	public TransactionDto returnBook(Long transactionId) {
		Transaction transaction = transactionRepository.findById(transactionId).orElseThrow(
				()-> new ResourceNotFoundException("Transaction not found")
				);
		if(transaction.getReturnDate() != null)throw new BadRequestException("Already returned");
		transaction.setReturnDate(LocalDate.now());
		long daysLate = ChronoUnit.DAYS.between(transaction.getDueDate(), transaction.getReturnDate());
		if(daysLate>0) {
			transaction.setFineAmount(daysLate * FINE_PER_DAY);
			transaction.setStatus(TransactionStatus.OVERDUE);
		}else {
			transaction.setFineAmount(0.0);
			transaction.setStatus(TransactionStatus.RETURNED);
		}
		Book book = transaction.getBook();
		book.setAvailableCopies((book.getAvailableCopies() == null?0:book.getAvailableCopies())+1);
		bookRepository.save(book);
		return entityToDto(transactionRepository.save(transaction));
	}
	@Override
	public TransactionDto getById(Long id) {
		return transactionRepository.findById(id).map(this :: entityToDto)
		.orElseThrow(()-> new ResourceNotFoundException("Transaction not found by id :: "+id));
		
	}
	
	
}
