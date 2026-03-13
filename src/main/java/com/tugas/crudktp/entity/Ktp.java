package com.tugas.crudktp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(
        name = "ktp",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_nomorKtp", columnNames = "nomorKtp")
        }
)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ktp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nomorKtp", nullable = false, unique = true, length = 16)
    private String nomorKtp;

    @Column(name = "namaLengkap", nullable = false, length = 100)
    private String namaLengkap;

    @Column(name = "alamat", nullable = false, length = 255)
    private String alamat;

    @Column(name = "tanggalLahir", nullable = false)
    private LocalDate tanggalLahir;

    @Column(name = "jenisKelamin", nullable = false, length = 10)
    private String jenisKelamin;
}