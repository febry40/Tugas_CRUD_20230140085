package com.tugas.crudktp.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

public class KtpDto {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {

        @NotBlank(message = "Nomor KTP tidak boleh kosong")
        @Size(min = 16, max = 16, message = "Nomor KTP harus terdiri dari 16 digit")
        @Pattern(regexp = "\\d{16}", message = "Nomor KTP hanya boleh berisi angka (16 digit)")
        private String nomorKtp;

        @NotBlank(message = "Nama Lengkap tidak boleh kosong")
        @Size(max = 100, message = "Nama Lengkap maksimal 100 karakter")
        private String namaLengkap;

        @NotBlank(message = "Alamat tidak boleh kosong")
        @Size(max = 255, message = "Alamat maksimal 255 karakter")
        private String alamat;

        @NotNull(message = "Tanggal Lahir tidak boleh kosong")
        @JsonFormat(pattern = "yyyy-MM-dd")
        private LocalDate tanggalLahir;

        @NotBlank(message = "Jenis Kelamin tidak boleh kosong")
        @Pattern(
                regexp = "Laki-laki|Perempuan",
                message = "Jenis Kelamin harus 'Laki-laki' atau 'Perempuan'"
        )
        private String jenisKelamin;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Response {

        private Integer id;
        private String nomorKtp;
        private String namaLengkap;
        private String alamat;

        @JsonFormat(pattern = "yyyy-MM-dd")
        private LocalDate tanggalLahir;

        private String jenisKelamin;
    }
}