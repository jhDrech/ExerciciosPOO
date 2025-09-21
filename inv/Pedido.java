package poo.inv;

import java.util.List;
public class Pedido {
    private String id;
    private Cliente cliente;
    private List<Produto> produtos;
    
    public Pedido() {
    
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public List<Produto> getProdutos() {
        return produtos;
    }
    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }

}
