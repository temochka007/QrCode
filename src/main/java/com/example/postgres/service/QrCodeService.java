package com.example.postgres.service;

import com.example.postgres.dto.QrCodeInfoDto;
import com.example.postgres.dto.QrCodeResponseDto;
import com.example.postgres.dto.QrCodeUpdateDto;
import com.example.postgres.entity.Member;
import com.example.postgres.entity.QrCode;
import com.example.postgres.exception.*;
import com.example.postgres.repository.MemberRepository;
import com.example.postgres.repository.QrCodeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class QrCodeService {
    private final QrCodeRepository qrCodeRepository;
    private final MemberRepository memberRepository;

    public QrCodeService(QrCodeRepository qrCodeRepository, MemberRepository memberRepository) {
        this.qrCodeRepository = qrCodeRepository;
        this.memberRepository = memberRepository;
    }

     public QrCode findByUuid(UUID uuid){
        QrCode qrCode = qrCodeRepository.findByUuid(uuid)
                .orElseThrow(() -> new QrCodeNotFoundException("Qr Code не найден"));
         return qrCode;
     }

     public QrCode validateQrCode(UUID uuid){
        QrCode qrCode = qrCodeRepository.findByUuid(uuid)
                .orElseThrow(() -> new QrCodeNotFoundException("Qr Code не найден"));
        boolean activeQrCode = qrCode.isActive();
        if(!activeQrCode){
            throw new QrCodeAlreadyUsedException("Qr-код не активен");
        }return qrCode;
     }

     public void deactivateQrCode(QrCode qrCode){
        qrCode.setActive(false);
        qrCodeRepository.save(qrCode);
     }

     public QrCodeResponseDto createQrCode(Long memberId){
         Member member = memberRepository.findById(memberId)
                 .orElseThrow(() -> new MemberNotFoundException("Участник не найден"));
         if(qrCodeRepository.existsByMember_IdAndActive(memberId, true)){
             throw new MemberAlreadyHasActiveQrCodeException("У участника уже есть активный Qr-код");
         }
         QrCode newQrCode = new QrCode(member);
         QrCode savedQrCode = qrCodeRepository.save(newQrCode);
         QrCodeResponseDto responseDto = new QrCodeResponseDto(
                 member.getFirstName(),
                 member.getLastName(),
                 member.getMiddleName(),
                 savedQrCode.getUuid()
         );
         return responseDto;
     }

     @Transactional
      public QrCodeResponseDto replaceQrCode(UUID uuid){
        QrCode qrCode = validateQrCode(uuid);
        Member member = qrCode.getMember();

        deactivateQrCode(qrCode);

        QrCode newActiveQrCode = new QrCode(member);
        QrCode savedQrCode = qrCodeRepository.save(newActiveQrCode);

         QrCodeResponseDto responseDto = new QrCodeResponseDto(
                 member.getFirstName(),
                 member.getLastName(),
                 member.getMiddleName(),
                 savedQrCode.getUuid()
         );
        return responseDto;
      }

      public void deleteQrCode(Long id){
        QrCode qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new QrCodeNotFoundException("Qr-код не найден"));
          if(qrCode.isActive()){
              throw new QrCodeActiveDeletionException("Нельзя удалить активный Qr - код");
          }
        qrCodeRepository.delete(qrCode);

      }

      public QrCodeInfoDto getQrCodeByUuid (Long id){
        QrCode qrCode = qrCodeRepository.findById(id)
                .orElseThrow(() -> new QrCodeNotFoundException("Qr - код не найден"));
        QrCodeInfoDto qrCodeInfoDto = new QrCodeInfoDto(
                qrCode.getId(),
                qrCode.getUuid(),
                qrCode.isActive(),
                qrCode.getMember().getId()
        );
        return qrCodeInfoDto;
      }

      //public void deleteQrCodeByUuid (UUID uuid){
        //QrCode qrCode = qrCodeRepository.findByUuid(uuid)
                //.orElseThrow(() -> new QrCodeNotFoundException("Qr - код не найден"));
        //if(qrCode.isActive()){
           // throw new QrCodeActiveDeletionException("Нельзя удалить активный Qr - код");
        //}
        //qrCodeRepository.delete(qrCode);
      //}

      public QrCodeInfoDto updateQrCode (UUID uuid, QrCodeUpdateDto qrCodeUpdateDto){
        QrCode qrCode = qrCodeRepository.findByUuid(uuid)
                .orElseThrow(() -> new QrCodeNotFoundException("Qr - код не найден"));
        if(!qrCode.isActive()){
            throw new QrCodeAlreadyUsedException("Неактивный Qr - код нельзя обновить");
        }
        Member member = memberRepository.findById(qrCodeUpdateDto.memberId())
                .orElseThrow(() -> new MemberNotFoundException("Участник не найден"));
        qrCode.setMember(member);
        QrCode savedQrCode = qrCodeRepository.save(qrCode);
        return new QrCodeInfoDto(
                savedQrCode.getId(),
                savedQrCode.getUuid(),
                savedQrCode.isActive(),
                savedQrCode.getMember().getId()
        );
      }
}
