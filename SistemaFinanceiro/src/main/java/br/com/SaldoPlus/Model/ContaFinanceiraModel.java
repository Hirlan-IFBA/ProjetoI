package br.com.SaldoPlus.Model;

public class ContaFinanceiraModel {

    private int ID_ContaFinanceira;
    private String UsuarioCPF;
    private String NomeConta;
    private String TipoConta;
    private double SaldoInicial;
    private String Banco;
    private boolean Ativa;

    public ContaFinanceiraModel() {
    }

    public ContaFinanceiraModel(int ID_ContaFinanceira, String UsuarioCPF, String NomeConta,String TipoConta, double SaldoInicial, String Banco, boolean Ativa) {
        this.ID_ContaFinanceira = ID_ContaFinanceira;
        this.UsuarioCPF = UsuarioCPF;
        this.NomeConta = NomeConta;
        this.TipoConta = TipoConta;
        this.SaldoInicial = SaldoInicial;
        this.Banco = Banco;
        this.Ativa = Ativa;
    }

    public ContaFinanceiraModel(String UsuarioCPF, String NomeConta,String TipoConta, double SaldoInicial, String Banco, boolean Ativa) {
        this.UsuarioCPF = UsuarioCPF;
        this.NomeConta = NomeConta;
        this.TipoConta = TipoConta;

        this.SaldoInicial = SaldoInicial;
        this.Banco = Banco;
        this.Ativa = Ativa;
    }

    public int getID_ContaFinanceira() {
        return ID_ContaFinanceira;
    }

    public void setID_ContaFinanceira(int ID_ContaFinanceira) {
        this.ID_ContaFinanceira = ID_ContaFinanceira;
    }

    public String getUsuarioCPF() {
        return UsuarioCPF;
    }

    public void setUsuarioCPF(String UsuarioCPF) {
        this.UsuarioCPF = UsuarioCPF;
    }

    public String getNomeConta() {
        return NomeConta;
    }

    public void setNomeConta(String NomeConta) {
        this.NomeConta = NomeConta;
    }

    public String getTipoConta() {
        return TipoConta;
    }

    public void setTipoConta(String TipoConta) {
        this.TipoConta = TipoConta;
    }

    public double getSaldoInicial() {
        return SaldoInicial;
    }

    public void setSaldoInicial(double SaldoInicial) {
        this.SaldoInicial = SaldoInicial;
    }

    public String getBanco() {
        return Banco;
    }

    public void setBanco(String Banco) {
        this.Banco = Banco;
    }

    public boolean isAtiva() {
        return Ativa;
    }

    public void setAtiva(boolean Ativa) {
        this.Ativa = Ativa;
    }

}