package com.wallet.blockchainwallet.repository;

import com.wallet.blockchainwallet.model.Ciudadano;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CiudadanoRepository extends JpaRepository<Ciudadano, Long> {

    boolean existsByDpi(String dpi);

}