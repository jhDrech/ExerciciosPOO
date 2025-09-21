package poo.hosp;

public class Paciente {
    private String nome;
    private String cpf;
    private Laudo laudo;
    private Medico medico;
    
    public Paciente() {
   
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
    public Laudo getLaudo() {
        return laudo;
    }
    public void setLaudo(Laudo laudo) {
        this.laudo = laudo;
    }
    public Medico getMedico() {
        return medico;
    }
    public void setMedico(Medico medico) {
        this.medico = medico;
    }
}
