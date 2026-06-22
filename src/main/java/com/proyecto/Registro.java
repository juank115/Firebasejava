package com.proyecto;

import java.util.HashMap;
import java.util.Map;

public class Registro {

    private String id;        // ID generado por Firestore
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String ciudad;

    public Registro() {}

    public Registro(String nombre, String apellido, String email, String telefono, String ciudad) {
        this.nombre   = nombre;
        this.apellido = apellido;
        this.email    = email;
        this.telefono = telefono;
        this.ciudad   = ciudad;
    }

    // Convierte el POJO a Map para enviar a Firestore
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("nombre",   nombre);
        map.put("apellido", apellido);
        map.put("email",    email);
        map.put("telefono", telefono);
        map.put("ciudad",   ciudad);
        return map;
    }

    // --- Getters y Setters ---

    public String getId()                { return id; }
    public void setId(String id)         { this.id = id; }

    public String getNombre()            { return nombre; }
    public void setNombre(String n)      { this.nombre = n; }

    public String getApellido()          { return apellido; }
    public void setApellido(String a)    { this.apellido = a; }

    public String getEmail()             { return email; }
    public void setEmail(String e)       { this.email = e; }

    public String getTelefono()          { return telefono; }
    public void setTelefono(String t)    { this.telefono = t; }

    public String getCiudad()            { return ciudad; }
    public void setCiudad(String c)      { this.ciudad = c; }

    @Override
    public String toString() {
        return String.format("[%s] %s %s | %s | %s | %s",
            id != null ? id : "sin-id", nombre, apellido, email, telefono, ciudad);
    }
}
