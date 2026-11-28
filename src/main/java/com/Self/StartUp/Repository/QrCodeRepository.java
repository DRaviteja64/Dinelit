package com.Self.StartUp.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Self.StartUp.Entity.QrCode;

@Repository
public interface QrCodeRepository extends JpaRepository<QrCode, Long> {

    Optional<QrCode> findByQrTokenAndIsActiveTrue(String qrToken);

    Optional<QrCode> findByTable_TableId(Long tableId);
}