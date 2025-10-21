package com.example.denuncias.basedatos;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class ConexionBD extends SQLiteOpenHelper {
    public static final String NOMBRE_BD = "denuncias.db";
    public static final int VERSION_BD = 1;
    public ConexionBD(Context contexto){ super(contexto, NOMBRE_BD, null, VERSION_BD); }
    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE vecinos(id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, dni TEXT UNIQUE, contrasena TEXT)");
        db.execSQL("CREATE TABLE denuncias(id INTEGER PRIMARY KEY AUTOINCREMENT, vecino_id INTEGER, fecha TEXT, detalle TEXT)");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int vAnt, int vNue){
        db.execSQL("DROP TABLE IF EXISTS denuncias");
        db.execSQL("DROP TABLE IF EXISTS vecinos");
        onCreate(db);
    }
}
