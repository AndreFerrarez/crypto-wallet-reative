package com.infnet.crypto_wallet_reactive;

import org.springframework.boot.SpringApplication;

public class TestCryptoWalletReactiveApplication {

	public static void main(String[] args) {
		SpringApplication.from(CryptoWalletReactiveApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
