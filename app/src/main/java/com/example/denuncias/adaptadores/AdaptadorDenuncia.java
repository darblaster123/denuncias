package com.example.denuncias.adaptadores;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.denuncias.R;
import com.example.denuncias.modelo.Denuncia;
import java.util.ArrayList;
public class AdaptadorDenuncia extends RecyclerView.Adapter<AdaptadorDenuncia.ViewHolder> {
    private ArrayList<Denuncia> lista;
    public AdaptadorDenuncia(ArrayList<Denuncia> l){this.lista=l;}
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent,int viewType){
        View v= LayoutInflater.from(parent.getContext()).inflate(R.layout.item_denuncia,parent,false);
        return new ViewHolder(v);
    }
    @Override
    public void onBindViewHolder(ViewHolder h,int pos){
        Denuncia d=lista.get(pos);
        h.txtFecha.setText(d.getFecha());
        h.txtDetalle.setText(d.getDetalle());
    }
    @Override
    public int getItemCount(){return lista.size();}
    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView txtFecha,txtDetalle;
        ViewHolder(View v){super(v);txtFecha=v.findViewById(R.id.txtFecha);txtDetalle=v.findViewById(R.id.txtDetalle);}
    }
}
