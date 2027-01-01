CREATE TABLE produto (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    nome NVARCHAR(255) NOT NULL,
    preco NUMERIC(10,2) NOT NULL,
    CONSTRAINT ck_produto_preco CHECK (preco > 0)
);

CREATE TABLE variacao (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    produto_id BIGINT NOT NULL,
    cor NVARCHAR(100) NOT NULL,
    tamanho VARCHAR(2) NOT NULL,
    disponivel INT NOT NULL,
    reservado INT NOT NULL,
    CONSTRAINT fk_variacao_produto FOREIGN KEY (produto_id) REFERENCES produto (id),
    CONSTRAINT uk_variacao UNIQUE (produto_id, cor, tamanho),
    CONSTRAINT ck_variacao_saldo CHECK (disponivel >= 0 AND reservado >= 0)
);