package com.nawaz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nawaz.dto.BookDto;
import com.nawaz.payload.ApiResponse;
import com.nawaz.service.BookService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

	@Autowired
	private BookService bookService;
	
	@PostMapping
	public ResponseEntity<ApiResponse<BookDto>> createBook(@Valid @RequestBody BookDto dto){
			return ResponseEntity.ok(ApiResponse.success("Book Created successfuly", bookService.create(dto)));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<BookDto>> updateBook(@PathVariable Long id, @Valid @RequestBody BookDto dto){
		return ResponseEntity.ok(ApiResponse.success("Book updated succesfuly", bookService.updateBook(id,dto)));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<BookDto>> getBook(@PathVariable Long id){
		return ResponseEntity.ok(ApiResponse.success("Book fetched successfuly.", bookService.getBookById(id)));
	}
	
	@GetMapping("/all")
	public ResponseEntity<ApiResponse<List<BookDto>>> getAllBooks(){
		return ResponseEntity.ok(ApiResponse.success("All books are fetched.", bookService.getAllBooks()));
	}
	
	@GetMapping("/page")
	public ResponseEntity<ApiResponse<Page<BookDto>>> getBookPage(Pageable pageable){
		return ResponseEntity.ok(ApiResponse.success("Paginated books .", bookService.getPagedBooks(pageable)));
	}
	
	@GetMapping("/search")
	public ResponseEntity<ApiResponse<Page<BookDto>>> searchBook(
			@RequestParam(required = false)String q, Pageable pageable){
		return ResponseEntity.ok(ApiResponse.success("search", bookService.searchBook(q,pageable)));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<?>> deleteBook(@PathVariable Long id){
		bookService.delete(id);
		return ResponseEntity.ok(ApiResponse.success("Delete", null));
	}
}
