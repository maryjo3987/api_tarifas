CREATE TABLE tabela_tarifaria (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    data_vigencia DATE NOT NULL,
    ativa BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE tarifa_categoria (
    id BIGSERIAL PRIMARY KEY,
    categoria VARCHAR(50) NOT NULL,
    tabela_tarifaria_id BIGINT NOT NULL,
    CONSTRAINT fk_tarifa_categoria_tabela
        FOREIGN KEY (tabela_tarifaria_id)
        REFERENCES tabela_tarifaria(id)
);

CREATE TABLE faixa_consumo (
    id BIGSERIAL PRIMARY KEY,
    limite_inferior INTEGER NOT NULL,
    limite_superior INTEGER,
    valor DECIMAL(10,2) NOT NULL,
    tarifa_categoria_id BIGINT NOT NULL,
    CONSTRAINT fk_faixa_tarifa_categoria
        FOREIGN KEY (tarifa_categoria_id)
        REFERENCES tarifa_categoria(id)
);




