package br.com.SaldoPlus.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.SaldoPlus.connection.Conexao;
import br.com.SaldoPlus.Model.UsuarioModel;

public class UsuarioDAO {

    private Connection conexao = null;
    private PreparedStatement pstmt = null;
    private ResultSet rs = null;

   
    public boolean cadastrar(UsuarioModel usuario) {

        String sql = "INSERT INTO usuario (CPF, nome, email, senha) VALUES (?, ?, ?, ?)";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, usuario.getCPF());
            pstmt.setString(2, usuario.getNome());
            pstmt.setString(3, usuario.getEmail());
            pstmt.setString(4, usuario.getSenha());

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

    public UsuarioModel login(String email, String senha) {

        String sql = "SELECT * FROM usuario WHERE email = ? AND senha = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, email);
            pstmt.setString(2, senha);

            rs = pstmt.executeQuery();

            if (rs.next()) {

                UsuarioModel usuario = new UsuarioModel();

                usuario.setCPF(rs.getString("CPF"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));

                return usuario;

            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return null;

    }


    public UsuarioModel buscarCPF(String cpf) {

        String sql = "SELECT * FROM usuario WHERE CPF = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, cpf);

            rs = pstmt.executeQuery();

            if (rs.next()) {

                UsuarioModel usuario = new UsuarioModel();

                usuario.setCPF(rs.getString("CPF"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));

                return usuario;

            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return null;

    }


    public boolean atualizar(UsuarioModel usuario) {

        String sql = "UPDATE usuario SET nome = ?, email = ?, senha = ? WHERE CPF = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, usuario.getNome());
            pstmt.setString(2, usuario.getEmail());
            pstmt.setString(3, usuario.getSenha());
            pstmt.setString(4, usuario.getCPF());

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

  
    public boolean excluir(String cpf) {

        String sql = "DELETE FROM usuario WHERE CPF = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, cpf);

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }
    
    public boolean alterarSenha(
            String cpf,
            String senhaAtual,
            String novaSenha) {

        String sqlVerificar =
                "SELECT senha "
                + "FROM usuario "
                + "WHERE CPF = ?";

        String senhaBanco = null;

        try {

            conexao = Conexao.getConnection();

            pstmt = conexao.prepareStatement(
                    sqlVerificar
            );

            pstmt.setString(
                    1,
                    cpf
            );

            rs = pstmt.executeQuery();

            if (rs.next()) {

                senhaBanco =
                        rs.getString("senha");

            } else {

                return false;
            }

        } catch (SQLException e) {

            e.printStackTrace();

            return false;

        } finally {

            Conexao.closeConnection(
                    conexao,
                    pstmt,
                    rs
            );
        }


        /*
         * Verifica a senha atual.
         */

        if (!senhaBanco.equals(senhaAtual)) {

            return false;
        }


        /*
         * Atualiza a senha.
         */

        String sqlAtualizar =
                "UPDATE usuario "
                + "SET senha = ? "
                + "WHERE CPF = ?";

        try {

            conexao =
                    Conexao.getConnection();

            pstmt =
                    conexao.prepareStatement(
                            sqlAtualizar
                    );

            pstmt.setString(
                    1,
                    novaSenha
            );

            pstmt.setString(
                    2,
                    cpf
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