package com.example.denuncias.dao;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.denuncias.basedatos.ConexionBD;
import com.example.denuncias.modelo.Denuncia;
import java.util.ArrayList;
public class DenunciaBD {
    private ConexionBD conexion;
    public DenunciaBD(Context c){ conexion=new ConexionBD(c); }
    public long insertar(Denuncia d){
        SQLiteDatabase db=conexion.getWritableDatabase();
        ContentValues cv=new ContentValues();
        cv.put("vecino_id", d.getVecinoId());
        cv.put("fecha", d.getFecha());
        cv.put("detalle", d.getDetalle());
        long id=db.insert("denuncias",null,cv);
        db.close();
        return id;
    }
    public ArrayList<Denuncia> listar(){
        ArrayList<Denuncia> lista=new ArrayList<>();
        SQLiteDatabase db=conexion.getReadableDatabase();
        Cursor c=db.rawQuery("SELECT * FROM denuncias ORDER BY fecha DESC",null);
        while(c.moveToNext()){
            Denuncia d=new Denuncia();
            d.setId(c.getLong(0));
            d.setVecinoId(c.getLong(1));
            d.setFecha(c.getString(2));
            d.setDetalle(c.getString(3));
            lista.add(d);
        }
        c.close(); db.close(); return lista;
    }
}
