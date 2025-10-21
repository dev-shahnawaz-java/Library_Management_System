package com.nawaz.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nawaz.dto.MemberDto;
import com.nawaz.entity.Member;
import com.nawaz.exception.BadRequestException;
import com.nawaz.exception.ResourceNotFoundException;
import com.nawaz.repo.MemberRepository;
import com.nawaz.service.MemberService;

import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Data
public class MemberServiceImpl implements MemberService{

	private final MemberRepository memberRepository;
	
	private MemberDto toDto(Member m) {
		return MemberDto.builder()
				.id(m.getId())
				.name(m.getName())
				.email(m.getEmail())
				.phone(m.getPhone())
				.build();
	}
	
	private Member toEntity(MemberDto dto) {
		return Member.builder()
				.id(dto.getId())
				.name(dto.getName())
				.email(dto.getEmail())
				.phone(dto.getPhone())
				.build();
	}

	@Override
	public MemberDto create(MemberDto dto) {
		memberRepository.findByEmail(dto.getEmail()).ifPresent(m->{
			throw new BadRequestException("Email already registered");
		});
		Member savedMemebr = memberRepository.save(toEntity(dto));
		return toDto(savedMemebr);
	}

	@Override
	public MemberDto update(Long id, @Valid MemberDto dto) {
		Member existing = memberRepository.findById(id).orElseThrow(
				()-> new ResourceNotFoundException("Member not found with id :: "+id)
				);
		existing.setName(dto.getName());
		existing.setPhone(dto.getPhone());
		if(!existing.getEmail().equals(dto.getEmail())) {
			memberRepository.findByEmail(dto.getEmail()).ifPresent(m->{
				throw new BadRequestException("Email already exist");
			});
			existing.setEmail(dto.getEmail());
		}
		Member member = memberRepository.save(existing);
		
		return toDto(member);
	}

	@Override
	public MemberDto getById(Long id) {
		
		return memberRepository.findById(id).map(this :: toDto)
				.orElseThrow(()-> new ResourceNotFoundException("Memebr not found exception with id :: "+id));
	}

	@Override
	public List<MemberDto> getAll() {
		
		return memberRepository.findAll()
				.stream()
				.map(this :: toDto)
				.toList();
	}

	@Override
	public void delete(Long id) {
		Member member = memberRepository.findById(id).orElseThrow(
				()->new ResourceNotFoundException("Member not found with id :: "+id));
		memberRepository.delete(member);
		
	}
}
