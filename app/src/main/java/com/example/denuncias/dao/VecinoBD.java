package com.example.denuncias.dao;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.denuncias.basedatos.ConexionBD;
import com.example.denuncias.modelo.Vecino;
public class VecinoBD {
    private ConexionBD conexion;
    public VecinoBD(Context c){ conexion=new ConexionBD(c); }
    public Vecino login(String dni, String contrasena){
        SQLiteDatabase db=conexion.getReadableDatabase();
        Cursor c=db.rawQuery("SELECT * FROM vecinos WHERE dni=? AND contrasena=?", new String[]{dni,contrasena});
        Vecino v=null;
        if(c.moveToFirst()){ v=new Vecino(); v.setId(c.getLong(0)); v.setNombre(c.getString(1)); v.setDni(c.getString(2)); v.setContrasena(c.getString(3)); }
        c.close(); db.close(); return v;
    }
}
