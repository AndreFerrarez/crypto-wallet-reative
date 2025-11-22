package com.infnet.crypto_wallet_reactive.service;

import com.infnet.crypto_wallet_reactive.model.Transacao;
import com.infnet.crypto_wallet_reactive.repository.TransacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class WalletService {

    private final TransacaoRepository repository;
    private final WebClient webClient;

    public WalletService(TransacaoRepository repository, WebClient.Builder webClientBuilder) {
        this.repository = repository;
        // Configura o WebClient para bater numa API externa
        this.webClient = webClientBuilder.baseUrl("https://api.coingecko.com/api/v3").build();
    }

    // 1. Listar transações (Flux = muitos itens)
    public Flux<Transacao> listarTodas() {
        return repository.findAll();
    }

    // 2. Criar transação (Mono = um item)
    public Mono<Transacao> criar(Transacao t) {
        t.setDataHora(LocalDateTime.now());
        return repository.save(t);
    }

    // 3. REQUISITO: Chamada Externa com WebClient
    // Busca o preço do Bitcoin em Dólar agora
    public Mono<String> getPrecoBitcoinAtual() {
        return this.webClient.get()
                .uri("/simple/price?ids=bitcoin&vs_currencies=usd")
                .retrieve()
                .bodyToMono(String.class); // Retorna o JSON cru como String
    }
}