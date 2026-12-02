package com.example.demo.DTOs;
import com.example.demo.Entity.Usuario;

public class LoginResponse {
    private String email;
    private String mensaje;

    public LoginResponse(String email, String mensaje) {
        this.email = email;
        this.mensaje = mensaje;
    }

    public String getEmail() { return email; }
    public String getMensaje() { return mensaje; }
}