package com.nawaz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nawaz.dto.MemberDto;
import com.nawaz.payload.ApiResponse;
import com.nawaz.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

	@Autowired
	private MemberService memberService;

	@PostMapping
	public ResponseEntity<ApiResponse<MemberDto>> create(@Valid @RequestBody MemberDto dto) {
		return ResponseEntity.ok(ApiResponse.success("Member created.", memberService.create(dto)));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<MemberDto>> update(@PathVariable Long id, @Valid @RequestBody MemberDto dto) {
		return ResponseEntity.ok(ApiResponse.success("Member updated.", memberService.update(id, dto)));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<MemberDto>> get(@PathVariable Long id) {
		return ResponseEntity.ok(ApiResponse.success("Member retrieved", memberService.getById(id)));
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<MemberDto>>> getAll() {
		return ResponseEntity.ok(ApiResponse.success("Members list", memberService.getAll()));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<?>> delete(@PathVariable Long id) {
		memberService.delete(id);
		return ResponseEntity.ok(ApiResponse.success("Member deleted", null));
	}
}
