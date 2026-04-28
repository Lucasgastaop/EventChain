-- Participantes (CPFs válidos apenas com dígitos)
INSERT INTO participante (nome, email, cpf) VALUES
('Ana Silva', 'ana.silva@example.com', '52998224725'),
('Bruno Costa', 'bruno.costa@example.com', '11144477735');

INSERT INTO palestrante (nome, bio, especialidade) VALUES
('Carla Mendes', 'Arquiteta de software e instrutora FIAP.', 'Java e Spring'),
('Diego Santos', 'Especialista em plataformas cloud e observabilidade.', 'Cloud Native');

INSERT INTO evento (nome, data_hora, local_evento, descricao) VALUES
(
  'FIAP Tech Week 2026',
  TIMESTAMP '2026-06-15 09:00:00',
  'Av. Lins de Vasconcelos, 1222 — São Paulo',
  'Conferência anual com trilhas de backend, frontend e dados.'
);

INSERT INTO evento_participante (evento_id, participante_id) VALUES (1, 1), (1, 2);
INSERT INTO evento_palestrante (evento_id, palestrante_id) VALUES (1, 1), (1, 2);
