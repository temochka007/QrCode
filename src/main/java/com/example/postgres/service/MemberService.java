package com.example.postgres.service;

import com.example.postgres.dto.MemberRequestDto;
import com.example.postgres.dto.MemberResponseDto;
import com.example.postgres.entity.Member;
import com.example.postgres.exception.MemberHasQrCodesException;
import com.example.postgres.exception.MemberNotFoundException;
import com.example.postgres.repository.MemberRepository;
import com.example.postgres.repository.QrCodeRepository;
import jakarta.transaction.Transactional;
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

    private MemberResponseDto entityToResponseDto(Member member){
        return new MemberResponseDto(
                member.getId(),
                member.getFirstName(),
                member.getLastName(),
                member.getMiddleName()
        );
    }


    public MemberResponseDto save(MemberRequestDto memberRequestDto){
        Member member = new Member(
        memberRequestDto.firstName(),
        memberRequestDto.lastName(),
        memberRequestDto.middleName());

        Member savedMember = memberRepository.save(member);

        return entityToResponseDto(savedMember);
    }

    public MemberResponseDto getById(Long id){
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("Участник не найден"));
        return entityToResponseDto(member);
    }

    public List<MemberResponseDto> getAll(){
        return memberRepository.findAll()
                .stream().map(this::entityToResponseDto)
                .toList();
    }

    public MemberResponseDto update (Long id, MemberRequestDto updatedMember){
        Member member =  memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("Участник не найден"));

        member.setFirstName(updatedMember.firstName());
        member.setLastName(updatedMember.lastName());
        member.setMiddleName(updatedMember.middleName());

        Member savedMember = memberRepository.save(member);

        return entityToResponseDto(savedMember);
    }

    public boolean existsById(Long id){
        boolean exists = memberRepository.existsById(id);

        return exists;
    }

    @Transactional
    public void deleteMember(Long id){
        Member member = memberRepository.findWithQrCodesById(id)
                .orElseThrow(() -> new MemberNotFoundException("Участник не найден"));
        if(!member.getQrCodes().isEmpty()){
            throw new MemberHasQrCodesException("Нельзя удалить участника - у него есть Qr - код");
        }
        memberRepository.delete(member);
    }
}
