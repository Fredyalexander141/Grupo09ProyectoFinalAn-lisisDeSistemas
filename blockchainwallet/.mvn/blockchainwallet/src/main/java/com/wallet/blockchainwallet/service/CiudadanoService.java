package com.wallet.blockchainwallet.service;

import com.wallet.blockchainwallet.blockchain.HashUtil;
import com.wallet.blockchainwallet.blockchain.Block;
import com.wallet.blockchainwallet.model.Ciudadano;
import com.wallet.blockchainwallet.model.RegistroRequest;
import com.wallet.blockchainwallet.repository.CiudadanoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CiudadanoService {

    @Autowired
    private CiudadanoRepository ciudadanoRepository;

    @Autowired
    private BlockchainService blockchainService;

    public Object registrarCiudadano(RegistroRequest request) {

        if (ciudadanoRepository.existsByDpi(request.getDpi())) {
            return "ERROR: DPI ya registrado";
        }

        String hashBiometrico = HashUtil.sha256(
                request.getBiometria()
        );

        String walletId = UUID.randomUUID().toString();

        Ciudadano ciudadano = new Ciudadano();

        ciudadano.setNombre(request.getNombre());
        ciudadano.setDpi(request.getDpi());
        ciudadano.setHashBiometrico(hashBiometrico);
        ciudadano.setWalletId(walletId);

        ciudadanoRepository.save(ciudadano);

        Block block = blockchainService.addBlock(
                ciudadano.getNombre() +
                        ciudadano.getDpi() +
                        ciudadano.getHashBiometrico()
        );

        return block;
    }
}