-- ============================================
-- Script de Dados de Exemplo (Seed Data)
-- Arquitetura Hexagonal E-commerce
-- ============================================

-- Inserindo Pessoas (Clientes)
INSERT INTO tb_pessoa (id, nome_completo, cpf, data_nascimento, email, telefone) VALUES
(1, 'João da Silva Santos', '12345678901', '1990-05-15', 'joao.silva@email.com', '41987654321'),
(2, 'Maria Oliveira Costa', '98765432100', '1985-08-22', 'maria.oliveira@email.com', '41998877665'),
(3, 'Pedro Henrique Souza', '11122233344', '1995-03-10', 'pedro.souza@email.com', '41976543210'),
(4, 'Ana Carolina Lima', '55566677788', '1992-11-30', 'ana.lima@email.com', '41965432109'),
(5, 'Carlos Eduardo Alves', '99988877766', '1988-07-18', 'carlos.alves@email.com', '41954321098');

-- Inserindo Produtos
INSERT INTO tb_produto (nome, estoque, preco, preco_final) VALUES
('Notebook Dell Inspiron 15', 25, 3499.99, 3299.99),
('Mouse Logitech MX Master 3', 100, 549.90, 499.90),
('Teclado Mecânico Keychron K2', 50, 799.00, 749.00),
('Monitor LG 27 4K', 15, 1899.00, 1799.00),
('Webcam Logitech C920', 40, 449.90, 399.90),
('Headset HyperX Cloud II', 60, 599.00, 549.00),
('SSD Samsung 1TB', 80, 699.00, 649.00),
('Memória RAM 16GB DDR4', 120, 399.00, 359.00),
('Cadeira Gamer DT3 Sports', 20, 1299.00, 1199.00),
('Mesa Para Computador', 30, 899.00, 799.00);

-- Inserindo Pedidos
-- Pedido 1: João da Silva
INSERT INTO tb_pedido (id, pessoa_id, cep, valor_total) VALUES
('550e8400-e29b-41d4-a716-446655440001', 1, '85801010', 4049.88);

INSERT INTO tb_pedido_item (pedido_id, produto_id, quantidade, subtotal) VALUES
('550e8400-e29b-41d4-a716-446655440001', 1, 1, 3299.99),
('550e8400-e29b-41d4-a716-446655440001', 3, 1, 749.00);

-- Pedido 2: Maria Oliveira
INSERT INTO tb_pedido (id, pessoa_id, cep, valor_total) VALUES
('550e8400-e29b-41d4-a716-446655440002', 2, '85802020', 2647.80);

INSERT INTO tb_pedido_item (pedido_id, produto_id, quantidade, subtotal) VALUES
('550e8400-e29b-41d4-a716-446655440002', 4, 1, 1799.00),
('550e8400-e29b-41d4-a716-446655440002', 7, 1, 649.00),
('550e8400-e29b-41d4-a716-446655440002', 2, 1, 499.90);

-- Pedido 3: Pedro Henrique
INSERT INTO tb_pedido (id, pessoa_id, cep, valor_total) VALUES
('550e8400-e29b-41d4-a716-446655440003', 3, '85803030', 1098.00);

INSERT INTO tb_pedido_item (pedido_id, produto_id, quantidade, subtotal) VALUES
('550e8400-e29b-41d4-a716-446655440003', 6, 2, 1098.00);

-- Pedido 4: Ana Carolina
INSERT INTO tb_pedido (id, pessoa_id, cep, valor_total) VALUES
('550e8400-e29b-41d4-a716-446655440004', 4, '85804040', 2357.00);

INSERT INTO tb_pedido_item (pedido_id, produto_id, quantidade, subtotal) VALUES
('550e8400-e29b-41d4-a716-446655440004', 9, 1, 1199.00),
('550e8400-e29b-41d4-a716-446655440004', 10, 1, 799.00),
('550e8400-e29b-41d4-a716-446655440004', 8, 1, 359.00);

-- Pedido 5: Carlos Eduardo (pedido grande)
INSERT INTO tb_pedido (id, pessoa_id, cep, valor_total) VALUES
('550e8400-e29b-41d4-a716-446655440005', 5, '85805050', 8196.89);

INSERT INTO tb_pedido_item (pedido_id, produto_id, quantidade, subtotal) VALUES
('550e8400-e29b-41d4-a716-446655440005', 1, 2, 6599.98),
('550e8400-e29b-41d4-a716-446655440005', 2, 1, 499.90),
('550e8400-e29b-41d4-a716-446655440005', 5, 2, 799.80),
('550e8400-e29b-41d4-a716-446655440005', 8, 1, 359.00);
