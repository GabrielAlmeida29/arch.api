-- =====================================================================
-- Dados iniciais (executado automaticamente a cada start da aplicação)
-- Requer: spring.jpa.defer-datasource-initialization=true
-- =====================================================================

-- ---------- ENDEREÇOS ----------
INSERT INTO tb_endereco (id, rua, numero, cidade, uf, cep) VALUES
(1, 'Av. Paulista',            '1000', 'São Paulo',      'SP', '01310-100'),
(2, 'Rua das Flores',          '250',  'Curitiba',       'PR', '80020-090'),
(3, 'Av. Atlântica',           '1702', 'Rio de Janeiro', 'RJ', '22021-001'),
(4, 'Rua da Bahia',            '1148', 'Belo Horizonte', 'MG', '30160-011'),
(5, 'Rua Oscar Freire',        '379',  'São Paulo',      'SP', '01426-001'),
(6, 'Av. Beira Mar',           '3000', 'Fortaleza',      'CE', '60165-121');

-- ---------- LOJAS ----------
INSERT INTO tb_loja (id, nome, cnpj, email, endereco_id, status) VALUES
(1, 'Arch Paulista', '11.222.333/0001-81', 'paulista@arch.com', 1, TRUE),
(2, 'Arch Curitiba', '22.333.444/0001-92', 'curitiba@arch.com', 2, TRUE),
(3, 'Arch Rio',      '33.444.555/0001-03', 'rio@arch.com',      3, FALSE);

-- ---------- USUÁRIOS (tabela base - herança JOINED) ----------
INSERT INTO tb_usuario (id, nome, email, senha, ativo) VALUES
(1, 'Administrador',   'admin@arch.com',         'admin123',  TRUE),
(2, 'Carlos Gerente',  'carlos@arch.com',        'senha123',  TRUE),
(3, 'Fernanda Gerente','fernanda@arch.com',      'senha123',  TRUE),
(4, 'Ana Souza',       'ana.souza@email.com',    'senha123',  TRUE),
(5, 'Bruno Lima',      'bruno.lima@email.com',   'senha123',  TRUE),
(6, 'Studio Design',   'contato@studio.com',     'senha123',  FALSE);

-- ---------- ADMIN ----------
INSERT INTO tb_admin (id) VALUES (1);

-- ---------- GERENTES ----------
INSERT INTO tb_gerente (id) VALUES (2), (3);

INSERT INTO tb_gerente_loja (gerente_id, lojas_id) VALUES
(2, 1),
(2, 2),
(3, 3);

-- ---------- ESPECIFICADORES ----------
INSERT INTO tb_especificador (id, tipo_documento, telefone, data_de_nascimento, endereco_id, escritorio, categoria) VALUES
(4, 'CPF',  '(11) 99999-1111', '1990-05-12', 4, 'Souza Arquitetura',  'PREMIUM'),
(5, 'CPF',  '(41) 98888-2222', '1985-11-30', 5, 'Lima Interiores',    'CLASSIC'),
(6, 'CNPJ', '(85) 97777-3333', NULL,         6, 'Studio Design Ltda', 'EXCLUSIVE');

-- ---------- CONTRATOS ----------
INSERT INTO tb_contrato (id, valor_bruto, retencao, desconto, data_venda, numero_pedido,
                         loja_id, especificador_id, gerente_id, status,
                         data_criacao, ultima_alteracao, data_aprovacao) VALUES
(1, 15000.00, 1500.00, 500.00, '2026-10-01', 1001, 1, 4, 2, 'APROVADO',
    '2026-10-01 10:00:00', '2026-10-02 09:00:00', '2026-10-02 09:00:00'),
(2,  8200.50,  820.05,   0.00, '2026-10-15', 1002, 2, 5, 2, 'PENDENTE',
    '2026-10-15 14:30:00', '2026-10-15 14:30:00', NULL),
(3, 32000.00, 3200.00, 2000.00, '2026-11-03', 1003, 3, 6, 3, 'CANCELADO',
    '2026-11-03 11:15:00', '2026-11-05 16:00:00', NULL),
(4,  4750.00,  475.00, 250.00, '2026-11-10', 1004, 1, 4, 2, 'PENDENTE',
    '2026-11-10 09:45:00', '2026-11-10 09:45:00', NULL);

-- ---------- PONTOS ----------
INSERT INTO tb_ponto (id, ativo, especificador_id) VALUES
(1, TRUE,  4),
(2, TRUE,  4),
(3, FALSE, 5),
(4, TRUE,  6);

-- ---------------------------------------------------------------------
-- Ajusta os contadores de IDENTITY para não colidir com os IDs fixos acima
-- quando novos registros forem criados pela API
-- ---------------------------------------------------------------------
ALTER TABLE tb_endereco ALTER COLUMN id RESTART WITH 100;
ALTER TABLE tb_loja     ALTER COLUMN id RESTART WITH 100;
ALTER TABLE tb_usuario  ALTER COLUMN id RESTART WITH 100;
ALTER TABLE tb_contrato ALTER COLUMN id RESTART WITH 100;
ALTER TABLE tb_ponto    ALTER COLUMN id RESTART WITH 100;
