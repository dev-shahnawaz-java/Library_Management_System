package com.nawaz.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nawaz.dto.BookDto;

import jakarta.validation.Valid;

public interface BookService {

	BookDto create(BookDto dto);

	BookDto updateBook(Long id, @Valid BookDto dto);

	BookDto getBookById(Long id);

	List<BookDto> getAllBooks();

	Page<BookDto> getPagedBooks(Pageable pageable);

	Page<BookDto> searchBook(String q, Pageable pageable);

	void delete(Long id);
}
