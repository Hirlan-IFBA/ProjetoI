package br.com.SaldoPlus.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import br.com.SaldoPlus.connection.Conexao;
import br.com.SaldoPlus.Model.ContaFinanceiraModel;

public class ContaFinanceiraDAO {

    private Connection conexao = null;
    private PreparedStatement pstmt = null;
    private ResultSet rs = null;

    
    public boolean cadastrar(ContaFinanceiraModel conta) {

        String sql = "INSERT INTO conta_financeira "
                + "(usuario_CPF, nome_conta, tipo_conta, saldo_inicial, banco, ativa) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, conta.getUsuarioCPF());
            pstmt.setString(2, conta.getNomeConta());
            pstmt.setString(3, conta.getTipoConta());
            pstmt.setDouble(4, conta.getSaldoInicial());
            pstmt.setString(5, conta.getBanco());
            pstmt.setBoolean(6, conta.isAtiva());

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

   
    public ArrayList<ContaFinanceiraModel> listar(String cpf) {

        ArrayList<ContaFinanceiraModel> lista = new ArrayList<>();

        String sql = "SELECT * FROM conta_financeira WHERE usuario_CPF = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, cpf);

            rs = pstmt.executeQuery();

            while (rs.next()) {

                ContaFinanceiraModel conta = new ContaFinanceiraModel();

                conta.setID_ContaFinanceira(rs.getInt("id_conta_financeira"));
                conta.setUsuarioCPF(rs.getString("usuario_CPF"));
                conta.setNomeConta(rs.getString("nome_conta"));
                conta.setTipoConta(rs.getString("tipo_conta"));
                conta.setSaldoInicial(rs.getDouble("saldo_inicial"));
                conta.setBanco(rs.getString("banco"));
                conta.setAtiva(rs.getBoolean("ativa"));

                lista.add(conta);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return lista;

    }

    
    public ContaFinanceiraModel buscarPorID(int id) {

        String sql = "SELECT * FROM conta_financeira WHERE id_conta_financeira = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, id);

            rs = pstmt.executeQuery();

            if (rs.next()) {

                ContaFinanceiraModel conta = new ContaFinanceiraModel();

                conta.setID_ContaFinanceira(rs.getInt("id_conta_financeira"));
                conta.setUsuarioCPF(rs.getString("usuario_CPF"));
                conta.setNomeConta(rs.getString("nome_conta"));
                conta.setTipoConta(rs.getString("tipo_conta"));
                conta.setSaldoInicial(rs.getDouble("saldo_inicial"));
                conta.setBanco(rs.getString("banco"));
                conta.setAtiva(rs.getBoolean("ativa"));

                return conta;

            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return null;

    }

    
    public boolean atualizar(ContaFinanceiraModel conta) {

        String sql = "UPDATE conta_financeira SET "
                + "nome_conta=?, tipo_conta=?, saldo_inicial=?, banco=?, ativa=? "
                + "WHERE id_conta_financeira=?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, conta.getNomeConta());
            pstmt.setString(2, conta.getTipoConta());
            pstmt.setDouble(3, conta.getSaldoInicial());
            pstmt.setString(4, conta.getBanco());
            pstmt.setBoolean(5, conta.isAtiva());
            pstmt.setInt(6, conta.getID_ContaFinanceira());

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

    
    public boolean excluir(int id) {

        String sql = "DELETE FROM conta_financeira WHERE id_conta_financeira = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, id);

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