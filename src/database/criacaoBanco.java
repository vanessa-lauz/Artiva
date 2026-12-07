package database;
import database.Conexao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class criacaoBanco {
    private static final String URL_SEM_DB = "jdbc:mysql://localhost:3306";
    private static final String URL_COM_DB = "jdbc:mysql://localhost:3306/artiva";
    private static final String USUARIO = "root";
    private static final String SENHA = "";

    //SINTAXE SQL USADA: MARIADB

    public static void criarTabelasSeNaoExistem() {
        criarDatabaseSeNaoExistir();
        criarTabelaUsuarios();
        criarTabelaEstilos();
        inserirEstilosSeVazia();
        criarTabelaMateriais();
        inserirMateriaisSeVazia();
        criarTabelaAutores();
        inserirAutoresSeVazia();
        criarTabelaAutorEstilos();
        criarTabelaTecnicas();
        inserirTecnicasSeVazia();
        criarTabelaObras();
        criarTabelaImagens();
        inserirObrasSeVazia();
        criarTabelaAvaliacoesObra();
        criarTabelaLeituras();
        inserirLeiturasSeVazia();
    }

    public static void apagarBanco(){
        String sqlApaga="DROP DATABASE IF EXISTS artiva";
        try(Connection conexao = DriverManager.getConnection(URL_COM_DB, USUARIO, SENHA);
        Statement stmt = conexao.createStatement()){
            stmt.executeUpdate(sqlApaga);
            System.out.println("BANCO APAGADO para criar um novo com ALTERAÇÕES");
        } catch (SQLException e){
            System.out.println("Erro ao apagar database");
            System.out.println(e.getMessage());
        }
    }

    private static void criarDatabaseSeNaoExistir() {
        String sqlDatabase = "CREATE DATABASE IF NOT EXISTS artiva";

        try (Connection conexao = DriverManager.getConnection(URL_SEM_DB, USUARIO, SENHA);
             Statement stmt = conexao.createStatement()) {

            stmt.executeUpdate(sqlDatabase);
            System.out.println("\n =========Database 'artiva' verificado/criado com sucesso!========\n");

        } catch (SQLException e) {
            System.out.println("Erro ao criar database:");
            System.out.println(e.getMessage());
        }
    }

    private static void criarTabelaUsuarios() {
        String sqlUsuarios = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "id_usuario INT AUTO_INCREMENT PRIMARY KEY," +
                "nome VARCHAR(100) NOT NULL" +
                ")";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            stmt.executeUpdate(sqlUsuarios);
            System.out.println("Tabela 'usuarios' verificada/criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela usuarios:");
            System.out.println(e.getMessage());
        }
    }

    private static void criarTabelaObras() {
        String sqlObras = "CREATE TABLE IF NOT EXISTS obras ("
                + "id_obra INT AUTO_INCREMENT PRIMARY KEY, "
                + "nome VARCHAR(250) NOT NULL, "
                + "descricao TEXT, "
                + "ano VARCHAR(20),"
                + "imagem VARCHAR(100) NULL, "
                + "dificuldade VARCHAR(50), "
                + "id_autor INT NULL, "
                + "id_tecnica INT NULL, "
                + "id_estilo INT NULL, "
                + "FOREIGN KEY (id_autor) REFERENCES autores(id_autor) ON DELETE SET NULL, "//se deleta obra, mantem as FK como NULL sem deletá-las
                + "FOREIGN KEY (id_estilo) REFERENCES estilos(id_estilo) ON DELETE SET NULL, "
                + "FOREIGN KEY (id_tecnica) REFERENCES tecnicas(id_tecnica) ON DELETE SET NULL"
                + ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {
            stmt.execute(sqlObras);
            System.out.println("Tabela obras criada/verificada!");
            System.out.println("\n");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela obras:");
            System.out.println(e.getMessage());
        }
    }

    private static void inserirObrasSeVazia() {
        String sqlVerificar = "SELECT COUNT(*) as total FROM obras";
        String sqlInserir = "INSERT INTO obras (nome, descricao, ano, imagem, dificuldade, id_autor, id_tecnica, id_estilo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            var resultado = stmt.executeQuery(sqlVerificar);
            resultado.next();

            if (resultado.getInt("total") == 0) {
                try (var stmtInserir = conexao.prepareStatement(sqlInserir)) {
                    //      Obra 1
                    stmtInserir.setString(1, "Impressão, Nascer do Sol");
                    stmtInserir.setString(2, "Pintura que retrata o porto de Le Havre ao amanhecer, com pinceladas soltas e atmosfera luminosa.");
                    stmtInserir.setString(3, "1872");
                    stmtInserir.setString(4, "monet1.png");
                    stmtInserir.setString(5, "Intermediário");
                    stmtInserir.setInt(6, 1); // id_autor = 1 (Claude Monet)
                    stmtInserir.setInt(7, 1); //id_tecnica = ole sobre tela
                    stmtInserir.setInt(8, 1); //id_estilo = 1 (impressionismo)
                    stmtInserir.addBatch();

                    //      Obra 2
                    stmtInserir.setString(1, "A Noite Estrelada");
                    stmtInserir.setString(2, "Paisagem noturna marcada por um céu expressivo, estrelas brilhantes e movimentos circulares.");
                    stmtInserir.setString(3, "1889");
                    stmtInserir.setString(4, "vangogh1.png");
                    stmtInserir.setString(5, "Intermediário");
                    stmtInserir.setInt(6, 2); // id_autor = 2 (Vincent van Gogh)
                    stmtInserir.setInt(7, 1); //id_tecnica = ole sobre tela
                    stmtInserir.setInt(8, 10); //pós-impressionismo
                    stmtInserir.addBatch();

                    //      Obra 3
                    stmtInserir.setString(1, "O Grito");
                    stmtInserir.setString(2, "Obra expressionista que representa uma figura em desespero diante de uma paisagem intensa.");
                    stmtInserir.setString(3, "1893");
                    stmtInserir.setString(4, "munch1.png");
                    stmtInserir.setString(5, "Iniciante");
                    stmtInserir.setInt(6, 4); // id_autor = 4 (Edvard Munch)
                    stmtInserir.setInt(7, 1); //id_tecnica = ole sobre tela
                    stmtInserir.setInt(8, 3); //estilo expressionismo
                    stmtInserir.addBatch();

                    //      Obra 4
                    stmtInserir.setString(1, "Abaporu");
                    stmtInserir.setString(2, "Obra modernista");
                    stmtInserir.setString(3, "1928");
                    stmtInserir.setString(4, "tarsila1.png");
                    stmtInserir.setString(5, "Iniciante");
                    stmtInserir.setInt(6, 6); //Tarsila
                    stmtInserir.setInt(7, 1); //oleo sobre tela
                    stmtInserir.setInt(8, 11); //estilo modernismo
                    stmtInserir.addBatch();

                    //      Obra 5
                    stmtInserir.setString(1, "Pote, copo e livro");
                    stmtInserir.setString(2, "Obra cubista");
                    stmtInserir.setString(3, "1908");
                    stmtInserir.setString(4, "picasso3.jpg");
                    stmtInserir.setString(5, "Iniciante");
                    stmtInserir.setInt(6, 3);   //picasso
                    stmtInserir.setInt(7, 1);
                    stmtInserir.setInt(8, 2);   //cubismo
                    stmtInserir.addBatch();

                    //      Obra 6
                    stmtInserir.setString(1, "Palmeiras");
                    stmtInserir.setString(2, "Obra cubista");
                    stmtInserir.setString(3, "1925");
                    stmtInserir.setString(4, "tarsila3.jpg");
                    stmtInserir.setString(5, "Iniciante");
                    stmtInserir.setInt(6, 6);   //tarsila
                    stmtInserir.setInt(7, 1);
                    stmtInserir.setInt(8, 2);   //cubismo
                    stmtInserir.addBatch();

                    //      Obra 7
                    stmtInserir.setString(1, "Duas meninas lendo");
                    stmtInserir.setString(2, "Obra cubista");
                    stmtInserir.setString(3, "1934");
                    stmtInserir.setString(4, "picasso4.jpg");
                    stmtInserir.setString(5, "Iniciante");
                    stmtInserir.setInt(6, 3);   //picasso
                    stmtInserir.setInt(7, 1);
                    stmtInserir.setInt(8, 2);   //cubismo
                    stmtInserir.addBatch();

                    stmtInserir.executeBatch();
                    System.out.println("Obras inseridas com sucesso!");
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao inserir obras:");
            System.out.println(e.getMessage());
        }
    }

    private static void criarTabelaAutores() {
        String sqlAutores = "CREATE TABLE IF NOT EXISTS autores (" +
                "id_autor INT AUTO_INCREMENT PRIMARY KEY," +
                "nome VARCHAR(100) NOT NULL," +
                "biografia TEXT NULL," +
                "periodo VARCHAR(100) NULL," +
                "nacionalidade VARCHAR(50) NULL," +
                "imagem VARCHAR(100) NULL" +
                ")";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            stmt.executeUpdate(sqlAutores);
            System.out.println("Tabela 'autores' verificada/criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela autores:");
            System.out.println(e.getMessage());
        }
    }

    private static void inserirAutoresSeVazia() {
        String sqlVerificar = "SELECT COUNT(*) as total FROM autores";
        String sqlInserir = "INSERT INTO autores (nome, biografia, periodo, nacionalidade, imagem) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            var resultado = stmt.executeQuery(sqlVerificar);
            resultado.next();

            if (resultado.getInt("total") == 0) {
                try (var stmtInserir = conexao.prepareStatement(sqlInserir)) {

                    //      Autor 1
                    stmtInserir.setString(1, "Claude Monet");
                    stmtInserir.setString(2, "Pintor impressionista francês, conhecido pelas séries de nenúfares e jardins.");
                    stmtInserir.setString(3, "1840-1926");
                    stmtInserir.setString(4, "França");
                    stmtInserir.setString(5, "monet5.jpg");
                    stmtInserir.addBatch();

                    //      Autor 2
                    stmtInserir.setString(1, "Vincent van Gogh");
                    stmtInserir.setString(2, "Pintor holandês pós-impressionista com estilo expressivo e cores vibrantes.");
                    stmtInserir.setString(3, "1853-1890");
                    stmtInserir.setString(4, "Holanda");
                    stmtInserir.setString(5, "vangogh2.jpg");
                    stmtInserir.addBatch();

                    //      Autor 3
                    stmtInserir.setString(1, "Pablo Picasso");
                    stmtInserir.setString(2, "Pintor espanhol, co-fundador do cubismo, revolucionou a arte moderna.");
                    stmtInserir.setString(3, "1881-1973");
                    stmtInserir.setString(4, "Espanha");
                    stmtInserir.setString(5, "picasso1.jpg");
                    stmtInserir.addBatch();

                    //      Autor 4
                    stmtInserir.setString(1, "Edvard Munch");
                    stmtInserir.setString(2, "Pintor norueguês expressionista, autor do famoso 'O Grito'.");
                    stmtInserir.setString(3, "1863-1944");
                    stmtInserir.setString(4, "Noruega");
                    stmtInserir.setString(5, "munch2.jpg");
                    stmtInserir.addBatch();

                    //      Autor 5
                    stmtInserir.setString(1, "Frida Kahlo");
                    stmtInserir.setString(2, "Pintora mexicana conhecida por seus autorretratos e obras surrealistas.");
                    stmtInserir.setString(3, "1907-1954");
                    stmtInserir.setString(4, "México");
                    stmtInserir.setString(5, "frida1.jpg");
                    stmtInserir.addBatch();

                    //      Autor 6
                    stmtInserir.setString(1, "Tarsila do Amaral");
                    stmtInserir.setString(2, "Pintora e escultora brasileira");
                    stmtInserir.setString(3, "1886-1973");
                    stmtInserir.setString(4, "Brasil");
                    stmtInserir.setString(5, "tarsila2.jpg");
                    stmtInserir.addBatch();

                    stmtInserir.executeBatch();
                    System.out.println("Autores inseridos com sucesso!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao inserir autores:");
            System.out.println(e.getMessage());
        }
    }


    private static void criarTabelaEstilos() {
        String sqlEstilos = "CREATE TABLE IF NOT EXISTS estilos (" +
                "id_estilo INT AUTO_INCREMENT PRIMARY KEY," +
                "nome VARCHAR(100) NOT NULL," +
                "descricao TEXT NULL," +
                "periodo VARCHAR(30) NULL," +
                "nivel_dificuldade VARCHAR(50) NULL," +
                "imagem VARCHAR(100) NULL" +
                ")";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            stmt.executeUpdate(sqlEstilos);
            System.out.println("Tabela 'estilos' verificada/criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela estilos:");
            System.out.println(e.getMessage());
        }
    }

    private static void inserirEstilosSeVazia() {
        String sqlVerificar = "SELECT COUNT(*) as total FROM estilos";
        String sqlInserir = "INSERT INTO estilos (nome, descricao, periodo, nivel_dificuldade, imagem) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            var resultado = stmt.executeQuery(sqlVerificar);
            resultado.next();

            if (resultado.getInt("total") == 0) {
                try (var stmtInserir = conexao.prepareStatement(sqlInserir)) {

                    //      1
                    stmtInserir.setString(1, "Impressionismo");
                    stmtInserir.setString(2, "Estilo focado em capturar luz e movimento com pinceladas soltas.");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "INICIANTE");
                    stmtInserir.setString(5, "impressionismoPreview.png");
                    stmtInserir.addBatch();

                    //      2
                    stmtInserir.setString(1, "Cubismo");
                    stmtInserir.setString(2, "Estilo que decompõe formas em formas geométricas.");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "INICIANTE");
                    stmtInserir.setString(5, "cubismoPreview.png");
                    stmtInserir.addBatch();

                    //      3
                    stmtInserir.setString(1, "Expressionismo");
                    stmtInserir.setString(2, "Estilo que busca expressar emoções através de cores e formas distorcidas.");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "AVANÇADO");
                    stmtInserir.setString(5, "expressionismoPreview.png");
                    stmtInserir.addBatch();

                    //      4
                    stmtInserir.setString(1, "Realismo");
                    stmtInserir.setString(2, "Estilo que busca representar a realidade com fidelidade.");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "INTERMEDIARIO");
                    stmtInserir.setString(5, null);
                    stmtInserir.addBatch();

                    //      5
                    stmtInserir.setString(1, "Surrealismo");
                    stmtInserir.setString(2, "Estilo focado em explorar o inconsciente e criar mundos imaginários.");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "AVANÇADO");
                    stmtInserir.setString(5, null);
                    stmtInserir.addBatch();

                    //      6
                    stmtInserir.setString(1, "Pop Art");
                    stmtInserir.setString(2, "Movimento artístico que utiliza cores vibrantes e elementos da cultura popular.");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "INICIANTE");
                    stmtInserir.setString(5, "popArt1.jpg");
                    stmtInserir.addBatch();

                    //      7
                    stmtInserir.setString(1, "Arte Naïf");
                    stmtInserir.setString(2, "Arte caracterizada pela espontaneidade, simplicidade e representação intuitiva.");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "INTERMEDIARIO");
                    stmtInserir.setString(5, null);
                    stmtInserir.addBatch();

                    //      8
                    stmtInserir.setString(1, "Arte Metafísica");
                    stmtInserir.setString(2, "Estilo que explora cenários misteriosos, perspectivas incomuns e atmosferas enigmáticas.");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "INTERMEDIARIO");
                    stmtInserir.setString(5, null);
                    stmtInserir.addBatch();

                    //      9
                    stmtInserir.setString(1, "Romantismo");
                    stmtInserir.setString(2, "Movimento que valoriza emoções, sentimentos, natureza e dramaticidade.");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "AVANÇADO");
                    stmtInserir.setString(5, null);
                    stmtInserir.addBatch();

                    //      10
                    stmtInserir.setString(1, "Pós-Impressionismo");
                    stmtInserir.setString(2, "Estilo que expandiu o Impressionismo com cores mais vibrantes e maior ênfase em formas geométricas e expressão pessoal.");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "INTERMEDIARIO");
                    stmtInserir.setString(5, null);
                    stmtInserir.addBatch();

                    //      11
                    stmtInserir.setString(1, "Modernismo");
                    stmtInserir.setString(2, "Descrição modernismo");
                    stmtInserir.setString(3, "periodo x");
                    stmtInserir.setString(4, "INTERMEDIARIO");
                    stmtInserir.setString(5, null);
                    stmtInserir.addBatch();

                    stmtInserir.executeBatch();
                    System.out.println("Estilos inseridos com sucesso!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao inserir estilos:");
            System.out.println(e.getMessage());
        }
    }

    private static void criarTabelaAutorEstilos() {
        String sql = "CREATE TABLE IF NOT EXISTS autor_estilo ("
                + "id_autor INT NOT NULL, "
                + "id_estilo INT NOT NULL, "
                + "principal BOOLEAN NOT NULL DEFAULT FALSE, "
                + "PRIMARY KEY (id_autor, id_estilo), "
                + "FOREIGN KEY (id_autor) REFERENCES autores(id_autor) ON DELETE CASCADE, "
                + "FOREIGN KEY (id_estilo) REFERENCES estilos(id_estilo) ON DELETE CASCADE"
                + ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Tabela 'autor_estilo' verificada/criada com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela autor_estilo:");
            System.out.println(e.getMessage());
        }
    }

    private static void criarTabelaMateriais() {
        String sqlMateriais = "CREATE TABLE IF NOT EXISTS materiais (" +
                "id_material INT AUTO_INCREMENT PRIMARY KEY," +
                "nome VARCHAR(100) NOT NULL," +
                "descricao TEXT NULL," +
                "tipo VARCHAR(50) NULL," +
                "imagem VARCHAR(70) NULL"+
                ")";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            stmt.executeUpdate(sqlMateriais);
            System.out.println("Tabela 'materiais' verificada/criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela materiais:");
            System.out.println(e.getMessage());
        }
    }

    private static void inserirMateriaisSeVazia() {
        String sqlVerificar = "SELECT COUNT(*) as total FROM materiais";
        String sqlInserir = "INSERT INTO materiais (nome, descricao, tipo, imagem) VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            var resultado = stmt.executeQuery(sqlVerificar);
            resultado.next();

            if (resultado.getInt("total") == 0) {
                try (var stmtInserir = conexao.prepareStatement(sqlInserir)) {

                    //      ID 1
                    stmtInserir.setString(1, "Tinta Acrílica");
                    stmtInserir.setString(2, "Tinta versátil e de secagem rápida");
                    stmtInserir.setString(3, "TINTA");
                    stmtInserir.setString(4, "tintaAcrilica.jpg");
                    stmtInserir.addBatch();

                    //      ID 2
                    stmtInserir.setString(1, "Tinta a Óleo");
                    stmtInserir.setString(2, "Tinta de alta qualidade para pinturas clássicas");
                    stmtInserir.setString(3, "TINTA");
                    stmtInserir.setString(4, "tintaOleo.jpg");
                    stmtInserir.addBatch();

                    //      ID 3
                    stmtInserir.setString(1, "Pincel Redondo");
                    stmtInserir.setString(2, "Pincel ideal para detalhes e traços finos");
                    stmtInserir.setString(3, "PINCEL");
                    stmtInserir.setString(4, "pincelRedondo.png");
                    stmtInserir.addBatch();

                   //       ID 4
                    stmtInserir.setString(1, "Pincel Chato");
                    stmtInserir.setString(2, "Pincel para coberturas amplas");
                    stmtInserir.setString(3, "PINCEL");
                    stmtInserir.setString(4, "pincelChato.jpg");
                    stmtInserir.addBatch();

                    //      ID 5
                    stmtInserir.setString(1, "Tela 30x40");
                    stmtInserir.setString(2, "Tela de linho pré-preparada");
                    stmtInserir.setString(3, "SUPORTE");
                    stmtInserir.setString(4, "tela30x40.jpg");
                    stmtInserir.addBatch();

                    //      ID 6
                    stmtInserir.setString(1, "Papel Aquarela");
                    stmtInserir.setString(2, "Papel de alta qualidade para aquarela");
                    stmtInserir.setString(3, "SUPORTE");
                    stmtInserir.setString(4, "papelAquarela.png");
                    stmtInserir.addBatch();

                    stmtInserir.executeBatch();
                    System.out.println("Materiais inseridos com sucesso!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao inserir materiais:");
            System.out.println(e.getMessage());
        }
    }


    private static void criarTabelaTecnicas() {
        String sqlTecnicas = "CREATE TABLE IF NOT EXISTS tecnicas (" +
                "id_tecnica INT AUTO_INCREMENT PRIMARY KEY," +
                "nome VARCHAR(100) NOT NULL," +
                "descricao TEXT NULL," +
                "imagem VARCHAR(100) NULL" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {
            stmt.executeUpdate(sqlTecnicas);
            System.out.println("Tabela 'tecnicas' verificada/criada com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela tecnicas:");
            System.out.println(e.getMessage());
        }
    }

    private static void inserirTecnicasSeVazia() {
        String sqlVerificar = "SELECT COUNT(*) as total FROM tecnicas";
        String sqlInserir = "INSERT INTO tecnicas (nome, descricao, imagem) VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {
            var resultado = stmt.executeQuery(sqlVerificar);
            resultado.next();

            if (resultado.getInt("total") == 0) {
                try (var stmtInserir = conexao.prepareStatement(sqlInserir)) {
                    stmtInserir.setString(1, "Óleo sobre tela");
                    stmtInserir.setString(2, "Tinta à base de óleo aplicada sobre tecido esticado.");
                    stmtInserir.setString(3, "oleoTela.jpg");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Aquarela");
                    stmtInserir.setString(2, "Tinta diluída em água aplicada sobre papel de alta gramatura.");
                    stmtInserir.setString(3, "aquarela.png");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Acrílica sobre tela");
                    stmtInserir.setString(2, "Tinta sintética de secagem rápida à base de água.");
                    stmtInserir.setString(3, "acrilicaTela.jpg");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Impasto");
                    stmtInserir.setString(2, "descricao");
                    stmtInserir.setString(3, "impasto.png");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Pincelada");
                    stmtInserir.setString(2, "descricao");
                    stmtInserir.setString(3, "pincelada.png");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Veladura");
                    stmtInserir.setString(2, "descricao");
                    stmtInserir.setString(3, "veladura.png");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Esfumado");
                    stmtInserir.setString(2, "descricao");
                    stmtInserir.setString(3, "esfumado.png");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Pontilhismo");
                    stmtInserir.setString(2, "descricao");
                    stmtInserir.setString(3, "pontilhismo.png");
                    stmtInserir.addBatch();

                    stmtInserir.executeBatch();
                    System.out.println("Técnicas inseridas com sucesso!");
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao inserir técnicas:");
            System.out.println(e.getMessage());
        }
    }

    private static void criarTabelaImagens() {
        String sql = "CREATE TABLE IF NOT EXISTS imagens ("
                + "id_imagem INT AUTO_INCREMENT PRIMARY KEY, "
                + "entidade VARCHAR(30) NOT NULL, "       // 'OBRA', 'AUTOR', 'ESTILO', material
                + "id_entidade INT NOT NULL, "
                + "caminho VARCHAR(255) NOT NULL, "
                + "INDEX idx_entidade (entidade, id_entidade)"
                + ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;";
        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Tabela 'imagens' verificada/criada com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela imagens:");
            System.out.println(e.getMessage());
        }
    }

    private static void criarTabelaAvaliacoesObra(){
        String sql="CREATE TABLE IF NOT EXISTS avaliacoes_obra (" +
                "id_usuario INT NOT NULL," +
                "id_obra INT NOT NULL," +
                "nivel VARCHAR(20) NOT NULL," +
                "PRIMARY KEY (id_usuario, id_obra)," +
                "FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)," +
                "FOREIGN KEY (id_obra) REFERENCES obras(id_obra)" +
                ")";
        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Tabela 'avaliacoes_obra' verificada/criada com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela avaliacoes_obra:");
            System.out.println(e.getMessage());
        }
    }

    private static void criarTabelaLeituras() {
        String sql = "CREATE TABLE IF NOT EXISTS leituras ("
                + "id_leitura INT PRIMARY KEY, "
                + "titulo VARCHAR(150) NOT NULL, "
                + "texto TEXT)";
        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Tabela 'leituras' verificada/criada com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela leituras:");
            System.out.println(e.getMessage());
        }
    }

    private static void inserirLeiturasSeVazia() {
        String sqlInserir = "INSERT IGNORE INTO leituras (id_leitura, titulo, texto) VALUES "
                + "(1, 'Impressionismo', 'Impressionismo é o termo usado para designar uma corrente pictórica que "
                + "tem origem na França, entre as décadas de 1860 e 1880, e constitui um momento inaugural da arte moderna. A origem do nome remonta a um texto jornalístico "
                + "que, inspirado na tela Impressão, Sol Nascente, 1872, de Claude Monet (1840-1926), rotula de Exposição dos Impressionistas a primeira apresentação pública dos novos "
                + "artistas no estúdio do fotógrafo Nadar (1820-1910), em 1874. A essa exposição seguem-se outras sete, nos anos de 1876, 1877, 1879, 1880, 1881, 1882 e 1886, que "
                + "conhecem reações hostis por parte do público e da crítica, com exceção de algumas leituras favoráveis, como as de Armand Silvestre, Duranty e Duret, este autor do "
                + "primeiro estudo analítico sobre a nova pintura, Os Pintores Impressionistas, 1878. O grupo tem sua formação associada à Académie Suisse e ao ateliê Gleyre, em "
                + "Paris, e entre seus principais integrantes estão Monet, Pierre Auguste Renoir (1841-1919), Alfred Sisley (1839-1899), Frédéric Bazille (1841-1870), Camille Pissarro "
                + "(1831-1903), Paul Cézanne (1839-1906), Edgar Degas (1834-1917), Berthe Morisot (1841-1895) e Armand Guillaumin (1841-1927).'), "
                + "(2, 'Monet e a teoria das cores', 'Essa concepção extensiva da ideia de ecologia nos permite reconsiderar a relação de Monet com o ambiente. "
                + "Talvez não como um registro documental das transformações ambientais em si, mas sim como um processo investigativo voltado à compreensão da luz e de sua interação com a natureza. "
                + "Suas pinturas, longe de serem meras testemunhas da industrialização ou dos fenômenos climáticos, operam como experimentações sensoriais em que o ambiente se apresentava como laboratório visual. "
                + "Assim, o artista não apenas observava as mudanças ao seu redor, mas as utilizava como matéria para refinar sua percepção sobre os efeitos da luminosidade sobre as cores e formas. "
                + "Seu compromisso, mais que afirmar sua preocupação ambiental, residia em uma pesquisa pictórica profundamente ancorada na maneira como o mundo visível se transformava sob diferentes condições atmosféricas. "
                + "Talvez aí a verve ecológica do pintor possa, na abrangência do termo, manifestar-se.\n\n"
                + "Claude Monet definiu sua abordagem artística com uma frase emblemática: “Outros pintores pintam uma ponte, uma casa, um barco… eu quero pintar o ar que circunda a ponte, a casa, o barco, a beleza da luz na qual existem.” "
                + "Essa perspectiva sintetiza o espírito do impressionismo, um movimento que se dedicava a capturar as sutis variações cromáticas e os efeitos da luz sobre a paisagem e os objetos, priorizando a pintura ao ar livre (en plein air). "
                + "O próprio nome do movimento tem origem em uma obra de Monet de 1872, Impression, soleil levant, que retrata o amanhecer no porto de Le Havre, na Alta Normandia. "
                + "Nessa tela, o artista demonstrava sua intenção de transmitir a atmosfera fugaz do momento por meio de pinceladas soltas e rápidas, enfatizando a percepção visual imediata.\n\n"
                + "Na segunda metade do século XIX, os pintores voltaram-se para a representação da vida moderna e à captação dos efeitos da luz sobre a tela. "
                + "Nesse período, uma convergência de interesses unia críticos de arte e pintores, ambos fascinados pelos fenômenos de luz e cor, ao mesmo tempo em que avanços científicos aprofundavam o entendimento da percepção visual. "
                + "Embora algumas descobertas já fossem conhecidas, sua difusão no meio artístico coincidiu com a ascensão dos impressionistas, impulsionando novas formas de representação pictórica.')";
        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {
            stmt.executeUpdate(sqlInserir);
            System.out.println("Leituras iniciais inseridas!");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir leituras:");
            System.out.println(e.getMessage());
        }
    }
}