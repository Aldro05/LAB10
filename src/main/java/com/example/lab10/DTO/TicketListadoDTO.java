package com.example.lab10.DTO;
import java.util.Date;


public class TicketListadoDTO {


    private int idTicketTipo;
    private String tituloEvento;
    private String descripcionEvento;
    private Date fechaEvento;
    private String lugarEvento;
    private String nombreTicket;
    private double precio;
    private int cupoDisponible;

    public TicketListadoDTO() {
    }

    public TicketListadoDTO(int idTicketTipo, String tituloEvento, String descripcionEvento,
                            Date fechaEvento, String lugarEvento, String nombreTicket,
                            double precio, int cupoDisponible) {
        this.idTicketTipo = idTicketTipo;
        this.tituloEvento = tituloEvento;
        this.descripcionEvento = descripcionEvento;
        this.fechaEvento = fechaEvento;
        this.lugarEvento = lugarEvento;
        this.nombreTicket = nombreTicket;
        this.precio = precio;
        this.cupoDisponible = cupoDisponible;
    }



    public int getIdTicketTipo() {
        return idTicketTipo;
    }

    public void setIdTicketTipo(int idTicketTipo) {
        this.idTicketTipo = idTicketTipo;
    }

    public String getTituloEvento() {
        return tituloEvento;
    }

    public void setTituloEvento(String tituloEvento) {
        this.tituloEvento = tituloEvento;
    }

    public String getDescripcionEvento() {
        return descripcionEvento;
    }

    public void setDescripcionEvento(String descripcionEvento) {
        this.descripcionEvento = descripcionEvento;
    }

    public Date getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(Date fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public String getLugarEvento() {
        return lugarEvento;
    }

    public void setLugarEvento(String lugarEvento) {
        this.lugarEvento = lugarEvento;
    }

    public String getNombreTicket() {
        return nombreTicket;
    }

    public void setNombreTicket(String nombreTicket) {
        this.nombreTicket = nombreTicket;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCupoDisponible() {
        return cupoDisponible;
    }

    public void setCupoDisponible(int cupoDisponible) {
        this.cupoDisponible = cupoDisponible;
    }
}
