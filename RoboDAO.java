import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// todo SQL do sistema fica aqui, o resto do programa só chama esses métodos
public class RoboDAO {

    // INCLUSÃO
    public boolean inserir(Robo r) {
        String sql = "INSERT INTO robo (codigo, nome, tipo, ataque, defesa, energia, vitorias, derrotas, empates, pontos) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conexao = null;
        PreparedStatement comando = null;

        try {
            conexao = Conexao.getConexao();
            comando = conexao.prepareStatement(sql);
            comando.setInt(1, r.getCodigo());
            comando.setString(2, r.getNome());
            comando.setString(3, r.getTipo());
            comando.setInt(4, r.getAtaque());
            comando.setInt(5, r.getDefesa());
            comando.setInt(6, r.getEnergiaAtual());
            comando.setInt(7, r.getVitorias());
            comando.setInt(8, r.getDerrotas());
            comando.setInt(9, r.getEmpates());
            comando.setInt(10, r.getPontos());
            comando.executeUpdate();
            return true;

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("Erro: já existe um robô com esse código no banco.");
            } else {
                System.out.println("Erro ao gravar o robô: " + e.getMessage());
            }
            return false;

        } finally {
            fechar(comando);
            Conexao.fechar(conexao);
        }
    }

    // CONSULTA DE TODOS
    public ArrayList<Robo> listar() {
        String sql = "SELECT * FROM robo ORDER BY codigo";
        ArrayList<Robo> lista = new ArrayList<>();
        Connection conexao = null;
        PreparedStatement comando = null;
        ResultSet resultado = null;

        try {
            conexao = Conexao.getConexao();
            comando = conexao.prepareStatement(sql);
            resultado = comando.executeQuery();

            while (resultado.next()) {
                lista.add(montarRobo(resultado));
            }
            return lista;

        } catch (SQLException e) {
            System.out.println("Erro ao carregar os robôs do banco: " + e.getMessage());
            return null;

        } finally {
            fechar(resultado);
            fechar(comando);
            Conexao.fechar(conexao);
        }
    }

    // ATUALIZAÇÃO DO COMBATE
    public boolean atualizarCombate(Robo robo1, Robo robo2) {
        Connection conexao = null;

        try {
            conexao = Conexao.getConexao();
            conexao.setAutoCommit(false);

            atualizar(conexao, robo1);
            atualizar(conexao, robo2);

            conexao.commit();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao gravar o combate: " + e.getMessage());
            if (conexao != null) {
                try {
                    conexao.rollback();
                    System.out.println("Transação desfeita, nenhum dos dois robôs foi alterado no banco.");
                } catch (SQLException erroRollback) {
                    System.out.println("Erro ao desfazer a transação: " + erroRollback.getMessage());
                }
            }
            return false;

        } finally {
            Conexao.fechar(conexao);
        }
    }

    // EXCLUSÃO
    public boolean excluir(int codigo) {
        String sql = "DELETE FROM robo WHERE codigo = ?";
        Connection conexao = null;
        PreparedStatement comando = null;

        try {
            conexao = Conexao.getConexao();
            comando = conexao.prepareStatement(sql);
            comando.setInt(1, codigo);
            int linhas = comando.executeUpdate();
            if (linhas == 0) {
                System.out.println("Nenhum robô foi excluído.");
                return false;
            }
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao excluir o robô: " + e.getMessage());
            return false;

        } finally {
            fechar(comando);
            Conexao.fechar(conexao);
        }
    }

    // atualiza um robô usando a conexão da transação (não fecha a conexão aqui)
    private void atualizar(Connection conexao, Robo r) throws SQLException {
        String sql = "UPDATE robo SET energia = ?, vitorias = ?, derrotas = ?, empates = ?, pontos = ? WHERE codigo = ?";
        PreparedStatement comando = null;

        try {
            comando = conexao.prepareStatement(sql);
            comando.setInt(1, r.getEnergiaAtual());
            comando.setInt(2, r.getVitorias());
            comando.setInt(3, r.getDerrotas());
            comando.setInt(4, r.getEmpates());
            comando.setInt(5, r.getPontos());
            comando.setInt(6, r.getCodigo());
            int linhas = comando.executeUpdate();
            if (linhas == 0) {
                throw new SQLException("o robô " + r.getNome() + " (código " + r.getCodigo() + ") não existe mais no banco");
            }
        } finally {
            fechar(comando);
        }
    }

    // usa o tipo salvo no banco pra criar o objeto da subclasse certa
    private Robo montarRobo(ResultSet resultado) throws SQLException {
        int codigo = resultado.getInt("codigo");
        String nome = resultado.getString("nome");
        String tipo = resultado.getString("tipo");
        int ataque = resultado.getInt("ataque");
        int defesa = resultado.getInt("defesa");
        int energia = resultado.getInt("energia");
        int vitorias = resultado.getInt("vitorias");
        int derrotas = resultado.getInt("derrotas");
        int empates = resultado.getInt("empates");
        int pontos = resultado.getInt("pontos");

        if (tipo.equals("OFENSIVO")) {
            return new RoboOfensivo(codigo, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
        } else if (tipo.equals("DEFENSIVO")) {
            return new RoboDefensivo(codigo, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
        } else if (tipo.equals("EQUILIBRADO")) {
            return new RoboEquilibrado(codigo, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
        } else {
            throw new SQLException("Tipo de robô desconhecido no banco: " + tipo);
        }
    }

    private void fechar(PreparedStatement comando) {
        if (comando != null) {
            try {
                comando.close();
            } catch (SQLException e) {
                System.out.println("Erro ao fechar o comando.");
            }
        }
    }

    private void fechar(ResultSet resultado) {
        if (resultado != null) {
            try {
                resultado.close();
            } catch (SQLException e) {
                System.out.println("Erro ao fechar o resultado da consulta.");
            }
        }
    }
}
