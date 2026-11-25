package com.example.postgres.service;

import com.example.postgres.dto.MemberRequestDto;
import com.example.postgres.dto.MemberResponseDto;
import com.example.postgres.entity.Member;
import com.example.postgres.repository.MemberRepository;
import com.example.postgres.repository.QrCodeRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MemberService {

    private final MemberRepository memberRepository;
    private final QrCodeRepository qrCodeRepository;

    public MemberService(MemberRepository memberRepository, QrCodeRepository qrCodeRepository) {
        this.memberRepository = memberRepository;
        this.qrCodeRepository = qrCodeRepository;
    }


    public MemberResponseDto save(MemberRequestDto memberRequestDto){
        Member member = new Member(
        memberRequestDto.firstName(),
        memberRequestDto.lastName(),
        memberRequestDto.middleName());

        Member savedMember = memberRepository.save(member);

        return new MemberResponseDto(
                savedMember.getId(),
                savedMember.getFirstName(),
                savedMember.getLastName(),
                savedMember.getMiddleName()
        );
    }

    public MemberResponseDto getById(Long id){
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Участник не найден"));
        return new MemberResponseDto(
                member.getId(),
                member.getFirstName(),
                member.getLastName(),
                member.getMiddleName()
        );
    }
    public List<MemberResponseDto> getAll(){
        return memberRepository.findAll()
                .stream().map(member -> new MemberResponseDto(
                        member.getId(),
                        member.getFirstName(),
                        member.getLastName(),
                        member.getMiddleName()
                ))
                .toList();
    }

    public MemberResponseDto update (Long id, MemberRequestDto updatedMember){
        Member member =  memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Участник не найден"));

        member.setFirstName(updatedMember.firstName());
        member.setLastName(updatedMember.lastName());
        member.setMiddleName(updatedMember.middleName());

        Member savedMember = memberRepository.save(member);

        return new MemberResponseDto(
                savedMember.getId(),
                savedMember.getFirstName(),
                savedMember.getLastName(),
                savedMember.getMiddleName()
        );
    }

    public boolean existsById(Long id){
        boolean exists = memberRepository.existsById(id);

        return exists;
    }

    public void deleteMember(Long id){
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Участник не найден"));
        if(qrCodeRepository.existsByMemberId(id)){
            throw new RuntimeException("Нельзя удалить участника - у него есть Qr - код");
        }
        memberRepository.delete(member);
    }
}
