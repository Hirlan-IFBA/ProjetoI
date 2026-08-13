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

  
    public boolean cadastrar(RecorrenciaModel recorrencia) {

        String sql = "INSERT INTO recorrencia "
                + "(frequencia, data_inicio, data_fim, repeticoes) "
                + "VALUES (?, ?, ?, ?)";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, recorrencia.getFrequencia());
            pstmt.setString(2, recorrencia.getDataInicio());
            pstmt.setString(3, recorrencia.getDataFim());
            pstmt.setInt(4, recorrencia.getRepeticoes());

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }


    public RecorrenciaModel buscarPorID(int idRecorrencia) {

        String sql = "SELECT * FROM recorrencia WHERE id_recorrencia = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idRecorrencia);

            rs = pstmt.executeQuery();

            if (rs.next()) {

                RecorrenciaModel recorrencia = new RecorrenciaModel();

                recorrencia.setID_Recorrencia(rs.getInt("id_recorrencia"));
                recorrencia.setFrequencia(rs.getString("frequencia"));
                recorrencia.setDataInicio(rs.getString("data_inicio"));
                recorrencia.setDataFim(rs.getString("data_fim"));
                recorrencia.setRepeticoes(rs.getInt("repeticoes"));

                return recorrencia;
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return null;

    }


    public boolean excluir(int idRecorrencia) {

        String sql = "DELETE FROM recorrencia WHERE id_recorrencia = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idRecorrencia);

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

}