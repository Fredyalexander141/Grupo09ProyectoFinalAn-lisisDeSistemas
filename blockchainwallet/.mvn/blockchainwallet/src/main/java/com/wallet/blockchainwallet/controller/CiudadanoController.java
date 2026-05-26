package com.wallet.blockchainwallet.controller;

import com.wallet.blockchainwallet.model.RegistroRequest;
import com.wallet.blockchainwallet.service.CiudadanoService;
import com.wallet.blockchainwallet.model.FirmaRequest;
import com.wallet.blockchainwallet.service.FirmaService;
import com.wallet.blockchainwallet.service.BlockchainService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class CiudadanoController {

    @Autowired
    private CiudadanoService ciudadanoService;

    @Autowired
    private BlockchainService blockchainService;

    @PostMapping("/registro")
    public Object registrar(
            @RequestBody RegistroRequest request
    ) {

        return ciudadanoService.registrarCiudadano(request);
    }

    @GetMapping("/blockchain")
    public Object obtenerBlockchain() {
        return blockchainService.getBlockchain();
    }

    @Autowired
    private FirmaService firmaService;

    @PostMapping("/firmar")
    public Object firmarDocumento(
            @RequestBody FirmaRequest request
    ){

        return firmaService.firmarDocumento(request);
    }
}