package com.nawaz.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nawaz.dto.BookDto;
import com.nawaz.entity.Book;
import com.nawaz.exception.ResourceNotFoundException;
import com.nawaz.repo.BookRepository;
import com.nawaz.service.BookService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService{

	private final BookRepository bookRepository;
	
	//mapping book entity to book dto
	private BookDto toDto(Book b) {
		return BookDto.builder()
				.id(b.getId())
				.title(b.getTitle())
				.author(b.getAuthor())
				.isbn(b.getIsbn())
				.totalCopies(b.getTotalCopies())
				.avaiiableCopies(b.getAvailableCopies())
				.build();
	}
	
	//mapping book dto to book entity
	private Book toEntity(BookDto d) {
		return Book.builder()
				.id(d.getId())
				.title(d.getTitle())
				.author(d.getAuthor())
				.isbn(d.getIsbn())
				.totalCopies(d.getTotalCopies())
				.availableCopies(d.getAvaiiableCopies() != null?
						d.getAvaiiableCopies():(d.getAvaiiableCopies() == null ?
								0:d.getTotalCopies()))
				.build();
	}
	
	@Override
	@Transactional
	public BookDto create(BookDto dto) {
		if(dto.getAvaiiableCopies() > dto.getTotalCopies()) {
			throw new IllegalArgumentException("Available copies cannot be greater than total copies");
		}
		Book book = bookRepository.save(toEntity(dto));
		
		return toDto(book);
	}

	@Override
	@Transactional
	public BookDto updateBook(Long id, @Valid BookDto dto) {
		if(dto.getAvaiiableCopies() > dto.getTotalCopies()) {
			throw new IllegalArgumentException("Available copies cannot be greater than total copies");
		}
		
		Book existing  = bookRepository.findById(id).orElseThrow(
				()-> new ResourceNotFoundException("Book not found with id :: "+id));
		existing.setTitle(dto.getTitle());
		existing.setAuthor(dto.getAuthor());
		existing.setIsbn(dto.getIsbn());
		if(dto.getTotalCopies() != null) {
			int diff = dto.getTotalCopies() - (existing.getTotalCopies() == null?0:existing.getTotalCopies());
			existing.setTotalCopies(dto.getTotalCopies());
			existing.setAvailableCopies(existing.getAvailableCopies() == null?0:existing.getAvailableCopies()+diff);
		}
		if(existing.getAvailableCopies() < 0) {
			existing.setAvailableCopies(0);
		}
		
		return toDto(bookRepository.save(existing));
	}

	@Override
	public BookDto getBookById(Long id) {
		return bookRepository.findById(id).map(this :: toDto)
				.orElseThrow(
				()->new ResourceNotFoundException("Book not found with id :: "+id)
				);
		
	}

	@Override
	public List<BookDto> getAllBooks() {
		
		return bookRepository.findAll().stream()
				.map(this :: toDto).toList();
	}

	@Override
	public Page<BookDto> getPagedBooks(Pageable pageable) {
		
		return bookRepository.findAll(pageable)
				.map(this :: toDto);
	}

	@Override
	public Page<BookDto> searchBook(String q, Pageable pageable) {
		if(q == null || q.trim().isEmpty()) {
			return getPagedBooks(pageable);
		}
		String term = q.trim();
		return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrIsbnContainingIgnoreCase(term, term, term, pageable)
				.map(this :: toDto);
	}

	@Override
	@Transactional
	public void delete(Long id) {
		Book book = bookRepository.findById(id)
		.orElseThrow(()->new ResourceNotFoundException("Book not found"));
		bookRepository.delete(book);
		
	}

}
