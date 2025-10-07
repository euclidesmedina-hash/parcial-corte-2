package com.example.app_cafe.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nombre;
    private String correo;
    private String contraseña;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<Finca> fincas;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return contraseña; }
    public void setContrasena(String contrasena) { this.contraseña = contrasena; }

    public List<Finca> getFincas() { return fincas; }
    public void setFincas(List<Finca> fincas) { this.fincas = fincas; }

}
