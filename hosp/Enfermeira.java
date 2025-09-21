package poo.hosp;

import java.util.List;
public class Enfermeira {
    private String nome;
    private String cpf;
    private List<Quarto> quartos;
 
    public Enfermeira() {
  
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public List<Quarto> getQuartos() {
        return quartos;
    }
    public void setQuartos(List<Quarto> quartos) {
        this.quartos = quartos;
    }
    
}
