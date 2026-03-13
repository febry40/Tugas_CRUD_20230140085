package com.tugas.crudktp.service;

import com.tugas.crudktp.dto.KtpDto;
import java.util.List;

public interface KtpService {

    KtpDto.Response createKtp(KtpDto.Request request);

    List<KtpDto.Response> getAllKtp();

    KtpDto.Response getKtpById(Integer id);

    KtpDto.Response updateKtp(Integer id, KtpDto.Request request);

    void deleteKtp(Integer id);
}