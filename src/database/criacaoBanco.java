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

    public static void criarTabelasSeNaoExistem() {
        criarDatabaseSeNaoExistir();
        criarTabelaUsuarios();
        criarTabelaEstilos();
        inserirEstilosSeVazia();
        criarTabelaMateriais();
        inserirMateriaisSeVazia();
        criarTabelaAutores();
        inserirAutoresSeVazia();
        criarTabelaObras();
    }

    private static void criarDatabaseSeNaoExistir() {
        String sqlDatabase = "CREATE DATABASE IF NOT EXISTS artiva";

        try (Connection conexao = DriverManager.getConnection(URL_SEM_DB, USUARIO, SENHA);
             Statement stmt = conexao.createStatement()) {

            stmt.executeUpdate(sqlDatabase);
            System.out.println("Database 'artiva' verificado/criado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar database:");
            System.out.println(e.getMessage());
        }
    }

    private static void criarTabelaUsuarios() {
        String sqlUsuarios = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "id_usuario INT AUTO_INCREMENT PRIMARY KEY," +
                "nome VARCHAR(100) NOT NULL," +
                "nivel VARCHAR(50) NOT NULL" +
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

    private static void criarTabelaEstilos() {
        String sqlEstilos = "CREATE TABLE IF NOT EXISTS estilosArtisticos (" +
                "id_estilo INT AUTO_INCREMENT PRIMARY KEY," +
                "nome VARCHAR(100) NOT NULL," +
                "descricao TEXT NOT NULL," +
                "nivel_dificuldade VARCHAR(50) NOT NULL" +
                ")";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            stmt.executeUpdate(sqlEstilos);
            System.out.println("Tabela 'estilosArtisticos' verificada/criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela estilos:");
            System.out.println(e.getMessage());
        }
    }

    private static void inserirEstilosSeVazia() {
        String sqlVerificar = "SELECT COUNT(*) as total FROM estilosArtisticos";
        String sqlInserir = "INSERT INTO estilosArtisticos (nome, descricao, nivel_dificuldade) VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            var resultado = stmt.executeQuery(sqlVerificar);
            resultado.next();

            if (resultado.getInt("total") == 0) {
                try (var stmtInserir = conexao.prepareStatement(sqlInserir)) {

                    stmtInserir.setString(1, "Impressionismo");
                    stmtInserir.setString(2, "Estilo focado em capturar luz e movimento com pinceladas soltas.");
                    stmtInserir.setString(3, "INICIANTE");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Cubismo");
                    stmtInserir.setString(2, "Estilo que decompõe formas em formas geométricas.");
                    stmtInserir.setString(3, "INTERMEDIARIO");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Expressionismo");
                    stmtInserir.setString(2, "Estilo que busca expressar emoções através de cores e formas distorcidas.");
                    stmtInserir.setString(3, "AVANÇADO");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Realismo");
                    stmtInserir.setString(2, "Estilo que busca representar a realidade com fidelidade.");
                    stmtInserir.setString(3, "INTERMEDIARIO");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Surrealismo");
                    stmtInserir.setString(2, "Estilo focado em explorar o inconsciente e criar mundos imaginários.");
                    stmtInserir.setString(3, "AVANÇADO");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Pop Art");
                    stmtInserir.setString(2, "Movimento artístico que utiliza cores vibrantes e elementos da cultura popular.");
                    stmtInserir.setString(3, "INICIANTE");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Arte Naïf");
                    stmtInserir.setString(2, "Arte caracterizada pela espontaneidade, simplicidade e representação intuitiva.");
                    stmtInserir.setString(3, "INTERMEDIARIO");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Arte Metafísica");
                    stmtInserir.setString(2, "Estilo que explora cenários misteriosos, perspectivas incomuns e atmosferas enigmáticas.");
                    stmtInserir.setString(3, "INTERMEDIARIO");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Romantismo");
                    stmtInserir.setString(2, "Movimento que valoriza emoções, sentimentos, natureza e dramaticidade.");
                    stmtInserir.setString(3, "AVANCADO");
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

    private static void criarTabelaMateriais() {
        String sqlMateriais = "CREATE TABLE IF NOT EXISTS materiais (" +
                "id_material INT AUTO_INCREMENT PRIMARY KEY," +
                "nome VARCHAR(100) NOT NULL," +
                "descricao TEXT NOT NULL," +
                "tipo VARCHAR(50) NOT NULL" +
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
        String sqlInserir = "INSERT INTO materiais (nome, descricao, tipo) VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            var resultado = stmt.executeQuery(sqlVerificar);
            resultado.next();

            if (resultado.getInt("total") == 0) {
                try (var stmtInserir = conexao.prepareStatement(sqlInserir)) {

                    stmtInserir.setString(1, "Tinta Acrílica");
                    stmtInserir.setString(2, "Tinta versátil e de secagem rápida");
                    stmtInserir.setString(3, "TINTA");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Tinta a Óleo");
                    stmtInserir.setString(2, "Tinta de alta qualidade para pinturas clássicas");
                    stmtInserir.setString(3, "TINTA");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Pincel Redondo");
                    stmtInserir.setString(2, "Pincel ideal para detalhes e traços finos");
                    stmtInserir.setString(3, "PINCEL");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Pincel Chato");
                    stmtInserir.setString(2, "Pincel para coberturas amplas");
                    stmtInserir.setString(3, "PINCEL");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Tela 30x40");
                    stmtInserir.setString(2, "Tela de linho pré-preparada");
                    stmtInserir.setString(3, "SUPORTE");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Papel Aquarela");
                    stmtInserir.setString(2, "Papel de alta qualidade para aquarela");
                    stmtInserir.setString(3, "SUPORTE");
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

    private static void criarTabelaAutores() {
        String sqlAutores = "CREATE TABLE IF NOT EXISTS autores (" +
                "id_autor INT AUTO_INCREMENT PRIMARY KEY," +
                "nome VARCHAR(100) NOT NULL," +
                "biografia TEXT NOT NULL," +
                "periodo VARCHAR(100) NOT NULL," +
                "nacionalidade VARCHAR(50) NOT NULL" +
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
        String sqlInserir = "INSERT INTO autores (nome, biografia, periodo, nacionalidade) VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {

            var resultado = stmt.executeQuery(sqlVerificar);
            resultado.next();

            if (resultado.getInt("total") == 0) {
                try (var stmtInserir = conexao.prepareStatement(sqlInserir)) {

                    stmtInserir.setString(1, "Claude Monet");
                    stmtInserir.setString(2, "Pintor impressionista francês, conhecido pelas séries de nenúfares e jardins.");
                    stmtInserir.setString(3, "1840-1926");
                    stmtInserir.setString(4, "França");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Vincent van Gogh");
                    stmtInserir.setString(2, "Pintor holandês pós-impressionista com estilo expressivo e cores vibrantes.");
                    stmtInserir.setString(3, "1853-1890");
                    stmtInserir.setString(4, "Holanda");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Pablo Picasso");
                    stmtInserir.setString(2, "Pintor espanhol, co-fundador do cubismo, revolucionou a arte moderna.");
                    stmtInserir.setString(3, "1881-1973");
                    stmtInserir.setString(4, "Espanha");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Edvard Munch");
                    stmtInserir.setString(2, "Pintor norueguês expressionista, autor do famoso 'O Grito'.");
                    stmtInserir.setString(3, "1863-1944");
                    stmtInserir.setString(4, "Noruega");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "Frida Kahlo");
                    stmtInserir.setString(2, "Pintora mexicana conhecida por seus autorretratos e obras surrealistas.");
                    stmtInserir.setString(3, "1907-1954");
                    stmtInserir.setString(4, "México");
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

    private static void criarTabelaObras() {
        String sqlObras = "CREATE TABLE IF NOT EXISTS obras ("
                + "id_obra INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nome TEXT NOT NULL, "
                + "descricao TEXT, "
                + "autor TEXT, "
                + "caminho_imagem TEXT"
                + ")";
        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {
            stmt.execute(sqlObras);
            System.out.println("Tabela obras criada/verificada!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela obras:");
            System.out.println(e.getMessage());
        }
    }
    private static void inserirObrasSeVazia() {
        String sqlVerificar = "SELECT COUNT(*) as total FROM obras";
        String sqlInserir = "INSERT INTO obras (nome, descricao, autor, caminho_imagem) "
                + "VALUES (?, ?, ?, ?)";
        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement()) {
            var resultado = stmt.executeQuery(sqlVerificar);
            resultado.next();
            if (resultado.getInt("total") == 0) {
                try (var stmtInserir = conexao.prepareStatement(sqlInserir)) {
                    stmtInserir.setString(1, "Impressão, Nascer do Sol");
                    stmtInserir.setString(2, "Pintura que retrata o porto de Le Havre ao amanhecer, com pinceladas soltas e atmosfera luminosa.");
                    stmtInserir.setString(3, "Claude Monet");
                    stmtInserir.setString(4, "/images/monet1.jpg");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "A Noite Estrelada");
                    stmtInserir.setString(2, "Paisagem noturna marcada por um céu expressivo, estrelas brilhantes e movimentos circulares.");
                    stmtInserir.setString(3, "Vincent van Gogh");
                    stmtInserir.setString(4, "/images/vangogh1.jpg");
                    stmtInserir.addBatch();

                    stmtInserir.setString(1, "O Grito");
                    stmtInserir.setString(2, "Obra expressionista que representa uma figura em desespero diante de uma paisagem intensa.");
                    stmtInserir.setString(3, "Edvard Munch");
                    stmtInserir.setString(4, "/images/munch1.jpg");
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
}