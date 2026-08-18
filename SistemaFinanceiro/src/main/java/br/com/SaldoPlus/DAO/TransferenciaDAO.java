package br.com.SaldoPlus.DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.time.LocalDate;

import br.com.SaldoPlus.connection.Conexao;
import br.com.SaldoPlus.Model.TransferenciaModel;

public class TransferenciaDAO {

    private Connection conexao = null;
    private PreparedStatement pstmt = null;
    private ResultSet rs = null;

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
    
    public double calcularSaldoAtual(int idConta) {

        String sql = "SELECT "
                + "c.saldo_inicial + "
                + "COALESCE(SUM("
                + "CASE "
                + "WHEN t.tipo_transferencia = 'Entrada' "
                + "THEN t.valor_transferencia "
                + "WHEN t.tipo_transferencia = 'Saida' "
                + "THEN -t.valor_transferencia "
                + "ELSE 0 "
                + "END"
                + "), 0) AS saldo "
                + "FROM conta_financeira c "
                + "LEFT JOIN transferencia t "
                + "ON c.id_conta_financeira = t.conta_financeira_id "
                + "AND (t.status_transferencia = 'Na Conta' "
                + "OR (t.status_transferencia = 'Previsto' "
                + "AND t.data_transferencia <= CURRENT_DATE))"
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
    
    public double calcularSaldoFuturo(
            int idConta,
            Date dataFinal) {

        PrevisaoResultado resultado =
                calcularPrevisao(
                        idConta,
                        dataFinal
                );

        return resultado.getSaldoFuturo();
    }

    public PrevisaoResultado calcularPrevisao(
        int idConta,
        Date dataFinal) {

    PrevisaoResultado resultado =
            new PrevisaoResultado();

    /*
     * =========================================================
     * 1. SALDO ATUAL
     * =========================================================
     *
     * O saldo atual já considera:
     *
     * - movimentações "Na Conta";
     * - movimentações "Previsto" cuja data já chegou.
     *
     * A transferência original de uma recorrência que
     * já aconteceu também está incluída aqui.
     */

    double saldoAtual =
            calcularSaldoAtual(idConta);

    resultado.setSaldoAtual(saldoAtual);


    /*
     * =========================================================
     * 2. DATAS
     * =========================================================
     */

    LocalDate hoje =
            LocalDate.now();

    LocalDate limite =
            dataFinal.toLocalDate();


    /*
     * =========================================================
     * 3. TRANSFERÊNCIAS NÃO RECORRENTES
     * =========================================================
     *
     * Consideramos somente movimentações:
     *
     * - sem recorrência;
     * - não canceladas;
     * - com data até a data final;
     * - que ainda não estão incluídas no saldo atual.
     *
     * Portanto:
     *
     * Data futura → entra na previsão.
     * Hoje + Previsto → entra na previsão.
     * Passado + Na Conta → já está no saldo atual.
     */

    String sqlNormais =
            "SELECT * FROM transferencia "
            + "WHERE conta_financeira_id = ? "
            + "AND recorrencia_id IS NULL "
            + "AND status_transferencia <> 'Cancelado' "
            + "AND data_transferencia <= ? "
            + "AND ("
            + "data_transferencia > ? "
            + "OR ("
            + "data_transferencia = ? "
            + "AND status_transferencia = 'Previsto'"
            + ")"
            + ") "
            + "ORDER BY data_transferencia";

    try {

        conexao =
                Conexao.getConnection();

        pstmt =
                conexao.prepareStatement(
                        sqlNormais
                );

        pstmt.setInt(
                1,
                idConta
        );

        pstmt.setDate(
                2,
                dataFinal
        );

        pstmt.setDate(
                3,
                Date.valueOf(hoje)
        );

        pstmt.setDate(
                4,
                Date.valueOf(hoje)
        );

        rs =
                pstmt.executeQuery();

        while (rs.next()) {

            TransferenciaModel transferencia =
                    criarTransferenciaDoResultSet(rs);

            adicionarMovimentacaoNaPrevisao(
                    resultado,
                    transferencia
            );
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


    /*
     * =========================================================
     * 4. TRANSFERÊNCIAS RECORRENTES
     * =========================================================
     *
     * A transferência original continua representando
     * a ocorrência que foi registrada pelo usuário.
     *
     * O valor das ocorrências FUTURAS vem de:
     *
     *     r.valor_atual
     *
     * Isso permite:
     *
     * 16/08 → R$ 2.000
     * 16/09 → R$ 2.300
     * 16/10 → R$ 2.300
     *
     * quando o usuário alterar o salário.
     */

    String sqlRecorrencias =
            "SELECT "
            + "t.*, "
            + "r.frequencia, "
            + "r.data_inicio, "
            + "r.data_fim, "
            + "r.repeticoes, "
            + "r.valor_atual "
            + "FROM transferencia t "
            + "INNER JOIN recorrencia r "
            + "ON t.recorrencia_id = r.id_recorrencia "
            + "WHERE t.conta_financeira_id = ? "
            + "AND t.recorrente = 1 "
            + "AND t.status_transferencia <> 'Cancelado'";

    try {

        conexao =
                Conexao.getConnection();

        pstmt =
                conexao.prepareStatement(
                        sqlRecorrencias
                );

        pstmt.setInt(
                1,
                idConta
        );

        rs =
                pstmt.executeQuery();

        while (rs.next()) {

            String tipo =
                    rs.getString(
                            "tipo_transferencia"
                    );

            /*
             * Valor da recorrência.
             *
             * ESTE é o valor que deve ser usado
             * para as ocorrências futuras.
             */

            double valorAtual =
                    rs.getDouble(
                            "valor_atual"
                    );

            Date dataTransferencia =
                    rs.getDate(
                            "data_transferencia"
                    );

            String frequencia =
                    rs.getString(
                            "frequencia"
                    );

            String dataInicioTexto =
                    rs.getString(
                            "data_inicio"
                    );

            String dataFimTexto =
                    rs.getString(
                            "data_fim"
                    );

            int repeticoes =
                    rs.getInt(
                            "repeticoes"
                    );

            int idRecorrencia =
                    rs.getInt(
                            "recorrencia_id"
                    );

            int idCategoria =
                    rs.getInt(
                            "categoria_id"
                    );

            String descricao =
                    rs.getString(
                            "desc_transferencia"
                    );

            String statusOriginal =
                    rs.getString(
                            "status_transferencia"
                    );


            /*
             * =================================================
             * DATA DE INÍCIO
             * =================================================
             */

            LocalDate dataInicio;

            if (dataInicioTexto != null
                    && !dataInicioTexto.isEmpty()) {

                dataInicio =
                        LocalDate.parse(
                                dataInicioTexto
                        );

            } else {

                dataInicio =
                        dataTransferencia.toLocalDate();
            }


            /*
             * =================================================
             * DATA FINAL DA RECORRÊNCIA
             * =================================================
             */

            LocalDate dataFim = null;

            if (dataFimTexto != null
                    && !dataFimTexto.isEmpty()) {

                dataFim =
                        LocalDate.parse(
                                dataFimTexto
                        );
            }


            /*
             * A recorrência nunca pode ultrapassar
             * a data escolhida na previsão.
             */

            LocalDate dataLimite =
                    limite;

            if (dataFim != null
                    && dataFim.isBefore(dataLimite)) {

                dataLimite =
                        dataFim;
            }


            /*
             * =================================================
             * DATA ORIGINAL
             * =================================================
             *
             * É a primeira ocorrência registrada
             * na tabela transferencia.
             */



            /*
             * =================================================
             * GERAÇÃO DAS OCORRÊNCIAS
             * =================================================
             */

            LocalDate dataOcorrencia =
                    dataInicio;

            int contador =
                    0;


            while (!dataOcorrencia.isAfter(dataLimite)) {

                /*
                 * -------------------------------------------------
                 * LIMITE DE REPETIÇÕES
                 * -------------------------------------------------
                 *
                 * 0 = controlado pela data final.
                 *
                 * Quando existe um número:
                 *
                 * contador 0 = primeira ocorrência
                 * contador 1 = segunda
                 * contador 2 = terceira
                 *
                 * Portanto o número informado representa
                 * o total de ocorrências.
                 */

                if (repeticoes > 0
                        && contador >= repeticoes) {

                    break;
                }


                /*
                 * =================================================
                 * VERIFICA SE A OCORRÊNCIA É FUTURA
                 * =================================================
                 *
                 * Ocorrências passadas não entram aqui porque
                 * já pertencem ao histórico/saldo atual.
                 */

                boolean futura =
                        dataOcorrencia.isAfter(hoje);

                boolean hojePrevisto =
                        dataOcorrencia.equals(hoje)
                        &&
                        "Previsto".equalsIgnoreCase(
                                statusOriginal
                        );


                if (futura || hojePrevisto) {

                    TransferenciaModel ocorrencia =
                            new TransferenciaModel();


                    ocorrencia.setID_Transferencia(
                            rs.getInt(
                                    "id_transferencia"
                            )
                    );

                    ocorrencia.setContaFinanceiraID(
                            idConta
                    );

                    ocorrencia.setCategoriaID(
                            idCategoria
                    );

                    ocorrencia.setRecorrenciaID(
                            idRecorrencia
                    );

                    ocorrencia.setTipoTransferencia(
                            tipo
                    );


                    /*
                     * Toda ocorrência ainda não realizada
                     * aparece como prevista.
                     */

                    ocorrencia.setStatusTransferencia(
                            "Previsto"
                    );


                    /*
                     * =================================================
                     * IMPORTANTE:
                     *
                     * O valor da ocorrência futura vem de
                     * r.valor_atual
                     *
                     * e NÃO de t.valor_transferencia.
                     * =================================================
                     */

                    ocorrencia.setValorTransferencia(
                            valorAtual
                    );

                    ocorrencia.setDataTransferencia(
                            Date.valueOf(
                                    dataOcorrencia
                            )
                    );

                    ocorrencia.setRecorrente(
                            true
                    );

                    ocorrencia.setDescTransferencia(
                            descricao
                    );


                    adicionarMovimentacaoNaPrevisao(
                            resultado,
                            ocorrencia
                    );
                }


                contador++;


                /*
                 * =================================================
                 * PRÓXIMA OCORRÊNCIA
                 * =================================================
                 */

                if ("Diaria".equalsIgnoreCase(frequencia)
                        || "Diária".equalsIgnoreCase(frequencia)) {

                    dataOcorrencia =
                            dataOcorrencia.plusDays(1);

                } else if ("Semanal".equalsIgnoreCase(frequencia)) {

                    dataOcorrencia =
                            dataOcorrencia.plusWeeks(1);

                } else if ("Mensal".equalsIgnoreCase(frequencia)) {

                    dataOcorrencia =
                            dataOcorrencia.plusMonths(1);

                } else if ("Anual".equalsIgnoreCase(frequencia)) {

                    dataOcorrencia =
                            dataOcorrencia.plusYears(1);

                } else {

                    break;
                }
            }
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


    /*
     * =========================================================
     * 5. SALDO FUTURO
     * =========================================================
     */

    double saldoFuturo =
            saldoAtual
            + resultado.getEntradasPrevistas()
            - resultado.getSaidasPrevistas();


    resultado.setSaldoFuturo(
            saldoFuturo
    );


    return resultado;
}
      
    private void adicionarMovimentacaoNaPrevisao(
            PrevisaoResultado resultado,
            TransferenciaModel transferencia) {

        if ("Entrada".equalsIgnoreCase(
                transferencia.getTipoTransferencia())) {

            resultado.setEntradasPrevistas(
                    resultado.getEntradasPrevistas()
                    + transferencia.getValorTransferencia()
            );

        } else if ("Saida".equalsIgnoreCase(
                transferencia.getTipoTransferencia())) {

            resultado.setSaidasPrevistas(
                    resultado.getSaidasPrevistas()
                    + transferencia.getValorTransferencia()
            );
        }

        resultado.getMovimentacoes().add(
                transferencia
        );
    }
    
    private TransferenciaModel criarTransferenciaDoResultSet(
            ResultSet rs) throws SQLException {

        TransferenciaModel transferencia =
                new TransferenciaModel();

        transferencia.setID_Transferencia(
                rs.getInt("id_transferencia")
        );

        transferencia.setContaFinanceiraID(
                rs.getInt("conta_financeira_id")
        );

        transferencia.setCategoriaID(
                rs.getInt("categoria_id")
        );

        int recorrenciaID =
                rs.getInt("recorrencia_id");

        if (rs.wasNull()) {

            transferencia.setRecorrenciaID(
                    null
            );

        } else {

            transferencia.setRecorrenciaID(
                    recorrenciaID
            );
        }

        transferencia.setTipoTransferencia(
                rs.getString(
                        "tipo_transferencia"
                )
        );

        transferencia.setStatusTransferencia(
                rs.getString(
                        "status_transferencia"
                )
        );

        transferencia.setValorTransferencia(
                rs.getDouble(
                        "valor_transferencia"
                )
        );

        transferencia.setDataTransferencia(
                rs.getDate(
                        "data_transferencia"
                )
        );

        transferencia.setRecorrente(
                rs.getBoolean(
                        "recorrente"
                )
        );

        transferencia.setDescTransferencia(
                rs.getString(
                        "desc_transferencia"
                )
        );

        return transferencia;
    }

    public ArrayList<TransferenciaModel> listarPorUsuario(
            String cpf) {

        ArrayList<TransferenciaModel> lista =
                new ArrayList<>();

        String sql =
                "SELECT t.* "
                + "FROM transferencia t "
                + "INNER JOIN conta_financeira c "
                + "ON t.conta_financeira_id = c.id_conta_financeira "
                + "WHERE c.usuario_CPF = ? "
                + "ORDER BY t.data_transferencia";

        try {

            conexao =
                    Conexao.getConnection();

            pstmt =
                    conexao.prepareStatement(sql);

            pstmt.setString(
                    1,
                    cpf
            );

            rs =
                    pstmt.executeQuery();

            while (rs.next()) {

                TransferenciaModel transferencia =
                        new TransferenciaModel();

                transferencia.setID_Transferencia(
                        rs.getInt(
                                "id_transferencia"
                        )
                );

                transferencia.setContaFinanceiraID(
                        rs.getInt(
                                "conta_financeira_id"
                        )
                );

                transferencia.setCategoriaID(
                        rs.getInt(
                                "categoria_id"
                        )
                );

                int recorrenciaID =
                        rs.getInt(
                                "recorrencia_id"
                        );

                if (rs.wasNull()) {

                    transferencia.setRecorrenciaID(
                            null
                    );

                } else {

                    transferencia.setRecorrenciaID(
                            recorrenciaID
                    );
                }

                transferencia.setTipoTransferencia(
                        rs.getString(
                                "tipo_transferencia"
                        )
                );

                transferencia.setStatusTransferencia(
                        rs.getString(
                                "status_transferencia"
                        )
                );

                transferencia.setValorTransferencia(
                        rs.getDouble(
                                "valor_transferencia"
                        )
                );

                transferencia.setDataTransferencia(
                        rs.getDate(
                                "data_transferencia"
                        )
                );

                transferencia.setRecorrente(
                        rs.getBoolean(
                                "recorrente"
                        )
                );

                transferencia.setDescTransferencia(
                        rs.getString(
                                "desc_transferencia"
                        )
                );

                lista.add(
                        transferencia
                );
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

        return lista;
    }
    
    public boolean pertenceAoUsuario(
            int idTransferencia,
            String cpf) {

        String sql =
                "SELECT t.id_transferencia "
                + "FROM transferencia t "
                + "INNER JOIN conta_financeira c "
                + "ON t.conta_financeira_id = c.id_conta_financeira "
                + "WHERE t.id_transferencia = ? "
                + "AND c.usuario_CPF = ?";

        try {

            conexao =
                    Conexao.getConnection();

            pstmt =
                    conexao.prepareStatement(sql);

            pstmt.setInt(
                    1,
                    idTransferencia
            );

            pstmt.setString(
                    2,
                    cpf
            );

            rs =
                    pstmt.executeQuery();

            return rs.next();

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
    }
        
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

    public double totalSaidas(int idConta) {

        String sql = "SELECT COALESCE(SUM(valor_transferencia), 0) "
                + "AS total FROM transferencia "
                + "WHERE conta_financeira_id = ? "
                + "AND tipo_transferencia = 'Saida'";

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
    
    public static class PrevisaoResultado {

        private double saldoAtual;
        private double entradasPrevistas;
        private double saidasPrevistas;
        private double saldoFuturo;

        private ArrayList<TransferenciaModel> movimentacoes;

        public PrevisaoResultado() {
            movimentacoes = new ArrayList<>();
        }

        public double getSaldoAtual() {
            return saldoAtual;
        }

        public void setSaldoAtual(double saldoAtual) {
            this.saldoAtual = saldoAtual;
        }

        public double getEntradasPrevistas() {
            return entradasPrevistas;
        }

        public void setEntradasPrevistas(double entradasPrevistas) {
            this.entradasPrevistas = entradasPrevistas;
        }

        public double getSaidasPrevistas() {
            return saidasPrevistas;
        }

        public void setSaidasPrevistas(double saidasPrevistas) {
            this.saidasPrevistas = saidasPrevistas;
        }

        public double getSaldoFuturo() {
            return saldoFuturo;
        }

        public void setSaldoFuturo(double saldoFuturo) {
            this.saldoFuturo = saldoFuturo;
        }

        public ArrayList<TransferenciaModel> getMovimentacoes() {
            return movimentacoes;
        }
    }

    public ArrayList<TransferenciaModel> listarComFiltros(
            String cpfUsuario,
            Integer idConta,
            String tipo,
            String status,
            Integer categoriaId,
            String mesInicio,
            String mesFim) {

        ArrayList<TransferenciaModel> lista =
                new ArrayList<>();


        StringBuilder sql =
                new StringBuilder();


        /*
         * =====================================================
         * CONSULTA BASE
         * =====================================================
         *
         * O usuário só recebe movimentações
         * das próprias contas.
         */

        sql.append(
                "SELECT t.* "
                + "FROM transferencia t "
                + "INNER JOIN conta_financeira c "
                + "ON t.conta_financeira_id = "
                + "c.id_conta_financeira "
                + "WHERE c.usuario_CPF = ? "
        );


        ArrayList<Object> parametros =
                new ArrayList<>();


        parametros.add(
                cpfUsuario
        );


        /*
         * =====================================================
         * CONTA
         * =====================================================
         */

        if (idConta != null) {

            sql.append(
                    "AND t.conta_financeira_id = ? "
            );

            parametros.add(
                    idConta
            );
        }


        /*
         * =====================================================
         * TIPO
         * =====================================================
         */

        if (tipo != null &&
                !tipo.isEmpty()) {

            sql.append(
                    "AND t.tipo_transferencia = ? "
            );

            parametros.add(
                    tipo
            );
        }


        /*
         * =====================================================
         * STATUS
         * =====================================================
         */

        if (status != null &&
                !status.isEmpty()) {

            sql.append(
                    "AND t.status_transferencia = ? "
            );

            parametros.add(
                    status
            );
        }


        /*
         * =====================================================
         * CATEGORIA
         * =====================================================
         */

        if (categoriaId != null) {

            sql.append(
                    "AND t.categoria_id = ? "
            );

            parametros.add(
                    categoriaId
            );
        }


        /*
         * =====================================================
         * PERÍODO POR MÊS
         * =====================================================
         *
         * Exemplos:
         *
         * mesInicio = 2026-07
         * mesFim    = vazio
         *
         * → somente julho/2026
         *
         *
         * mesInicio = 2026-07
         * mesFim    = 2026-09
         *
         * → julho, agosto e setembro
         *
         */

        if (mesInicio != null &&
                !mesInicio.isEmpty()) {

            /*
             * =================================================
             * SOMENTE UM MÊS
             * =================================================
             */

            if (mesFim == null ||
                    mesFim.isEmpty()) {

                sql.append(
                        "AND DATE_FORMAT("
                        + "t.data_transferencia, '%Y-%m'"
                        + ") = ? "
                );

                parametros.add(
                        mesInicio
                );

            }

            /*
             * =================================================
             * INTERVALO DE MESES
             * =================================================
             */

            else {

                sql.append(
                        "AND DATE_FORMAT("
                        + "t.data_transferencia, '%Y-%m'"
                        + ") >= ? "
                );

                parametros.add(
                        mesInicio
                );


                sql.append(
                        "AND DATE_FORMAT("
                        + "t.data_transferencia, '%Y-%m'"
                        + ") <= ? "
                );

                parametros.add(
                        mesFim
                );
            }
        }


        /*
         * =====================================================
         * ORDENAÇÃO
         * =====================================================
         */

        sql.append(
                "ORDER BY t.data_transferencia"
        );


        try {

            conexao =
                    Conexao.getConnection();

            pstmt =
                    conexao.prepareStatement(
                            sql.toString()
                    );


            /*
             * =================================================
             * CONFIGURA PARÂMETROS
             * =================================================
             */

            for (
                    int i = 0;
                    i < parametros.size();
                    i++
            ) {

                Object parametro =
                        parametros.get(i);


                if (parametro instanceof Integer) {

                    pstmt.setInt(
                            i + 1,
                            (Integer) parametro
                    );

                } else {

                    pstmt.setString(
                            i + 1,
                            String.valueOf(
                                    parametro
                            )
                    );
                }
            }


            /*
             * =================================================
             * EXECUTA
             * =================================================
             */

            rs =
                    pstmt.executeQuery();


            while (rs.next()) {

                lista.add(
                        criarTransferenciaDoResultSet(
                                rs
                        )
                );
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


        return lista;
    }
  

}
