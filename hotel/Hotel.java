package poo.hotel;

public class Hotel{
    private String nome;
    private String cidade;
    private int unidade;
    private String cnpj;
    private String gerente;
    private RedeHoteis rede;

    public Hotel() {

    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCidade() {
        return cidade;
    }
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
    public int getUnidade() {
        return unidade;
    }
    public void setUnidade(int unidade) {
        this.unidade = unidade;
    }
    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    public String getGerente() {
        return gerente;
    }
    public void setGerente(String gerente) {
        this.gerente = gerente;
    }
    public RedeHoteis getRede() {
        return rede;
    }
    public void setRede(RedeHoteis rede) {
        this.rede = rede;
    }
    
}