package com.tugas.crudktp.controller;

import com.tugas.crudktp.dto.KtpDto;
import com.tugas.crudktp.model.ApiResponse;
import com.tugas.crudktp.service.KtpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/ktp")
@RequiredArgsConstructor
public class KtpController {

    private final KtpService ktpService;

    @PostMapping
    public ResponseEntity<ApiResponse<KtpDto.Response>> createKtp(
            @Valid @RequestBody KtpDto.Request request) {
        log.info("POST /ktp - Menambah KTP baru: {}", request.getNomorKtp());
        KtpDto.Response response = ktpService.createKtp(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Data KTP berhasil ditambahkan.", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<KtpDto.Response>>> getAllKtp() {
        log.info("GET /ktp - Mengambil semua data KTP");
        List<KtpDto.Response> responseList = ktpService.getAllKtp();
        return ResponseEntity.ok(
                ApiResponse.success("Data KTP berhasil diambil.", responseList)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<KtpDto.Response>> getKtpById(
            @PathVariable Integer id) {
        log.info("GET /ktp/{} - Mengambil data KTP by id", id);
        KtpDto.Response response = ktpService.getKtpById(id);
        return ResponseEntity.ok(
                ApiResponse.success("Data KTP ditemukan.", response)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<KtpDto.Response>> updateKtp(
            @PathVariable Integer id,
            @Valid @RequestBody KtpDto.Request request) {
        log.info("PUT /ktp/{} - Memperbarui data KTP", id);
        KtpDto.Response response = ktpService.updateKtp(id, request);
        return ResponseEntity.ok(
                ApiResponse.success("Data KTP berhasil diperbarui.", response)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteKtp(
            @PathVariable Integer id) {
        log.info("DELETE /ktp/{} - Menghapus data KTP", id);
        ktpService.deleteKtp(id);
        return ResponseEntity.ok(
                ApiResponse.success("Data KTP berhasil dihapus.")
        );
    }
}