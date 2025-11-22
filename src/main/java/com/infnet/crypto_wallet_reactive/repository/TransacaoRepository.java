package com.infnet.crypto_wallet_reactive.repository;

import com.infnet.crypto_wallet_reactive.model.Transacao;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransacaoRepository extends R2dbcRepository<Transacao, Long> {
    // O R2DBC já nos dá o findAll() e save() reativos de graça!
}