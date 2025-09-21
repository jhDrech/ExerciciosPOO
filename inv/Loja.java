package poo.inv;

import java.util.List;
public class Loja {
    private String nome;
    private String cnpj;
    private String gerente;
    private List<String> funcionarios;
    private String horaFuncionamento;
    
    public Loja() {
    
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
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
    public List<String> getFuncionarios() {
        return funcionarios;
    }
    public void setFuncionarios(List<String> funcionarios) {
        this.funcionarios = funcionarios;
    }
    public String getHoraFuncionamento() {
        return horaFuncionamento;
    }
    public void setHoraFuncionamento(String horaFuncionamento) {
        this.horaFuncionamento = horaFuncionamento;
    } 
}
