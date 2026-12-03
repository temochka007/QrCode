package com.example.postgres.entity;

import com.example.postgres.dto.MemberResponseDto;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "qr_codes")
public class QrCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;


    @Column(name = "qr_code", unique = true, nullable = false)
    private UUID qr_code;

    @Column(name = "active", nullable = false)
    private boolean active;

    protected QrCode(MemberResponseDto member){
    }

    public QrCode(Member member) {
        this.member = member;
        this.active = true;
        this.qr_code = UUID.randomUUID();
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Member getMember() {
        return member;
    }

    public UUID getUuid() {
        return qr_code;
    }

    public Long getId() {
        return id;
    }

    public void setMember(Member member){
        this.member = member;
    }

}
