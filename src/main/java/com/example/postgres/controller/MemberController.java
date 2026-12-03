package com.example.postgres.controller;

import com.example.postgres.dto.MemberRequestDto;
import com.example.postgres.dto.MemberResponseDto;
import com.example.postgres.dto.QrCodeResponseDto;
import com.example.postgres.entity.Member;
import com.example.postgres.service.MemberService;
import com.example.postgres.service.QrCodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/members")
public class MemberController {

    private final MemberService memberService;
    private final QrCodeService qrCodeService;

    public MemberController(MemberService memberService, QrCodeService qrCodeService) {
        this.memberService = memberService;
        this.qrCodeService = qrCodeService;
    }

    @PostMapping
    public ResponseEntity<Void> createMember(@RequestBody MemberRequestDto memberRequestDto){
        memberService.save(memberRequestDto);
        return ResponseEntity.status(201).build();
    }
    @GetMapping("/{id}")
    public MemberResponseDto getMember(@PathVariable Long id){
        return memberService.getById(id);
    }
    @PutMapping("/{id}")
    public MemberResponseDto putMember(@PathVariable Long id,@RequestBody MemberRequestDto updatedMemberRequestDto){
        return memberService.update(id, updatedMemberRequestDto);
    }
    @GetMapping
    public List<MemberResponseDto> getAllMembers(){
        return memberService.getAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id){
        memberService.deleteMember(id);
        return ResponseEntity.status(204).build();
    }

    @PostMapping("/{memberId}/qr-codes")
    public QrCodeResponseDto postQrCodeForMember (@PathVariable Long memberId){
        return qrCodeService.createQrCode(memberId);
    }
}
