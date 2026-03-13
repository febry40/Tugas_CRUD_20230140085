package com.tugas.crudktp.util;

import com.tugas.crudktp.exception.DuplicateNomorKtpException;
import com.tugas.crudktp.exception.KtpNotFoundException;

public class ValidationUtil {

    private ValidationUtil() {
        // Utility class
    }

    public static KtpNotFoundException ktpNotFound(Integer id) {
        return new KtpNotFoundException(
                "Data KTP dengan ID " + id + " tidak ditemukan."
        );
    }

    public static DuplicateNomorKtpException duplicateNomorKtp(String nomorKtp) {
        return new DuplicateNomorKtpException(
                "Nomor KTP " + nomorKtp + " sudah terdaftar dalam sistem."
        );
    }
}