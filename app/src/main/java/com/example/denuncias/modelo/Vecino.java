package com.example.denuncias.modelo;
public class Vecino {
    private long id;
    private String nombre, dni, contrasena;
    public Vecino(){}
    public long getId(){return id;}
    public void setId(long id){this.id=id;}
    public String getNombre(){return nombre;}
    public void setNombre(String n){this.nombre=n;}
    public String getDni(){return dni;}
    public void setDni(String d){this.dni=d;}
    public String getContrasena(){return contrasena;}
    public void setContrasena(String c){this.contrasena=c;}
}
