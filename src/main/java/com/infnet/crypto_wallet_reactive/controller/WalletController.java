package com.infnet.crypto_wallet_reactive.controller;

import com.infnet.crypto_wallet_reactive.model.Transacao;
import com.infnet.crypto_wallet_reactive.service.WalletService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    private final WalletService service;

    public WalletController(WalletService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Transacao> listar() {
        return service.listarTodas();
    }

    @PostMapping
    public Mono<Transacao> criar(@RequestBody Transacao transacao) {
        return service.criar(transacao);
    }

    // Endpoint especial para provar que o WebClient funciona
    @GetMapping("/btc-price")
    public Mono<String> cotacaoBitcoin() {
        return service.getPrecoBitcoinAtual();
    }
}