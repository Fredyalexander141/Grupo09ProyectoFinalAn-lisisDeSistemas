package com.wallet.blochchainwallet.repository;

import com.wallet.blockchainwallet.model.Ciudadano;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CiudadanoRepository extends JpaRepository<Ciudadano, Long> {

    boolean existsByDpi(String dpi);

}