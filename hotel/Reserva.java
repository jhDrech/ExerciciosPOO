package poo.hotel;

import java.util.List;
public class Reserva {
    private List<Hospede> hospedes;
    private Quarto quarto;
    private String checkIn;
    private String checkOut;
    
    public Reserva() {
   
    }
    public List<Hospede> getHospedes() {
        return hospedes;
    }
    public void setHospedes(List<Hospede> hospedes) {
        this.hospedes = hospedes;
    }
    public Quarto getQuarto() {
        return quarto;
    }
    public void setQuarto(Quarto quarto) {
        this.quarto = quarto;
    }
    public String getCheckIn() {
        return checkIn;
    }
    public void setCheckIn(String checkIn) {
        this.checkIn = checkIn;
    }
    public String getCheckOut() {
        return checkOut;
    }
    public void setCheckOut(String checkOut) {
        this.checkOut = checkOut;
    }
}
