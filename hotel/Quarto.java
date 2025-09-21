package poo.hotel;

public class Quarto{
    private Boolean reservado;
    private String id;
    private Reserva reserva;
    private String tipo;

    public Quarto() {
    }

    public Boolean getReservado() {
        return reservado;
    }
    public void setReservado(Boolean reservado) {
        this.reservado = reservado;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public Reserva getReserva() {
        return reserva;
    }
    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}