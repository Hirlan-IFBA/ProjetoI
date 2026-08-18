package br.com.SaldoPlus.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import br.com.SaldoPlus.connection.Conexao;
import br.com.SaldoPlus.Model.CategoriaModel;

public class CategoriaDAO {

    private Connection conexao = null;
    private PreparedStatement pstmt = null;
    private ResultSet rs = null;

    
    public boolean cadastrar(CategoriaModel categoria) {

        String sql = "INSERT INTO categoria "
                + "(usuario_CPF, nome_categoria, tipo_categoria, desc_categoria) "
                + "VALUES (?, ?, ?, ?)";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, categoria.getUsuarioCPF());
            pstmt.setString(2, categoria.getNomeCategoria());
            pstmt.setString(3, categoria.getTipoCategoria());
            pstmt.setString(4, categoria.getDescCategoria());

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

   
    public ArrayList<CategoriaModel> listar() {

        ArrayList<CategoriaModel> lista = new ArrayList<>();

        String sql = "SELECT * FROM categoria " + "ORDER BY nome_categoria";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            rs = pstmt.executeQuery();

            while (rs.next()) {

                CategoriaModel categoria = new CategoriaModel();

                categoria.setID_Categoria(
                        rs.getInt("id_categoria"));

                categoria.setUsuarioCPF(
                        rs.getString("usuario_CPF"));

                categoria.setNomeCategoria(
                        rs.getString("nome_categoria"));

                categoria.setTipoCategoria(
                        rs.getString("tipo_categoria"));

                categoria.setDescCategoria(
                        rs.getString("desc_categoria"));

                lista.add(categoria);
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return lista;

    }

  
    public ArrayList<CategoriaModel> listarPorUsuario(String cpf) {

        ArrayList<CategoriaModel> lista = new ArrayList<>();

        String sql = "SELECT * FROM categoria "
                + "WHERE usuario_CPF = ? "
                + "ORDER BY nome_categoria";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, cpf);

            rs = pstmt.executeQuery();

            while (rs.next()) {

                CategoriaModel categoria = new CategoriaModel();

                categoria.setID_Categoria(
                        rs.getInt("id_categoria"));

                categoria.setUsuarioCPF(
                        rs.getString("usuario_CPF"));

                categoria.setNomeCategoria(
                        rs.getString("nome_categoria"));

                categoria.setTipoCategoria(
                        rs.getString("tipo_categoria"));

                categoria.setDescCategoria(
                        rs.getString("desc_categoria"));

                lista.add(categoria);
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return lista;

    }

  
    public ArrayList<CategoriaModel> listarPorTipo(
            String cpf, String tipo) {

        ArrayList<CategoriaModel> lista = new ArrayList<>();

        String sql = "SELECT * FROM categoria "
                + "WHERE usuario_CPF = ? "
                + "AND tipo_categoria = ? "
                + "ORDER BY nome_categoria";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, cpf);
            pstmt.setString(2, tipo);

            rs = pstmt.executeQuery();

            while (rs.next()) {

                CategoriaModel categoria = new CategoriaModel();

                categoria.setID_Categoria(
                        rs.getInt("id_categoria"));

                categoria.setUsuarioCPF(
                        rs.getString("usuario_CPF"));

                categoria.setNomeCategoria(
                        rs.getString("nome_categoria"));

                categoria.setTipoCategoria(
                        rs.getString("tipo_categoria"));

                categoria.setDescCategoria(
                        rs.getString("desc_categoria"));

                lista.add(categoria);
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return lista;

    }


    public CategoriaModel buscarID(int ID_Categoria) {

        String sql = "SELECT * FROM categoria "
                + "WHERE id_categoria = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, ID_Categoria);

            rs = pstmt.executeQuery();

            if (rs.next()) {

                CategoriaModel categoria = new CategoriaModel();

                categoria.setID_Categoria(
                        rs.getInt("id_categoria"));

                categoria.setUsuarioCPF(
                        rs.getString("usuario_CPF"));

                categoria.setNomeCategoria(
                        rs.getString("nome_categoria"));

                categoria.setTipoCategoria(
                        rs.getString("tipo_categoria"));

                categoria.setDescCategoria(
                        rs.getString("desc_categoria"));

                return categoria;
            }

        } catch (SQLException e) {

            e.printStackTrace();

        } finally {

            Conexao.closeConnection(conexao, pstmt, rs);

        }

        return null;

    }

    // Atualizar Categoria
    public boolean atualizar(CategoriaModel categoria) {

        String sql = "UPDATE categoria SET "
                + "nome_categoria = ?, "
                + "tipo_categoria = ?, "
                + "desc_categoria = ? "
                + "WHERE id_categoria = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setString(1, categoria.getNomeCategoria());
            pstmt.setString(2, categoria.getTipoCategoria());
            pstmt.setString(3, categoria.getDescCategoria());
            pstmt.setInt(4, categoria.getID_Categoria());

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

    // Excluir Categoria
    public boolean excluir(int ID_Categoria) {

        String sql = "DELETE FROM categoria "
                + "WHERE id_categoria = ?";

        try {

            conexao = Conexao.getConnection();
            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, ID_Categoria);

            pstmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            Conexao.closeConnection(conexao, pstmt);

        }

    }

    public boolean possuiMovimentacoes(int idCategoria) {

        String sql =
                "SELECT COUNT(*) AS total " +
                "FROM transferencia " +
                "WHERE categoria_id = ?";

        try {

            conexao = Conexao.getConnection();

            pstmt = conexao.prepareStatement(sql);

            pstmt.setInt(1, idCategoria);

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
    
}