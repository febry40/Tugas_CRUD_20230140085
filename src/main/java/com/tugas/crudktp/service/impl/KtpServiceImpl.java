package com.tugas.crudktp.service.impl;

import com.tugas.crudktp.dto.KtpDto;
import com.tugas.crudktp.entity.Ktp;
import com.tugas.crudktp.mapper.KtpMapper;
import com.tugas.crudktp.repository.KtpRepository;
import com.tugas.crudktp.service.KtpService;
import com.tugas.crudktp.util.ValidationUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class KtpServiceImpl implements KtpService {

    private final KtpRepository ktpRepository;
    private final KtpMapper ktpMapper;

    @Override
    @Transactional
    public KtpDto.Response createKtp(KtpDto.Request request) {
        log.info("Membuat KTP baru dengan nomorKtp: {}", request.getNomorKtp());
        if (ktpRepository.existsByNomorKtp(request.getNomorKtp())) {
            throw ValidationUtil.duplicateNomorKtp(request.getNomorKtp());
        }
        Ktp ktp = ktpMapper.toEntity(request);
        Ktp saved = ktpRepository.save(ktp);
        log.info("KTP berhasil dibuat dengan id: {}", saved.getId());
        return ktpMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<KtpDto.Response> getAllKtp() {
        log.info("Mengambil semua data KTP");
        List<Ktp> ktpList = ktpRepository.findAll();
        return ktpMapper.toResponseList(ktpList);
    }

    @Override
    @Transactional(readOnly = true)
    public KtpDto.Response getKtpById(Integer id) {
        log.info("Mengambil KTP dengan id: {}", id);
        Ktp ktp = ktpRepository.findById(id)
                .orElseThrow(() -> ValidationUtil.ktpNotFound(id));
        return ktpMapper.toResponse(ktp);
    }

    @Override
    @Transactional
    public KtpDto.Response updateKtp(Integer id, KtpDto.Request request) {
        log.info("Memperbarui KTP dengan id: {}", id);
        Ktp ktp = ktpRepository.findById(id)
                .orElseThrow(() -> ValidationUtil.ktpNotFound(id));
        if (ktpRepository.existsByNomorKtpAndIdNot(request.getNomorKtp(), id)) {
            throw ValidationUtil.duplicateNomorKtp(request.getNomorKtp());
        }
        ktpMapper.updateEntityFromRequest(ktp, request);
        Ktp updated = ktpRepository.save(ktp);
        log.info("KTP dengan id: {} berhasil diperbarui", id);
        return ktpMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void deleteKtp(Integer id) {
        log.info("Menghapus KTP dengan id: {}", id);
        if (!ktpRepository.existsById(id)) {
            throw ValidationUtil.ktpNotFound(id);
        }
        ktpRepository.deleteById(id);
        log.info("KTP dengan id: {} berhasil dihapus", id);
    }
}