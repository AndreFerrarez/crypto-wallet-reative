package com.infnet.crypto_wallet_reactive;

import com.infnet.crypto_wallet_reactive.model.Transacao;
import com.infnet.crypto_wallet_reactive.repository.TransacaoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

@SpringBootTest
@Testcontainers // 1. Diz ao Spring para gerenciar containers Docker
class WalletIntegrationTest {

    // 2. Define que queremos um PostgreSQL específico para teste
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    // 3. Sobrescreve as configurações do application.properties para usar esse banco de teste
    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.r2dbc.url", () -> "r2dbc:postgresql://" + postgres.getHost() + ":" + postgres.getFirstMappedPort() + "/" + postgres.getDatabaseName());
        registry.add("spring.r2dbc.username", postgres::getUsername);
        registry.add("spring.r2dbc.password", postgres::getPassword);
        registry.add("spring.flyway.url", postgres::getJdbcUrl);
        registry.add("spring.flyway.user", postgres::getUsername);
        registry.add("spring.flyway.password", postgres::getPassword);
    }

    @Autowired
    private TransacaoRepository repository;

    @Test
    void deveSalvarRecuperarTransacao() {
        // Cenario: Criar uma transação
        Transacao novaTransacao = new Transacao();
        novaTransacao.setTipo("DEPOSITO");
        novaTransacao.setMoeda("BTC");
        novaTransacao.setValor(new BigDecimal("0.5"));

        // Ação: Salvar no banco
        Mono<Transacao> saveMono = repository.save(novaTransacao);

        // Verificação (Reativa): Usa StepVerifier para conferir se salvou
        StepVerifier.create(saveMono)
                .expectNextMatches(t -> t.getId() != null && t.getValor().equals(new BigDecimal("0.5")))
                .verifyComplete();
    }
}