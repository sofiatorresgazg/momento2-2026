package com.example.demo.data.dto;

public class UsuarioDTO {

    private String nombre;
    private String email;

    public UsuarioDTO() {}

    public UsuarioDTO(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEmail(String email) { this.email = email; }
}