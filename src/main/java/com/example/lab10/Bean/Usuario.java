package com.example.lab10.Bean;// package com.tu_paquete.model;

public class Usuario {
    private int idUsuario;
    private String nombres;
    private String apellidos;


    public Usuario() {}


    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }


    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
}