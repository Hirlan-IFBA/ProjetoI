package br.com.SaldoPlus.Model;

public class UsuarioModel {

    private String CPF;
    private String Nome;
    private String Email;
    private String Senha;

    public UsuarioModel() {
    }

    public UsuarioModel(String CPF, String Nome, String Email, String Senha) {
        this.CPF = CPF;
        this.Nome = Nome;
        this.Email = Email;
        this.Senha = Senha;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getSenha() {
        return Senha;
    }

    public void setSenha(String Senha) {
        this.Senha = Senha;
    }

}