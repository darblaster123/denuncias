package com.example.denuncias.ui;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.denuncias.R;
import com.example.denuncias.dao.VecinoBD;
import com.example.denuncias.modelo.Vecino;
public class InicioSesionActivity extends AppCompatActivity {
    EditText txtDni,txtContrasena; Button btnEntrar;
    VecinoBD dao;
    @Override protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_inicio_sesion);
        txtDni=findViewById(R.id.txtDni);
        txtContrasena=findViewById(R.id.txtContrasena);
        btnEntrar=findViewById(R.id.btnEntrar);
        dao=new VecinoBD(this);
        btnEntrar.setOnClickListener(v->{
            Vecino usu=dao.login(txtDni.getText().toString(),txtContrasena.getText().toString());
            if(usu!=null){
                SharedPreferences p=getSharedPreferences("sesion",MODE_PRIVATE);
                p.edit().putLong("id",usu.getId()).apply();
                startActivity(new Intent(this,PrincipalActivity.class));
                finish();
            }else Toast.makeText(this,"Datos incorrectos",Toast.LENGTH_SHORT).show();
        });
    }
}
