package poo.hotel;

import java.util.List;
public class RedeHoteis{
    private String nome; 
    private List<Hotel> hoteis;
    private String cnpj;
    private String ceo;

    public RedeHoteis() {
    }
    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public List<Hotel> getHoteis() {
        return hoteis;
    }
    public void setHoteis(List<Hotel> hoteis) {
        this.hoteis = hoteis;
    }
    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    public String getCeo() {
        return ceo;
    }
    public void setCeo(String ceo) {
        this.ceo = ceo;
    }

}