package com.example.postgres.controller;

import com.example.postgres.dto.QrCodeInfoDto;
import com.example.postgres.dto.QrCodeResponseDto;
import com.example.postgres.dto.QrCodeUpdateDto;
import com.example.postgres.service.QrCodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/qr-codes")
public class QrCodeController {
    private final QrCodeService qrCodeService;

    public QrCodeController(QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }
    @PostMapping("/{qr}/replace")
    public QrCodeResponseDto replaceQrCode(@PathVariable UUID uuid){
       return qrCodeService.replaceQrCode(uuid);
    }

    //@PostMapping("/members/{memberId}")
    //public QrCodeResponseDto postQrCode(@PathVariable Long memberId){
        //return qrCodeService.createQrCode(memberId);
    //}

    @DeleteMapping("/{qr}")
    public ResponseEntity<Void> deleteQrCode(@PathVariable Long id){
        qrCodeService.deleteQrCode(id);
        return ResponseEntity.status(204).build();
    }

    @GetMapping("/{qr}")
    public QrCodeInfoDto qrCodeGetInfo (@PathVariable Long id){
        return qrCodeService.getQrCodeByUuid(id);
    }

    //@DeleteMapping("/{qr}")
    //public ResponseEntity<Void> deleteQrCodeByUuid (@PathVariable UUID uuid){
        //qrCodeService.deleteQrCodeByUuid(uuid);
        //return ResponseEntity.status(204).build();
    //}

    @PutMapping("/{qr}")
    public QrCodeInfoDto qrCodeUpdateForMember (@PathVariable UUID uuid, @RequestBody QrCodeUpdateDto qrCodeUpdateDto){
        return qrCodeService.updateQrCode(uuid, qrCodeUpdateDto);
    }
}
