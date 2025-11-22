CREATE TABLE transacao (
                           id SERIAL PRIMARY KEY,
                           tipo VARCHAR(20) NOT NULL,
                           valor DECIMAL(19, 2) NOT NULL,
                           moeda VARCHAR(10) NOT NULL,
                           data_hora TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);