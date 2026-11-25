package com.example.postgres.controller;

import com.example.postgres.dto.MemberRequestDto;
import com.example.postgres.dto.MemberResponseDto;
import com.example.postgres.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    public MemberResponseDto createMember(@RequestBody MemberRequestDto memberRequestDto){
        return memberService.save(memberRequestDto);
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
}
