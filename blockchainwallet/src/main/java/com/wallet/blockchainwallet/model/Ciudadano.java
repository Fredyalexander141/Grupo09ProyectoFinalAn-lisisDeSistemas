package com.wallet.blockchainwallet.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Ciudadano {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(unique = true)
    private String dpi;

    private String hashBiometrico;

    private String walletId;
}