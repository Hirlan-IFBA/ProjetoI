package br.com.SaldoPlus.DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import br.com.SaldoPlus.connection.Conexao;
import br.com.SaldoPlus.Model.TransferenciaModel;

public class TransferenciaDAO {

    private Connection conexao = null;
    private PreparedStatement pstmt = null;
    private ResultSet rs = null;

    // Cadastrar Transferência
    public boolean cadastrar(TransferenciaModel transferencia) {

        String sql = "INSERT INTO transferencia "
                + "(conta_financeira_id, categoria_id, recorrencia_id, "
                + "tipo_transferencia, status_transferencia, "
                + "valor_transferencia, data_transferencia, "
                + "recorrente, desc_transferencia) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, transferencia.getContaFinanceiraID());
            pstmt.setInt(2, transferencia.getCategoriaID());

            if (transferencia.getRecorrenciaID() != null) {
                pstmt.setInt(3, transferencia.getRecorrenciaID());
            } else {
                pstmt.setNull(3, java.sql.Types.INTEGER);
            }

            pstmt.setString(4, transferencia.getTipoTransferencia());
            pstmt.setString(5, transferencia.getStatusTransferencia());
            pstmt.setDouble(6, transferencia.getValorTransferencia());
            pstmt.setDate(7, transferencia.getDataTransferencia());
            pstmt.setBoolean(8, transferencia.isRecorrente());
            pstmt.setString(9, transferencia.getDescTransferencia());

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

    // Buscar Transferência por ID
    public TransferenciaModel buscarPorID(int idTransferencia) {

        String sql = "SELECT * FROM transferencia "
                + "WHERE id_transferencia = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idTransferencia);

            rs = pstmt.executeQuery();

            if (rs.next()) {

                TransferenciaModel transferencia = new TransferenciaModel();

                transferencia.setID_Transferencia(
                        rs.getInt("id_transferencia"));

                transferencia.setContaFinanceiraID(
                        rs.getInt("conta_financeira_id"));

                transferencia.setCategoriaID(
                        rs.getInt("categoria_id"));

                int recorrenciaID = rs.getInt("recorrencia_id");

                if (rs.wasNull()) {
                    transferencia.setRecorrenciaID(null);
                } else {
                    transferencia.setRecorrenciaID(recorrenciaID);
                }

                transferencia.setTipoTransferencia(
                        rs.getString("tipo_transferencia"));

                transferencia.setStatusTransferencia(
                        rs.getString("status_transferencia"));

                transferencia.setValorTransferencia(
                        rs.getDouble("valor_transferencia"));

                transferencia.setDataTransferencia(
                        rs.getDate("data_transferencia"));

                transferencia.setRecorrente(
                        rs.getBoolean("recorrente"));

                transferencia.setDescTransferencia(
                        rs.getString("desc_transferencia"));

                return transferencia;
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return null;

    }

    // Listar todas as Transferências
    public ArrayList<TransferenciaModel> listar() {

        ArrayList<TransferenciaModel> lista = new ArrayList<>();

        String sql = "SELECT * FROM transferencia "
                + "ORDER BY data_transferencia";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            rs = pstmt.executeQuery();

            while (rs.next()) {

                TransferenciaModel transferencia = new TransferenciaModel();

                transferencia.setID_Transferencia(
                        rs.getInt("id_transferencia"));

                transferencia.setContaFinanceiraID(
                        rs.getInt("conta_financeira_id"));

                transferencia.setCategoriaID(
                        rs.getInt("categoria_id"));

                int recorrenciaID = rs.getInt("recorrencia_id");

                if (rs.wasNull()) {
                    transferencia.setRecorrenciaID(null);
                } else {
                    transferencia.setRecorrenciaID(recorrenciaID);
                }

                transferencia.setTipoTransferencia(
                        rs.getString("tipo_transferencia"));

                transferencia.setStatusTransferencia(
                        rs.getString("status_transferencia"));

                transferencia.setValorTransferencia(
                        rs.getDouble("valor_transferencia"));

                transferencia.setDataTransferencia(
                        rs.getDate("data_transferencia"));

                transferencia.setRecorrente(
                        rs.getBoolean("recorrente"));

                transferencia.setDescTransferencia(
                        rs.getString("desc_transferencia"));

                lista.add(transferencia);
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return lista;

    }

    // Atualizar Transferência
    public boolean atualizar(TransferenciaModel transferencia) {

        String sql = "UPDATE transferencia SET "
                + "conta_financeira_id = ?, "
                + "categoria_id = ?, "
                + "recorrencia_id = ?, "
                + "tipo_transferencia = ?, "
                + "status_transferencia = ?, "
                + "valor_transferencia = ?, "
                + "data_transferencia = ?, "
                + "recorrente = ?, "
                + "desc_transferencia = ? "
                + "WHERE id_transferencia = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, transferencia.getContaFinanceiraID());
            pstmt.setInt(2, transferencia.getCategoriaID());

            if (transferencia.getRecorrenciaID() != null) {
                pstmt.setInt(3, transferencia.getRecorrenciaID());
            } else {
                pstmt.setNull(3, java.sql.Types.INTEGER);
            }

            pstmt.setString(4, transferencia.getTipoTransferencia());
            pstmt.setString(5, transferencia.getStatusTransferencia());
            pstmt.setDouble(6, transferencia.getValorTransferencia());
            pstmt.setDate(7, transferencia.getDataTransferencia());
            pstmt.setBoolean(8, transferencia.isRecorrente());
            pstmt.setString(9, transferencia.getDescTransferencia());
            pstmt.setInt(10, transferencia.getID_Transferencia());

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

    // Excluir Transferência
    public boolean excluir(int idTransferencia) {

        String sql = "DELETE FROM transferencia "
                + "WHERE id_transferencia = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idTransferencia);

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

    // Listar Transferências de uma Conta
    public ArrayList<TransferenciaModel> listarPorConta(
            int idConta) {

        ArrayList<TransferenciaModel> lista = new ArrayList<>();

        String sql = "SELECT * FROM transferencia "
                + "WHERE conta_financeira_id = ? "
                + "ORDER BY data_transferencia";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idConta);

            rs = pstmt.executeQuery();

            while (rs.next()) {

                TransferenciaModel transferencia = new TransferenciaModel();

                transferencia.setID_Transferencia(
                        rs.getInt("id_transferencia"));

                transferencia.setContaFinanceiraID(
                        rs.getInt("conta_financeira_id"));

                transferencia.setCategoriaID(
                        rs.getInt("categoria_id"));

                int recorrenciaID = rs.getInt("recorrencia_id");

                if (rs.wasNull()) {
                    transferencia.setRecorrenciaID(null);
                } else {
                    transferencia.setRecorrenciaID(recorrenciaID);
                }

                transferencia.setTipoTransferencia(
                        rs.getString("tipo_transferencia"));

                transferencia.setStatusTransferencia(
                        rs.getString("status_transferencia"));

                transferencia.setValorTransferencia(
                        rs.getDouble("valor_transferencia"));

                transferencia.setDataTransferencia(
                        rs.getDate("data_transferencia"));

                transferencia.setRecorrente(
                        rs.getBoolean("recorrente"));

                transferencia.setDescTransferencia(
                        rs.getString("desc_transferencia"));

                lista.add(transferencia);
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return lista;

    }

    // Listar Transferências por Período
    public ArrayList<TransferenciaModel> listarPorPeriodo(
            int idConta, Date dataInicio, Date dataFim) {

        ArrayList<TransferenciaModel> lista = new ArrayList<>();

        String sql = "SELECT * FROM transferencia "
                + "WHERE conta_financeira_id = ? "
                + "AND data_transferencia BETWEEN ? AND ? "
                + "ORDER BY data_transferencia";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idConta);
            pstmt.setDate(2, dataInicio);
            pstmt.setDate(3, dataFim);

            rs = pstmt.executeQuery();

            while (rs.next()) {

                TransferenciaModel transferencia = new TransferenciaModel();

                transferencia.setID_Transferencia(
                        rs.getInt("id_transferencia"));

                transferencia.setContaFinanceiraID(
                        rs.getInt("conta_financeira_id"));

                transferencia.setCategoriaID(
                        rs.getInt("categoria_id"));

                int recorrenciaID = rs.getInt("recorrencia_id");

                if (rs.wasNull()) {
                    transferencia.setRecorrenciaID(null);
                } else {
                    transferencia.setRecorrenciaID(recorrenciaID);
                }

                transferencia.setTipoTransferencia(
                        rs.getString("tipo_transferencia"));

                transferencia.setStatusTransferencia(
                        rs.getString("status_transferencia"));

                transferencia.setValorTransferencia(
                        rs.getDouble("valor_transferencia"));

                transferencia.setDataTransferencia(
                        rs.getDate("data_transferencia"));

                transferencia.setRecorrente(
                        rs.getBoolean("recorrente"));

                transferencia.setDescTransferencia(
                        rs.getString("desc_transferencia"));

                lista.add(transferencia);
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return lista;

    }
    
    // Calcular Saldo Atual
    public double calcularSaldoAtual(int idConta) {

        String sql = "SELECT "
                + "c.saldo_inicial + "
                + "COALESCE(SUM("
                + "CASE "
                + "WHEN t.tipo_transferencia = 'Entrada' "
                + "THEN t.valor_transferencia "
                + "WHEN t.tipo_transferencia = 'Saída' "
                + "THEN -t.valor_transferencia "
                + "ELSE 0 "
                + "END"
                + "), 0) AS saldo "
                + "FROM conta_financeira c "
                + "LEFT JOIN transferencia t "
                + "ON c.id_conta_financeira = t.conta_financeira_id "
                + "AND t.status_transferencia = 'Na Conta' "
                + "WHERE c.id_conta_financeira = ? "
                + "GROUP BY c.saldo_inicial";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idConta);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("saldo");
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return 0.0;

    }

    // Calcular Saldo Futuro
    public double calcularSaldoFuturo(
            int idConta, Date dataFinal) {

        String sql = "SELECT "
                + "c.saldo_inicial + "
                + "COALESCE(SUM("
                + "CASE "
                + "WHEN t.tipo_transferencia = 'Entrada' "
                + "THEN t.valor_transferencia "
                + "WHEN t.tipo_transferencia = 'Saída' "
                + "THEN -t.valor_transferencia "
                + "ELSE 0 "
                + "END"
                + "), 0) AS saldo "
                + "FROM conta_financeira c "
                + "LEFT JOIN transferencia t "
                + "ON c.id_conta_financeira = t.conta_financeira_id "
                + "AND t.data_transferencia <= ? "
                + "WHERE c.id_conta_financeira = ? "
                + "GROUP BY c.saldo_inicial";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setDate(1, dataFinal);
            pstmt.setInt(2, idConta);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("saldo");
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return 0.0;

    }

    // Total de Entradas
    public double totalEntradas(int idConta) {

        String sql = "SELECT COALESCE(SUM(valor_transferencia), 0) "
                + "AS total "
                + "FROM transferencia "
                + "WHERE conta_financeira_id = ? "
                + "AND tipo_transferencia = 'Entrada'";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idConta);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("total");
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return 0.0;

    }

    // Total de Saídas
    public double totalSaidas(int idConta) {

        String sql = "SELECT COALESCE(SUM(valor_transferencia), 0) "
                + "AS total "
                + "FROM transferencia "
                + "WHERE conta_financeira_id = ? "
                + "AND tipo_transferencia = 'Saída'";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idConta);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("total");
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return 0.0;

    }

}
