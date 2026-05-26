package com.wallet.blockchainwallet.service;

import com.wallet.blockchainwallet.blockchain.HashUtil;
import com.wallet.blockchainwallet.model.FirmaRequest;

import org.springframework.stereotype.Service;

import com.wallet.blockchainwallet.model.FirmaDigital;
import com.wallet.blockchainwallet.repository.FirmaDigitalRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class FirmaService {

    @Autowired
    private FirmaDigitalRepository firmaDigitalRepository;

    public Map<String, String> firmarDocumento(
            FirmaRequest request
    ){

        String timestamp =
                LocalDateTime.now().toString();

        String contenidoFirma =
                request.getDocumento()
                        + request.getWalletId()
                        + timestamp;

        String firmaDigital =
                HashUtil.sha256(contenidoFirma);

        FirmaDigital firma = new FirmaDigital();

        firma.setDocumento(
                request.getDocumento()
        );

        firma.setWalletId(
                request.getWalletId()
        );

        firma.setFirmaDigital(
                firmaDigital
        );

        firma.setTimestamp(
                timestamp
        );

        firmaDigitalRepository.save(firma);

        Map<String, String> respuesta =
                new HashMap<>();

        respuesta.put(
                "documento",
                request.getDocumento()
        );

        respuesta.put(
                "walletId",
                request.getWalletId()
        );

        respuesta.put(
                "timestamp",
                timestamp
        );

        respuesta.put(
                "firmaDigital",
                firmaDigital
        );

        return respuesta;
    }
}