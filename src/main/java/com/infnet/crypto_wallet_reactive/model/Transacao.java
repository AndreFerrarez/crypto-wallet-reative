package com.infnet.crypto_wallet_reactive.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Table("transacao") // Nome da tabela que no Flyway
public class Transacao {
    @Id
    private Long id;
    private String tipo; // DEPOSITO ou SAQUE
    private BigDecimal valor;
    private String moeda; // BTC, ETH, BRL
    private LocalDateTime dataHora;
}