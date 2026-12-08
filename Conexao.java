import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;


public class Conexao {
    private static final String ARQUIVO = "db.properties";

    public static Connection getConexao() throws SQLException {
        Properties config = new Properties();
        FileInputStream arquivo = null;

        try {
            arquivo = new FileInputStream(ARQUIVO);
            config.load(arquivo);
        } catch (IOException e) {
            throw new SQLException("Não foi possível ler o arquivo " + ARQUIVO + ". Copie o db.properties.exemplo e preencha os dados.");
        } finally {
            if (arquivo != null) {
                try {
                    arquivo.close();
                } catch (IOException e) {
                    System.out.println("Erro ao fechar o arquivo de configuração.");
                }
            }
        }

        try {
            Class.forName(config.getProperty("driver"));
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver do banco não encontrado: " + config.getProperty("driver"));
        }

        return DriverManager.getConnection(config.getProperty("url"), config.getProperty("usuario"), config.getProperty("senha"));
    }

    public static void fechar(Connection conexao) {
        if (conexao != null) {
            try {
                conexao.close();
            } catch (SQLException e) {
                System.out.println("Erro ao fechar a conexão.");
            }
        }
    }
}
