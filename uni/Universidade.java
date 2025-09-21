package poo.uni;

public class Universidade{
    private String nome;
    private String sigla;
    private String cnpj;
    private String diretor;
    private Professor diretorGeral;
    private Professor diretorDeEnsino;
    

    public Universidade() {
        
    }


    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getSigla() {
        return sigla;
    }
    public void setSigla(String sigla) {
        this.sigla = sigla;
    }
    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    public String getDiretor() {
        return diretor;
    }
    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }
    public Professor getDiretorGeral() {
        return diretorGeral;
    }
    public void setDiretorGeral(Professor diretorGeral) {
        this.diretorGeral = diretorGeral;
    }
    public Professor getDiretorDeEnsino() {
        return diretorDeEnsino;
    }
    public void setDiretorDeEnsino(Professor diretorDeEnsino) {
        this.diretorDeEnsino = diretorDeEnsino;
    }
    
}