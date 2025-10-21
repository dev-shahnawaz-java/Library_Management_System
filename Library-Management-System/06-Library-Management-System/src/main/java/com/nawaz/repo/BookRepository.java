package com.nawaz.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.nawaz.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long>{

	Page<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrIsbnContainingIgnoreCase(
			String title, String author, String isbn, Pageable pageable
			);
}
