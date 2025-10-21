package com.example.denuncias.ui;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.denuncias.R;
import com.example.denuncias.adaptadores.AdaptadorDenuncia;
import com.example.denuncias.dao.DenunciaBD;
public class PrincipalActivity extends AppCompatActivity {
    RecyclerView lista;
    DenunciaBD dao;
    @Override protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_principal);
        lista=findViewById(R.id.listaDenuncias);
        Button btnNuevo=findViewById(R.id.btnNuevo);
        dao=new DenunciaBD(this);
        btnNuevo.setOnClickListener(v-> startActivity(new Intent(this,RegistrarDenunciaActivity.class)));
    }
    @Override protected void onResume(){
        super.onResume();
        lista.setLayoutManager(new LinearLayoutManager(this));
        lista.setAdapter(new AdaptadorDenuncia(dao.listar()));
    }
}
