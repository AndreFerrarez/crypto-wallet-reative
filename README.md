# Crypto Wallet API (Reactive Implementation) 🚀

Este projeto é uma API RESTful desenvolvida com **Spring WebFlux** para gerenciamento de transações de criptomoedas. 
O objetivo principal foi implementar uma arquitetura **não-bloqueante (reativa)**, garantindo alta performance e 
escalabilidade, atendendo aos requisitos da disciplina de Engenharia de Software.

## 🛠 Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3.x (WebFlux)** - Servidor Reativo (Netty)
* **Spring Data R2DBC** - Persistência Reativa
* **PostgreSQL** - Banco de Dados
* **Flyway** - Migração e Versionamento de Banco de Dados
* **WebClient** - Cliente HTTP Não-bloqueante (Consumo de API Externa)
* **Testcontainers** - Testes de Integração com Docker
* **Docker & Kubernetes** - Containerização e Orquestração

---

## ⚙️ Pré-requisitos

* Java 17+
* Maven
* Docker & Docker Compose (Obrigatório para rodar o banco)

---

## ▶️ Como Rodar o Projeto

### 1. Subir a Infraestrutura (Banco de Dados)
O projeto utiliza um banco PostgreSQL rodando em Docker. Na raiz do projeto, execute:

```bash
docker-compose up -d
```

## 2. Iniciar a Aplicação
Com o banco rodando, inicie a aplicação via Maven:

```bash
mvn spring-boot:run
```

## Como Testar (Endpoints)
Você pode testar via Navegador, Postman ou cURL.

### 1. Consultar Preço do Bitcoin (WebClient)
Este endpoint demonstra o uso do WebClient conectando-se à API externa da CoinGecko de forma reativa.

* **Método:** `GET`
* **URL:** `http://localhost:8080/wallet/btc-price`
* **Resposta Esperada:**

```json
{"bitcoin":{"usd":98000}}
```


### 3. Criar uma Transação (R2DBC + Flyway)
Persiste uma transação no banco PostgreSQL de forma assíncrona.

* **Método:** `POST`
* **URL:** `http://localhost:8080/wallet`
* **Body (JSON):**

```json
{
  "tipo": "DEPOSITO",
  "valor": 1.5,
  "moeda": "BTC"
}
```

### 4. Listar Transações

* **Método:** `GET`
* **URL:** `http://localhost:8080/wallet`


## ✅ Executando Testes Automatizados (Testcontainers)
O projeto conta com testes de integração que sobem um container PostgreSQL isolado automaticamente para validar o funcionamento real do sistema.

```bash
mvn test
```

O teste WalletIntegrationTest irá:

Subir um Docker do Postgres (via Testcontainers).

Rodar as migrações do Flyway.

Criar e buscar uma transação para validar o fluxo completo de persistência reativa.


### Docker e Kubernetes
Gerar Imagem Docker

```bash
mvn clean package -DskipTests
docker build -t minha-wallet:latest .
```



### Autor
Desenvolvido por Andre A. Ferrarez