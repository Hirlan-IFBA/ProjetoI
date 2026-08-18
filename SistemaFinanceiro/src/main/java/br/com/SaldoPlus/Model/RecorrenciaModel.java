package br.com.SaldoPlus.Model;

public class RecorrenciaModel {

    private int ID_Recorrencia;
    private String Frequencia;
    private String DataInicio;
    private String DataFim;
    private int Repeticoes;
    private double ValorAtual;

    public RecorrenciaModel() {
    }

    public RecorrenciaModel(
            int ID_Recorrencia,
            String Frequencia,
            String DataInicio,
            String DataFim,
            int Repeticoes,
            double ValorAtual) {

        this.ID_Recorrencia = ID_Recorrencia;
        this.Frequencia = Frequencia;
        this.DataInicio = DataInicio;
        this.DataFim = DataFim;
        this.Repeticoes = Repeticoes;
        this.ValorAtual = ValorAtual;
    }

    public RecorrenciaModel(
            String Frequencia,
            String DataInicio,
            String DataFim,
            int Repeticoes,
            double ValorAtual) {

        this.Frequencia = Frequencia;
        this.DataInicio = DataInicio;
        this.DataFim = DataFim;
        this.Repeticoes = Repeticoes;
        this.ValorAtual = ValorAtual;
    }

    public int getID_Recorrencia() {
        return ID_Recorrencia;
    }

    public void setID_Recorrencia(int ID_Recorrencia) {
        this.ID_Recorrencia = ID_Recorrencia;
    }

    public String getFrequencia() {
        return Frequencia;
    }

    public void setFrequencia(String Frequencia) {
        this.Frequencia = Frequencia;
    }

    public String getDataInicio() {
        return DataInicio;
    }

    public void setDataInicio(String DataInicio) {
        this.DataInicio = DataInicio;
    }

    public String getDataFim() {
        return DataFim;
    }

    public void setDataFim(String DataFim) {
        this.DataFim = DataFim;
    }

    public int getRepeticoes() {
        return Repeticoes;
    }

    public void setRepeticoes(int Repeticoes) {
        this.Repeticoes = Repeticoes;
    }

    public double getValorAtual() {
        return ValorAtual;
    }

    public void setValorAtual(double ValorAtual) {
        this.ValorAtual = ValorAtual;
    }
}