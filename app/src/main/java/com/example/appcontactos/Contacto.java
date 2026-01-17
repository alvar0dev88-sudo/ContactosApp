package com.example.appcontactos;
import java.io.Serializable;
public class Contacto implements Serializable {
    private int id;
    private String nombre;
    private String telefono;
    private String email;
    private String imagenId;

    public Contacto() {}

    public Contacto(int id, String nombre, String telefono, String email, String imagenId) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.imagenId = imagenId;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getImagenId() { return imagenId; }
    public void setImagenId(String imagenId) { this.imagenId = imagenId; }
}
