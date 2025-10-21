package com.example.denuncias.modelo;
public class Denuncia {
    private long id, vecinoId;
    private String fecha, detalle;
    public Denuncia(){}
    public long getId(){return id;}
    public void setId(long id){this.id=id;}
    public long getVecinoId(){return vecinoId;}
    public void setVecinoId(long v){this.vecinoId=v;}
    public String getFecha(){return fecha;}
    public void setFecha(String f){this.fecha=f;}
    public String getDetalle(){return detalle;}
    public void setDetalle(String d){this.detalle=d;}
}
