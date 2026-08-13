package br.com.SaldoPlus.Model;

public class CategoriaModel {

    private int ID_Categoria;
    private String UsuarioCPF;
    private String NomeCategoria;
    private String TipoCategoria;
    private String DescCategoria;

    public CategoriaModel() {
    }

    public CategoriaModel(int ID_Categoria, String UsuarioCPF, String NomeCategoria, String TipoCategoria, String DescCategoria) {
        this.ID_Categoria = ID_Categoria;
        this.UsuarioCPF = UsuarioCPF;
        this.NomeCategoria = NomeCategoria;
        this.TipoCategoria = TipoCategoria;
        this.DescCategoria = DescCategoria;
    }

    public CategoriaModel(String UsuarioCPF, String NomeCategoria, String TipoCategoria, String DescCategoria) {
        this.UsuarioCPF = UsuarioCPF;
        this.NomeCategoria = NomeCategoria;
        this.TipoCategoria = TipoCategoria;
        this.DescCategoria = DescCategoria;
    }

    public int getID_Categoria() {
        return ID_Categoria;
    }

    public void setID_Categoria(int ID_Categoria) {
        this.ID_Categoria = ID_Categoria;
    }

    public String getUsuarioCPF() {
        return UsuarioCPF;
    }

    public void setUsuarioCPF(String UsuarioCPF) {
        this.UsuarioCPF = UsuarioCPF;
    }

    public String getNomeCategoria() {
        return NomeCategoria;
    }

    public void setNomeCategoria(String NomeCategoria) {
        this.NomeCategoria = NomeCategoria;
    }

    public String getTipoCategoria() {
        return TipoCategoria;
    }

    public void setTipoCategoria(String TipoCategoria) {
        this.TipoCategoria = TipoCategoria;
    }

    public String getDescCategoria() {
        return DescCategoria;
    }

    public void setDescCategoria(String DescCategoria) {
        this.DescCategoria = DescCategoria;
    }

}