package br.com.SaldoPlus.Model;

import java.sql.Date;

public class TransferenciaModel {

    private int ID_Transferencia;
    private int ContaFinanceiraID;
    private int CategoriaID;
    private Integer RecorrenciaID;
    private String TipoTransferencia;
    private String StatusTransferencia;
    private double ValorTransferencia;
    private Date DataTransferencia;
    private boolean Recorrente;
    private String DescTransferencia;

    public TransferenciaModel() {
    }

    public TransferenciaModel(int ID_Transferencia, int ContaFinanceiraID, int CategoriaID, Integer RecorrenciaID, String TipoTransferencia,
            String StatusTransferencia, double ValorTransferencia, Date DataTransferencia, boolean Recorrente, String DescTransferencia) {

    	
        this.ID_Transferencia = ID_Transferencia;
        this.ContaFinanceiraID = ContaFinanceiraID;
        this.CategoriaID = CategoriaID;
        this.RecorrenciaID = RecorrenciaID;
        this.TipoTransferencia = TipoTransferencia;
        this.StatusTransferencia = StatusTransferencia;
        this.ValorTransferencia = ValorTransferencia;
        this.DataTransferencia = DataTransferencia;
        this.Recorrente = Recorrente;
        this.DescTransferencia = DescTransferencia;
    }

    public TransferenciaModel(int ContaFinanceiraID, int CategoriaID, Integer RecorrenciaID, String TipoTransferencia, String StatusTransferencia, 
    		double ValorTransferencia, Date DataTransferencia, boolean Recorrente, String DescTransferencia) {

    	
        this.ContaFinanceiraID = ContaFinanceiraID;
        this.CategoriaID = CategoriaID;
        this.RecorrenciaID = RecorrenciaID;
        this.TipoTransferencia = TipoTransferencia;
        this.StatusTransferencia = StatusTransferencia;
        this.ValorTransferencia = ValorTransferencia;
        this.DataTransferencia = DataTransferencia;
        this.Recorrente = Recorrente;
        this.DescTransferencia = DescTransferencia;
    }

    public int getID_Transferencia() {
        return ID_Transferencia;
    }

    public void setID_Transferencia(int ID_Transferencia) {
        this.ID_Transferencia = ID_Transferencia;
    }

    public int getContaFinanceiraID() {
        return ContaFinanceiraID;
    }

    public void setContaFinanceiraID(int ContaFinanceiraID) {
        this.ContaFinanceiraID = ContaFinanceiraID;
    }

    public int getCategoriaID() {
        return CategoriaID;
    }

    public void setCategoriaID(int CategoriaID) {
        this.CategoriaID = CategoriaID;
    }

    public Integer getRecorrenciaID() {
        return RecorrenciaID;
    }

    public void setRecorrenciaID(Integer RecorrenciaID) {
        this.RecorrenciaID = RecorrenciaID;
    }

    public String getTipoTransferencia() {
        return TipoTransferencia;
    }

    public void setTipoTransferencia(String TipoTransferencia) {
        this.TipoTransferencia = TipoTransferencia;
    }

    public String getStatusTransferencia() {
        return StatusTransferencia;
    }

    public void setStatusTransferencia(String StatusTransferencia) {
        this.StatusTransferencia = StatusTransferencia;
    }

    public double getValorTransferencia() {
        return ValorTransferencia;
    }

    public void setValorTransferencia(double ValorTransferencia) {
        this.ValorTransferencia = ValorTransferencia;
    }

    public Date getDataTransferencia() {
        return DataTransferencia;
    }

    public void setDataTransferencia(Date DataTransferencia) {
        this.DataTransferencia = DataTransferencia;
    }

    public boolean isRecorrente() {
        return Recorrente;
    }

    public void setRecorrente(boolean Recorrente) {
        this.Recorrente = Recorrente;
    }

    public String getDescTransferencia() {
        return DescTransferencia;
    }

    public void setDescTransferencia(String DescTransferencia) {
        this.DescTransferencia = DescTransferencia;
    }

}