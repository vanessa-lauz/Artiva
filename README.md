# 🎨 Artiva

Aplicação desktop CRUD em Java/JavaFX para consultar e gerenciar artistas, obras, materiais e técnicas, ajudando iniciantes a escolher pinturas para reproduzir conforme o nível de dificuldade.

> Projeto acadêmico desenvolvido na disciplina de Programação Orientada a Objetos, no 3º semestre do curso de Análise e Desenvolvimento de Sistemas.

## Funcionalidades

- Explorar obras, autores, estilos artísticos, técnicas e materiais
- Cadastrar, editar e excluir obras, autores, estilos, técnicas e materiais
- Telas de detalhes preenchidas com dados do banco
- Barra de pesquisa para consultar qualquer conteúdo disponível
- Autoavaliação da dificuldade das obras (iniciante, intermediário ou avançado)
- Filtro de obras por nível, com base nas avaliações do usuário

## Tecnologias

- Java 25 (testado com JDK 25.0.2)
- JavaFX (SDK 26.0.2, telas em FXML com Scene Builder 26.0.0)
- MariaDB 10.4.32 (compatível com MySQL)
- JDBC com `PreparedStatement` (via MySQL Connector/J)

## Organização do código

| Pacote | Responsabilidade |
|---|---|
| `database` | Conexão e criação do banco |
| `dao` | Operações no banco de dados |
| `model` | Classes que representam os dados |
| `controllers` | Lógica das telas |
| `util` | Classes auxiliares (troca de tela, seleção de imagem etc.) |

## Como executar

**Pré-requisitos:** JDK 25, JavaFX SDK, MySQL Connector/J (arquivo `.jar`) e MariaDB (via XAMPP ou instalação própria).

> O JavaFX e o conector **não estão incluídos no repositório**. Cada pessoa precisa baixá-los manualmente e adicioná-los ao projeto no IntelliJ.

> **Observação:** o projeto não usa Maven ou Gradle — a configuração de bibliotecas e módulo é feita manualmente no IntelliJ IDEA.

1. Clone o repositório e abra a pasta no IntelliJ IDEA.
2. Baixe manualmente:
   - o **JavaFX SDK** em [openjfx.io](https://openjfx.io);
   - o **MySQL Connector/J** (`.jar`) em [dev.mysql.com/downloads/connector/j](https://dev.mysql.com/downloads/connector/j).
3. No IntelliJ, em File > Project Structure > Libraries, clique em `+` > Java e adicione:
   - a pasta `lib` do JavaFX SDK;
   - o `.jar` do MySQL Connector/J.
4. Na configuração de execução, adicione nas VM options:
   `--module-path "CAMINHO/DO/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml,javafx.web,javafx.media`
5. Ajuste usuário e senha do banco na classe `Conexao` (e confirme se a porta `3306` está ativa no XAMPP/MariaDB).
6. Execute a `Main`. O banco `artiva` e as tabelas são criados automaticamente.

## Autoras

**Ana Gabriela Fagundes Carvalho** e **Vanessa Lauz Rodrigues**, estudantes de Análise e Desenvolvimento de Sistemas.
