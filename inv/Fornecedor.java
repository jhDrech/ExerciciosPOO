package poo.inv;

import java.util.List;
public class Fornecedor {
    private String nome; 
    private String unidade;
    private String gerente;
    private String cnpj;
    private List<Produto> produtosFornecidos;
    
    public Fornecedor() {
    
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getUnidade() {
        return unidade;
    }
    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }
    public String getGerente() {
        return gerente;
    }
    public void setGerente(String gerente) {
        this.gerente = gerente;
    }
    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    public List<Produto> getProdutosFornecidos() {
        return produtosFornecidos;
    }
    public void setProdutosFornecidos(List<Produto> produtosFornecidos) {
        this.produtosFornecidos = produtosFornecidos;
    }
}
