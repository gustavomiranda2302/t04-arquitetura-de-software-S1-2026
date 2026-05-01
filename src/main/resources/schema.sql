-- ============================================
-- Script SQL - Arquitetura Hexagonal E-commerce
-- Banco: H2 Database (in-memory)
-- ============================================

-- Tabela: Pessoa (Clientes)
CREATE TABLE IF NOT EXISTS tb_pessoa (
    id INTEGER PRIMARY KEY,
    nome_completo VARCHAR(255) NOT NULL,
    cpf VARCHAR(11) NOT NULL UNIQUE,
    data_nascimento DATE NOT NULL,
    email VARCHAR(255) NOT NULL,
    telefone VARCHAR(11) NOT NULL
);

-- Tabela: Produto
CREATE TABLE IF NOT EXISTS tb_produto (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255) NOT NULL,
    estoque INTEGER NOT NULL,
    preco DOUBLE NOT NULL,
    preco_final DOUBLE NOT NULL
);

-- Tabela: Pedido
CREATE TABLE IF NOT EXISTS tb_pedido (
    id UUID PRIMARY KEY,
    pessoa_id INTEGER NOT NULL,
    cep VARCHAR(8) NOT NULL,
    valor_total DOUBLE NOT NULL,
    FOREIGN KEY (pessoa_id) REFERENCES tb_pessoa(id)
);

-- Tabela: Pedido Item (relação N:N entre Pedido e Produto)
CREATE TABLE IF NOT EXISTS tb_pedido_item (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    pedido_id UUID NOT NULL,
    produto_id INTEGER NOT NULL,
    quantidade INTEGER NOT NULL,
    subtotal DOUBLE NOT NULL,
    FOREIGN KEY (pedido_id) REFERENCES tb_pedido(id) ON DELETE CASCADE,
    FOREIGN KEY (produto_id) REFERENCES tb_produto(id)
);

-- Índices para otimização de consultas
CREATE INDEX IF NOT EXISTS idx_pessoa_cpf ON tb_pessoa(cpf);
CREATE INDEX IF NOT EXISTS idx_pessoa_email ON tb_pessoa(email);
CREATE INDEX IF NOT EXISTS idx_pedido_pessoa ON tb_pedido(pessoa_id);
CREATE INDEX IF NOT EXISTS idx_pedido_item_pedido ON tb_pedido_item(pedido_id);
CREATE INDEX IF NOT EXISTS idx_pedido_item_produto ON tb_pedido_item(produto_id);
