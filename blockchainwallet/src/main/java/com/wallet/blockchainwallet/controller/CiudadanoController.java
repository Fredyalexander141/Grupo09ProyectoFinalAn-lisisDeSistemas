package com.wallet.blockchainwallet.controller;

import com.wallet.blockchainwallet.model.RegistroRequest;
import com.wallet.blockchainwallet.service.CiudadanoService;
import com.wallet.blockchainwallet.model.FirmaRequest;
import com.wallet.blockchainwallet.service.FirmaService;
import com.wallet.blockchainwallet.service.BlockchainService;
import com.wallet.blockchainwallet.repository.CiudadanoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class CiudadanoController {

    @Autowired
    private CiudadanoService ciudadanoService;

    @Autowired
    private BlockchainService blockchainService;

    @Autowired
    private CiudadanoRepository ciudadanoRepository;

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

    @GetMapping("/stats")
    public Map<String, Integer> obtenerEstadisticas(){

        Map<String, Integer> stats = new HashMap<>();

        stats.put(
                "ciudadanos",
                ciudadanoRepository.findAll().size()
        );

        stats.put(
                "bloques",
                blockchainService.getBlockchain().size()
        );

        return stats;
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