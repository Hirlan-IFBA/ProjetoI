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

            System.out.println("====================================");
            System.out.println("DAO - CADASTRANDO CONTA");
            System.out.println("CPF: " + conta.getUsuarioCPF());
            System.out.println("Nome: " + conta.getNomeConta());
            System.out.println("Tipo: " + conta.getTipoConta());
            System.out.println("Saldo: " + conta.getSaldoInicial());
            System.out.println("Banco: " + conta.getBanco());
            System.out.println("Ativa: " + conta.isAtiva());

            conexao = Conexao.getConnection();

            System.out.println("Conexão com banco OK.");

            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, conta.getUsuarioCPF());
            pstmt.setString(2, conta.getNomeConta());
            pstmt.setString(3, conta.getTipoConta());
            pstmt.setDouble(4, conta.getSaldoInicial());
            pstmt.setString(5, conta.getBanco());
            pstmt.setBoolean(6, conta.isAtiva());

            int linhasAfetadas = pstmt.executeUpdate();

            System.out.println(
                    "Linhas inseridas: " + linhasAfetadas);

            System.out.println("====================================");

            return linhasAfetadas > 0;

        } catch (SQLException e) {

            System.out.println("====================================");
            System.out.println("ERRO SQL AO CADASTRAR CONTA");
            System.out.println("====================================");

            System.out.println("Mensagem: " + e.getMessage());
            System.out.println("Código SQL: " + e.getErrorCode());
            System.out.println("Estado SQL: " + e.getSQLState());

            e.printStackTrace();

            return false;

        } finally {

            Conexao.closeConnection(
                    conexao,
                    pstmt
            );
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
    
    public boolean possuiMovimentacoes(int idConta) {

        String sql =
                "SELECT COUNT(*) AS total " +
                "FROM transferencia " +
                "WHERE conta_financeira_id = ?";

        try {

            conexao = Conexao.getConnection();

            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idConta);

            rs = pstmt.executeQuery();

            if (rs.next()) {

                return rs.getInt("total") > 0;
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

        return false;
    }

    
    public boolean excluir(int id) {

        String sql =
                "DELETE FROM conta_financeira " +
                "WHERE id_conta_financeira = ?";

        try {

            conexao = Conexao.getConnection();

            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, id);

            int linhas =
                    pstmt.executeUpdate();

            return linhas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "ERRO AO EXCLUIR CONTA: "
                    + e.getMessage()
            );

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