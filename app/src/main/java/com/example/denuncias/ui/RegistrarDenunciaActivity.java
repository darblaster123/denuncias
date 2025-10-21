package com.example.denuncias.ui;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.denuncias.R;
import com.example.denuncias.dao.DenunciaBD;
import com.example.denuncias.modelo.Denuncia;
public class RegistrarDenunciaActivity extends AppCompatActivity {
    EditText txtFecha,txtDetalle; Button btnGuardar;
    DenunciaBD dao;
    @Override protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_registrar_denuncia);
        txtFecha=findViewById(R.id.txtFecha);
        txtDetalle=findViewById(R.id.txtDetalle);
        btnGuardar=findViewById(R.id.btnGuardar);
        dao=new DenunciaBD(this);
        btnGuardar.setOnClickListener(v->{
            SharedPreferences p=getSharedPreferences("sesion",MODE_PRIVATE);
            long idVecino=p.getLong("id",-1);
            Denuncia d=new Denuncia();
            d.setVecinoId(idVecino);
            d.setFecha(txtFecha.getText().toString());
            d.setDetalle(txtDetalle.getText().toString());
            long id=dao.insertar(d);
            if(id>0){Toast.makeText(this,"Denuncia guardada",Toast.LENGTH_SHORT).show();finish();}
            else Toast.makeText(this,"Error al guardar",Toast.LENGTH_SHORT).show();
        });
    }
}
