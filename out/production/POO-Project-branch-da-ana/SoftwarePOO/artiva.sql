-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Tempo de geração: 28/08/2026 às 17:42
-- Versão do servidor: 10.4.32-MariaDB
-- Versão do PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Banco de dados: `artiva`
--

-- --------------------------------------------------------

--
-- Estrutura para tabela `autores`
--

CREATE TABLE `autores` (
  `id_autor` int(11) NOT NULL,
  `nome` varchar(150) NOT NULL,
  `biografia` text DEFAULT NULL,
  `periodo` varchar(100) DEFAULT NULL,
  `nacionalidade` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `autores`
--

INSERT INTO `autores` (`id_autor`, `nome`, `biografia`, `periodo`, `nacionalidade`) VALUES
(1, 'Vincent van Gogh', 'Pintou mais de 2.000 obras em pouco mais de dez anos. Sua pincelada espessa e vibrante transformou a paisagem em emoção pura e abriu caminho para a arte moderna.', '1853 - 1890', 'Holandesa'),
(2, 'Claude Monet', 'Fundador do Impressionismo, pintava a mesma cena em horários diferentes para estudar as variações da luz. Construiu o jardim de Giverny para servir de modelo.', '1840 - 1926', 'Francesa'),
(3, 'Katsushika Hokusai', 'Mestre da gravura ukiyo-e, autor da série Trinta e Seis Vistas do Monte Fuji. Trocou de nome artístico mais de trinta vezes ao longo da carreira.', '1760 - 1849', 'Japonesa'),
(4, 'Edvard Munch', 'Precursor do Expressionismo, investigou angústia, amor e morte. Produziu quatro versões de O Grito em técnicas diferentes.', '1863 - 1944', 'Norueguesa');

-- --------------------------------------------------------

--
-- Estrutura para tabela `conteudos_educativos`
--

CREATE TABLE `conteudos_educativos` (
  `id_conteudo` int(11) NOT NULL,
  `titulo` varchar(200) NOT NULL,
  `descricao` text NOT NULL,
  `categoria` enum('TECNICA','MATERIAL','HISTORIA','FUNDAMENTOS','DICAS') NOT NULL,
  `dificuldade` enum('INICIANTE','INTERMEDIARIO','AVANCADO') NOT NULL,
  `tempo_leitura` int(11) DEFAULT NULL,
  `imagem` varchar(255) DEFAULT NULL,
  `data_cadastro` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `conteudos_educativos`
--

INSERT INTO `conteudos_educativos` (`id_conteudo`, `titulo`, `descricao`, `categoria`, `dificuldade`, `tempo_leitura`, `imagem`, `data_cadastro`) VALUES
(1, 'Como funciona a pintura a óleo?', 'Camadas, tempo de secagem e a regra do gordo sobre magro explicados sem jargão.', 'MATERIAL', 'INICIANTE', 6, NULL, '2026-08-28 09:33:56'),
(2, 'O que é perspectiva?', 'Como criar profundidade usando linhas de fuga e um único ponto de observação.', 'FUNDAMENTOS', 'INTERMEDIARIO', 5, NULL, '2026-08-28 09:33:56'),
(3, 'Como escolher um pincel?', 'Formatos, tipos de cerda e para que serve cada um na prática.', 'MATERIAL', 'INICIANTE', 4, NULL, '2026-08-28 09:33:56'),
(4, 'O que são cores complementares?', 'Pares opostos no círculo cromático e por que criam contraste vibrante.', 'FUNDAMENTOS', 'INICIANTE', 3, NULL, '2026-08-28 09:33:56'),
(5, 'Introdução à aquarela', 'Água, transparência e o valor do branco do papel nas primeiras camadas.', 'TECNICA', 'INICIANTE', 5, NULL, '2026-08-28 09:33:56');

-- --------------------------------------------------------

--
-- Estrutura para tabela `estilos`
--

CREATE TABLE `estilos` (
  `id_estilo` int(11) NOT NULL,
  `nomeEstilo` varchar(100) NOT NULL,
  `descricaoEstilo` text NOT NULL,
  `nivelDificuldade` enum('INICIANTE','INTERMEDIARIO','AVANCADO') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `estilos`
--

INSERT INTO `estilos` (`id_estilo`, `nomeEstilo`, `descricaoEstilo`, `nivelDificuldade`) VALUES
(1, 'Impressionismo', 'Movimento surgido na França no século XIX que abandona o detalhe minucioso em favor da luz e da atmosfera. As pinceladas são soltas e visíveis, e as cenas costumam ser pintadas ao ar livre.', 'INTERMEDIARIO'),
(2, 'Pós-Impressionismo', 'Reação ao Impressionismo em que a cor deixa de descrever a luz e passa a expressar emoção. A forma é deformada de modo intencional e a pincelada carrega a subjetividade do artista.', 'AVANCADO'),
(3, 'Realismo', 'Representação fiel da vida cotidiana, sem idealização. Valoriza o trabalho, a paisagem comum e a observação atenta do mundo tal como ele é.', 'INTERMEDIARIO'),
(4, 'Barroco', 'Estilo do século XVII marcado pelo contraste dramático entre luz e sombra, movimento intenso e forte teatralidade nas composições.', 'AVANCADO'),
(5, 'Expressionismo', 'Distorce cor e forma para revelar estados interiores como angústia, medo e solidão. A fidelidade visual é sacrificada em nome da intensidade emocional.', 'INTERMEDIARIO'),
(6, 'Surrealismo', 'Explora o sonho e o inconsciente, combinando objetos reais em situações impossíveis para provocar estranhamento no observador.', 'AVANCADO'),
(7, 'Aquarela', 'Linguagem baseada na transparência: camadas finas de pigmento diluído em água deixam o branco do papel atuar como luz da composição.', 'INICIANTE');

-- --------------------------------------------------------

--
-- Estrutura para tabela `favoritos`
--

CREATE TABLE `favoritos` (
  `id_usuario` int(11) NOT NULL,
  `id_obra` int(11) NOT NULL,
  `data_favoritado` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `favoritos`
--

INSERT INTO `favoritos` (`id_usuario`, `id_obra`, `data_favoritado`) VALUES
(1, 1, '2026-08-28 09:33:56');

-- --------------------------------------------------------

--
-- Estrutura para tabela `materiais`
--

CREATE TABLE `materiais` (
  `id_material` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `descricao` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `materiais`
--

INSERT INTO `materiais` (`id_material`, `nome`, `descricao`) VALUES
(1, 'Tinta a óleo', 'Pigmento em base oleosa, de secagem lenta, que permite misturas longas e cores profundas.'),
(2, 'Tinta acrílica', 'Pigmento em base aquosa de secagem rápida, versátil sobre tela, papel e madeira.'),
(3, 'Aquarela', 'Pigmento em pastilha ou tubo diluído em água, usado em camadas transparentes.'),
(4, 'Tela', 'Suporte de algodão ou linho esticado em chassi, base tradicional da pintura.'),
(5, 'Pincel', 'Ferramenta de aplicação de tinta; formato e cerda definem o tipo de marca.'),
(6, 'Espátula', 'Lâmina metálica usada para aplicar massa de tinta e criar relevo.'),
(7, 'Paleta', 'Superfície onde as cores são misturadas antes da aplicação.');

-- --------------------------------------------------------

--
-- Estrutura para tabela `obras`
--

CREATE TABLE `obras` (
  `id_obra` int(11) NOT NULL,
  `titulo` varchar(200) NOT NULL,
  `descricao` text NOT NULL,
  `ano` varchar(50) DEFAULT NULL,
  `imagem` varchar(255) DEFAULT NULL,
  `dificuldade` enum('INICIANTE','INTERMEDIARIO','AVANCADO') NOT NULL,
  `contexto_historico` text DEFAULT NULL,
  `curiosidades` text DEFAULT NULL,
  `data_cadastro` datetime NOT NULL DEFAULT current_timestamp(),
  `id_autor` int(11) NOT NULL,
  `id_estilo` int(11) NOT NULL,
  `id_tecnica` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `obras`
--

INSERT INTO `obras` (`id_obra`, `titulo`, `descricao`, `ano`, `imagem`, `dificuldade`, `contexto_historico`, `curiosidades`, `data_cadastro`, `id_autor`, `id_estilo`, `id_tecnica`) VALUES
(1, 'A Noite Estrelada', 'Um céu em espiral sobre um vilarejo adormecido, com o cipreste ligando terra e céu em uma única pincelada contínua.', '1889', 'noite_estrelada.jpg', 'AVANCADO', 'Pintada durante a internação no sanatório de Saint-Rémy-de-Provence, a partir da vista da janela combinada com memória e imaginação.', 'Van Gogh considerava a obra um fracasso: dizia ter exagerado nas estrelas.', '2026-08-28 09:33:56', 1, 2, 1),
(2, 'Impressão, Nascer do Sol', 'O porto de Le Havre envolvido em neblina, com o sol laranja refletido na água em pinceladas rápidas.', '1872', 'impressao_nascer_do_sol.jpg', 'INTERMEDIARIO', 'O título da obra deu nome ao Impressionismo, usado inicialmente como crítica pela imprensa da época.', 'Monet pintou a cena em poucas horas para capturar a luz exata do amanhecer.', '2026-08-28 09:33:56', 2, 1, 3),
(3, 'Nenúfares', 'Superfície de água coberta por vitórias-régias, sem horizonte nem margem visível, apenas reflexo e cor.', '1899–1926', 'nenufares.jpg', 'INTERMEDIARIO', 'Parte da série pintada no jardim de Giverny nos últimos anos de vida do artista.', 'Monet pintou cerca de 250 telas com o mesmo lago.', '2026-08-28 09:33:56', 2, 1, 3),
(4, 'A Grande Onda de Kanagawa', 'Uma onda gigante com garras de espuma prestes a cobrir três barcos, com o Monte Fuji pequeno ao fundo.', 'c. 1831', 'grande_onda.jpg', 'AVANCADO', 'Gravura da série Trinta e Seis Vistas do Monte Fuji, produzida em larga escala e vendida a preços populares no Japão do período Edo.', 'O azul intenso vem do pigmento Azul da Prússia, recém-importado da Europa.', '2026-08-28 09:33:56', 3, 3, 2),
(5, 'O Grito', 'Figura de rosto deformado em uma ponte, sob um céu ondulado em laranja e ocre.', '1893', 'o_grito.jpg', 'AVANCADO', 'Munch relatou em seu diário ter sentido um grito atravessar a natureza durante um passeio ao anoitecer em Oslo.', 'Existe uma inscrição a lápis na tela, provavelmente escrita pelo próprio artista.', '2026-08-28 09:33:56', 4, 5, 4);

-- --------------------------------------------------------

--
-- Estrutura para tabela `obra_materiais`
--

CREATE TABLE `obra_materiais` (
  `id_obra` int(11) NOT NULL,
  `id_material` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `obra_materiais`
--

INSERT INTO `obra_materiais` (`id_obra`, `id_material`) VALUES
(1, 1),
(1, 4),
(1, 5),
(1, 6),
(2, 1),
(2, 4),
(2, 5),
(2, 7),
(3, 1),
(3, 4),
(3, 5),
(4, 3),
(4, 5),
(5, 2),
(5, 5),
(5, 7);

-- --------------------------------------------------------

--
-- Estrutura para tabela `tecnicas`
--

CREATE TABLE `tecnicas` (
  `id_tecnica` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `descricao` text NOT NULL,
  `dificuldade` enum('INICIANTE','INTERMEDIARIO','AVANCADO') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `tecnicas`
--

INSERT INTO `tecnicas` (`id_tecnica`, `nome`, `descricao`, `dificuldade`) VALUES
(1, 'Impasto', 'Aplicação de tinta em camadas espessas com pincel ou espátula, deixando relevo visível na superfície. A luz incide sobre a massa de tinta e cria movimento.', 'AVANCADO'),
(2, 'Aquarela', 'Pintura com pigmento diluído em água em camadas transparentes, do tom mais claro para o mais escuro, preservando o branco do papel.', 'INICIANTE'),
(3, 'Pincelada', 'Uso da marca do pincel como elemento expressivo: direção, pressão e carga de tinta definem textura e ritmo da imagem.', 'INICIANTE'),
(4, 'Esfumado', 'Transição suave entre tons, sem contornos duros, obtida esfregando ou mesclando as cores ainda frescas.', 'INTERMEDIARIO'),
(5, 'Pontilhismo', 'Construção da imagem por pequenos pontos de cor pura que se misturam no olho do observador à distância.', 'INTERMEDIARIO'),
(6, 'Veladura', 'Camadas finas e translúcidas de tinta sobre uma base seca, alterando a cor por sobreposição e dando profundidade luminosa.', 'AVANCADO');

-- --------------------------------------------------------

--
-- Estrutura para tabela `usuarios`
--

CREATE TABLE `usuarios` (
  `id_usuario` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `senha` varchar(255) NOT NULL,
  `tipo_usuario` enum('USUARIO','ADMINISTRADOR') NOT NULL DEFAULT 'USUARIO',
  `data_cadastro` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `usuarios`
--

INSERT INTO `usuarios` (`id_usuario`, `nome`, `email`, `senha`, `tipo_usuario`, `data_cadastro`) VALUES
(1, 'Administrador', 'admin@artiva.com', 'admin123', 'ADMINISTRADOR', '2026-08-28 09:33:55');

--
-- Índices para tabelas despejadas
--

--
-- Índices de tabela `autores`
--
ALTER TABLE `autores`
  ADD PRIMARY KEY (`id_autor`);

--
-- Índices de tabela `conteudos_educativos`
--
ALTER TABLE `conteudos_educativos`
  ADD PRIMARY KEY (`id_conteudo`);

--
-- Índices de tabela `estilos`
--
ALTER TABLE `estilos`
  ADD PRIMARY KEY (`id_estilo`),
  ADD UNIQUE KEY `nome` (`nomeEstilo`);

--
-- Índices de tabela `favoritos`
--
ALTER TABLE `favoritos`
  ADD PRIMARY KEY (`id_usuario`,`id_obra`),
  ADD KEY `fk_fav_obra` (`id_obra`);

--
-- Índices de tabela `materiais`
--
ALTER TABLE `materiais`
  ADD PRIMARY KEY (`id_material`),
  ADD UNIQUE KEY `nome` (`nome`);

--
-- Índices de tabela `obras`
--
ALTER TABLE `obras`
  ADD PRIMARY KEY (`id_obra`),
  ADD KEY `fk_obras_autor` (`id_autor`),
  ADD KEY `fk_obras_estilo` (`id_estilo`),
  ADD KEY `fk_obras_tecnica` (`id_tecnica`);

--
-- Índices de tabela `obra_materiais`
--
ALTER TABLE `obra_materiais`
  ADD PRIMARY KEY (`id_obra`,`id_material`),
  ADD KEY `fk_om_material` (`id_material`);

--
-- Índices de tabela `tecnicas`
--
ALTER TABLE `tecnicas`
  ADD PRIMARY KEY (`id_tecnica`),
  ADD UNIQUE KEY `nome` (`nome`);

--
-- Índices de tabela `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id_usuario`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT para tabelas despejadas
--

--
-- AUTO_INCREMENT de tabela `autores`
--
ALTER TABLE `autores`
  MODIFY `id_autor` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de tabela `conteudos_educativos`
--
ALTER TABLE `conteudos_educativos`
  MODIFY `id_conteudo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de tabela `estilos`
--
ALTER TABLE `estilos`
  MODIFY `id_estilo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de tabela `materiais`
--
ALTER TABLE `materiais`
  MODIFY `id_material` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de tabela `obras`
--
ALTER TABLE `obras`
  MODIFY `id_obra` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de tabela `tecnicas`
--
ALTER TABLE `tecnicas`
  MODIFY `id_tecnica` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de tabela `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id_usuario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Restrições para tabelas despejadas
--

--
-- Restrições para tabelas `favoritos`
--
ALTER TABLE `favoritos`
  ADD CONSTRAINT `fk_fav_obra` FOREIGN KEY (`id_obra`) REFERENCES `obras` (`id_obra`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_fav_usuario` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Restrições para tabelas `obras`
--
ALTER TABLE `obras`
  ADD CONSTRAINT `fk_obras_autor` FOREIGN KEY (`id_autor`) REFERENCES `autores` (`id_autor`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_obras_estilo` FOREIGN KEY (`id_estilo`) REFERENCES `estilos` (`id_estilo`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_obras_tecnica` FOREIGN KEY (`id_tecnica`) REFERENCES `tecnicas` (`id_tecnica`) ON UPDATE CASCADE;

--
-- Restrições para tabelas `obra_materiais`
--
ALTER TABLE `obra_materiais`
  ADD CONSTRAINT `fk_om_material` FOREIGN KEY (`id_material`) REFERENCES `materiais` (`id_material`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_om_obra` FOREIGN KEY (`id_obra`) REFERENCES `obras` (`id_obra`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
