-- Massa de desenvolvimento. Documentos e senhas são placeholders; não usar em produção.

INSERT INTO tb_endereco (id, rua, numero, cidade, uf, cep) VALUES
(1, 'Av. Paulista', '1000', 'São Paulo', 'SP', '01310100'),
(2, 'Rua das Flores', '250', 'Curitiba', 'PR', '80020090'),
(3, 'Av. Atlântica', '1702', 'Rio de Janeiro', 'RJ', '22021001'),
(4, 'Rua da Bahia', '1148', 'Belo Horizonte', 'MG', '30160011'),
(5, 'Rua Oscar Freire', '379', 'São Paulo', 'SP', '01426001'),
(6, 'Av. Beira Mar', '3000', 'Fortaleza', 'CE', '60165121');

INSERT INTO tb_usuario (id, nome, email, senha, ativo) VALUES
(1, 'Administrador', 'admin@arch.com', '!SEED-LOGIN-DISABLED!', TRUE),
(2, 'Carlos Gerente', 'carlos@arch.com', '!SEED-LOGIN-DISABLED!', TRUE),
(3, 'Fernanda Gerente', 'fernanda@arch.com', '!SEED-LOGIN-DISABLED!', TRUE),
(4, 'Ana Souza', 'ana.souza@email.com', '!SEED-LOGIN-DISABLED!', TRUE),
(5, 'Bruno Lima', 'bruno.lima@email.com', '!SEED-LOGIN-DISABLED!', TRUE),
(6, 'Studio Design', 'contato@studio.com', '!SEED-LOGIN-DISABLED!', FALSE);

INSERT INTO tb_admin (id) VALUES (1);
INSERT INTO tb_gerente (id) VALUES (2), (3);

INSERT INTO tb_loja (id, nome, cnpj, email, endereco_id, ativo) VALUES
(1, 'Arch Paulista', '11222333000181', 'paulista@arch.com', 1, TRUE),
(2, 'Arch Curitiba', '22333444000192', 'curitiba@arch.com', 2, TRUE),
(3, 'Arch Rio', '33444555000103', 'rio@arch.com', 3, FALSE);

INSERT INTO tb_gerente_loja (gerente_id, loja_id) VALUES
(2, 1),
(2, 2),
(3, 3);

-- Documentos deliberadamente fictícios para fixtures locais.
INSERT INTO tb_especificador
    (id, tipo_documento, documento, telefone, data_de_nascimento, endereco_id, escritorio, categoria)
VALUES
(4, 'CPF', '00000000000', '(11) 99999-1111', '1990-05-12', 4, 'Souza Arquitetura', 'PREMIUM'),
(5, 'CPF', '11111111111', '(41) 98888-2222', '1985-11-30', 5, 'Lima Interiores', 'CLASSIC'),
(6, 'CNPJ', '00000000000000', '(85) 97777-3333', NULL, 6, 'Studio Design Ltda', 'EXCLUSIVE');

-- valores líquidos, multiplicadores e pontos calculados para congelar a regra usada.
INSERT INTO tb_contrato
    (id, codigo, valor_bruto, retencao, desconto, valor_liquido, multiplicador, pontos,
     data_venda, numero_pedido, loja_id, especificador_id, gerente_id, status,
     data_criacao, ultima_alteracao, data_aprovacao)
VALUES
(1, 'CON-2026-000001', 15000.00, 1500.00, 500.00, 13000.00, 1.10, 14300,
 '2026-10-01', '1001', 1, 4, 2, 'APROVADO',
 '2026-10-01 10:00:00', '2026-10-02 09:00:00', '2026-10-02 09:00:00'),
(2, 'CON-2026-000002', 8200.50, 820.05, 0.00, 7380.45, 1.00, 7380,
 '2026-10-15', '1002', 2, 5, 2, 'PENDENTE',
 '2026-10-15 14:30:00', '2026-10-15 14:30:00', NULL),
(3, 'CON-2026-000003', 32000.00, 3200.00, 2000.00, 26800.00, 1.20, 32160,
 '2026-11-03', '1003', 3, 6, 3, 'CANCELADO',
 '2026-11-03 11:15:00', '2026-11-05 16:00:00', NULL),
(4, 'CON-2026-000004', 4750.00, 475.00, 250.00, 4025.00, 1.10, 4427,
 '2026-11-10', '1004', 1, 4, 2, 'PENDENTE',
 '2026-11-10 09:45:00', '2026-11-10 09:45:00', NULL);

-- Os pontos antigos eram apenas flags sem quantidade nem contrato de origem.
-- O lote abaixo substitui isso por pontos derivados do contrato aprovado.
INSERT INTO tb_lote_pontos (id, contrato_id, pontos_totais, aprovado_em, expira_em)
VALUES (1, 1, 14300, '2026-10-02 09:00:00', '2029-10-02 09:00:00');

-- IDs de fixture ficam reservados até 99; novos registros começam em 100.
ALTER TABLE tb_endereco ALTER COLUMN id RESTART WITH 100;
ALTER TABLE tb_usuario ALTER COLUMN id RESTART WITH 100;
ALTER TABLE tb_loja ALTER COLUMN id RESTART WITH 100;
ALTER TABLE tb_contrato ALTER COLUMN id RESTART WITH 100;
ALTER TABLE tb_lote_pontos ALTER COLUMN id RESTART WITH 100;
