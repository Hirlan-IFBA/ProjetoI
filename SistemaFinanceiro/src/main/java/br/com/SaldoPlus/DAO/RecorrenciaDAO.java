
package br.com.SaldoPlus.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import br.com.SaldoPlus.connection.Conexao;
import br.com.SaldoPlus.Model.RecorrenciaModel;

public class RecorrenciaDAO {

    private Connection conexao = null;
    private PreparedStatement pstmt = null;
    private ResultSet rs = null;

    /*
     * =========================================================
     * CADASTRAR RECORRÊNCIA
     *
     * Retorna o ID gerado pelo MySQL.
     * =========================================================
     */

    public int cadastrar(RecorrenciaModel recorrencia) {

        String sql =
                "INSERT INTO recorrencia "
                + "(frequencia, data_inicio, data_fim, repeticoes, valor_atual) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {

            conexao = Conexao.getConnection();

            pstmt = conexao.prepareStatement(
                    sql,
                    java.sql.Statement.RETURN_GENERATED_KEYS
            );

            pstmt.setString(
                    1,
                    recorrencia.getFrequencia()
            );

            pstmt.setString(
                    2,
                    recorrencia.getDataInicio()
            );

            if (recorrencia.getDataFim() != null
                    && !recorrencia.getDataFim().isEmpty()) {

                pstmt.setString(
                        3,
                        recorrencia.getDataFim()
                );

            } else {

                pstmt.setNull(
                        3,
                        java.sql.Types.VARCHAR
                );
            }

            pstmt.setInt(
                    4,
                    recorrencia.getRepeticoes()
            );

            pstmt.setDouble(
                    5,
                    recorrencia.getValorAtual()
            );

            pstmt.executeUpdate();

            rs = pstmt.getGeneratedKeys();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(
                    conexao,
                    pstmt,
                    rs
            );
        }

        return 0;
    }


    /*
     * =========================================================
     * BUSCAR POR ID
     * =========================================================
     */

    public RecorrenciaModel buscarPorID(
            int idRecorrencia) {

        String sql =
                "SELECT * FROM recorrencia "
                + "WHERE id_recorrencia = ?";

        try {

            conexao = Conexao.getConnection();

            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(
                    1,
                    idRecorrencia
            );

            rs = pstmt.executeQuery();

            if (rs.next()) {

                RecorrenciaModel recorrencia =
                        new RecorrenciaModel();

                recorrencia.setID_Recorrencia(
                        rs.getInt("id_recorrencia")
                );

                recorrencia.setFrequencia(
                        rs.getString("frequencia")
                );

                recorrencia.setDataInicio(
                        rs.getString("data_inicio")
                );

                recorrencia.setDataFim(
                        rs.getString("data_fim")
                );

                recorrencia.setRepeticoes(
                        rs.getInt("repeticoes")
                );
                recorrencia.setValorAtual(
                        rs.getDouble("valor_atual")
                );

                return recorrencia;
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(
                    conexao,
                    pstmt,
                    rs
            );
        }

        return null;
    }


    /*
     * =========================================================
     * EXCLUIR RECORRÊNCIA
     * =========================================================
     */

    public boolean excluir(
            int idRecorrencia) {

        String sql =
                "DELETE FROM recorrencia "
                + "WHERE id_recorrencia = ?";

        try {

            conexao = Conexao.getConnection();

            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(
                    1,
                    idRecorrencia
            );

            int linhasAfetadas =
                    pstmt.executeUpdate();

            return linhasAfetadas > 0;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;

        } finally {

            Conexao.closeConnection(
                    conexao,
                    pstmt
            );
        }
    }
    public boolean atualizarValor(
            int idRecorrencia,
            double novoValor) {

        String sql =
                "UPDATE recorrencia "
                + "SET valor_atual = ? "
                + "WHERE id_recorrencia = ?";

        try {

            conexao = Conexao.getConnection();

            pstmt =
                    conexao.prepareStatement(sql);

            pstmt.setDouble(
                    1,
                    novoValor
            );

            pstmt.setInt(
                    2,
                    idRecorrencia
            );

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;

        } finally {

            Conexao.closeConnection(
                    conexao,
                    pstmt
            );
        }
    }
}
