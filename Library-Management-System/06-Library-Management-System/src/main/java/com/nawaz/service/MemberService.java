package com.nawaz.service;

import java.util.List;

import com.nawaz.dto.MemberDto;

import jakarta.validation.Valid;

public interface MemberService {

	MemberDto create(MemberDto dto);

	MemberDto update(Long id,@Valid MemberDto dto);

	MemberDto getById(Long id);

	List<MemberDto> getAll();

	void delete(Long id);
}
