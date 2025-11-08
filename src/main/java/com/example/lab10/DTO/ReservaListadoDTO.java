package com.example.lab10.DTO;
import java.util.Date;

public class ReservaListadoDTO {
    private int idReservaItem;
    private String tituloEvento;
    private Date fechaEvento;
    private String nombreUsuario;
    private String apellidoUsuario;
    private String emailUsuario;
    private String nombreTicket;
    private int cantidadReservas;


    public int getIdReservaItem() { return idReservaItem; }
    public void setIdReservaItem(int idReservaItem) { this.idReservaItem = idReservaItem; }
    public String getTituloEvento() { return tituloEvento; }
    public void setTituloEvento(String tituloEvento) { this.tituloEvento = tituloEvento; }
    public Date getFechaEvento() { return fechaEvento; }
    public void setFechaEvento(Date fechaEvento) { this.fechaEvento = fechaEvento; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
    public String getApellidoUsuario() { return apellidoUsuario; }
    public void setApellidoUsuario(String apellidoUsuario) { this.apellidoUsuario = apellidoUsuario; }
    public String getEmailUsuario() { return emailUsuario; }
    public void setEmailUsuario(String emailUsuario) { this.emailUsuario = emailUsuario; }
    public String getNombreTicket() { return nombreTicket; }
    public void setNombreTicket(String nombreTicket) { this.nombreTicket = nombreTicket; }
    public int getCantidadReservas() { return cantidadReservas; }
    public void setCantidadReservas(int cantidadReservas) { this.cantidadReservas = cantidadReservas; }
}