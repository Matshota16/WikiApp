package com.example.wikiver01.adaptadores;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.wikiver01.R;
import com.example.wikiver01.modelos.Juegos;
import com.example.wikiver01.modelos.Publicacion;

import java.util.List;

public class PublicacionAdapter extends RecyclerView.Adapter<PublicacionAdapter.PublicacionViewHolder> {

    private final Context context;
    private List<Publicacion> listaPublicaciones;

    public PublicacionAdapter(Context context, List<Publicacion> listaPublicaciones) {
        this.context = context;
        this.listaPublicaciones = listaPublicaciones;
    }

    @NonNull
    @Override
    public PublicacionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_publicacion, parent, false);
        return new PublicacionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PublicacionViewHolder holder, int position) {
        Publicacion publicacion = listaPublicaciones.get(position);

        holder.tvTituloPublicacion.setText(publicacion.getTitulop());
        holder.tvDescripcion.setText(publicacion.getContenidop());
        holder.tvLikes.setText(String.valueOf(publicacion.getNumerodelikes()));
        holder.tvAutor.setText(publicacion.getNombre());
        holder.tvComentarios.setText(String.valueOf(publicacion.getNumerodecomentarios()));

        SharedPreferences sp = holder.itemView.getContext().getSharedPreferences("Usuario", Context.MODE_PRIVATE);
        int idusuario = sp.getInt("idUsuario", -1);

        if (idusuario == publicacion.getIdusuario()){
            holder.btnVerMas.setVisibility(View.VISIBLE);

            holder.btnVerMas.setOnClickListener(v -> {

                PopupMenu popup = new PopupMenu(holder.itemView.getContext(), holder.btnVerMas);
                popup.getMenuInflater().inflate(R.menu.menu_ver_mas, popup.getMenu());

                popup.setOnMenuItemClickListener(item -> {
                    if (item.getItemId() == R.id.opEditar) {
                        Bundle args = new Bundle();
                        args.putInt("idPublicacion", publicacion.getIdpublicacion());
                        args.putString("contenidoActual", publicacion.getContenidop());
                        Navigation.findNavController(v).navigate(R.id.action_comunidadJuegoFragment_to_editarPublicacionFragment, args);
                        Toast.makeText(holder.itemView.getContext(), "Editar seleccionado", Toast.LENGTH_SHORT).show();
                        return true;
                    }
                    if (item.getItemId() == R.id.opBorrar) {
                        Toast.makeText(holder.itemView.getContext(), "Borrar seleccionado", Toast.LENGTH_SHORT).show();
                        return true;
                    }
                    return false;
                });

                popup.show();
            });
        } else {
            holder.btnVerMas.setVisibility(View.INVISIBLE);
        }




        holder.itemView.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putInt("idPublicacion", publicacion.getIdpublicacion());
            Navigation.findNavController(v).navigate(R.id.action_comunidadJuegoFragment_to_comentarioComunidadJuegoFragment, args);
        });

    }

    @Override
    public int getItemCount() {
        return listaPublicaciones != null ? listaPublicaciones.size() : 0;
    }

    public void setJuegos(List<Publicacion> nuevasPublicaciones) {
        this.listaPublicaciones = nuevasPublicaciones;
        notifyDataSetChanged();
    }

    static class PublicacionViewHolder extends RecyclerView.ViewHolder {
        ImageView imageIcono;
        TextView tvTituloPublicacion, tvDescripcion, tvLikes, tvAutor, tvComentarios;
        ImageButton btnRegresar, btnDetalleJuego, btnVerMas;

        public PublicacionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTituloPublicacion = itemView.findViewById(R.id.tvTituloPublicacion);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvLikes = itemView.findViewById(R.id.tvLikes);
            tvAutor = itemView.findViewById(R.id.tvAutor);
            tvComentarios = itemView.findViewById(R.id.tvComentarios);
            btnVerMas = itemView.findViewById(R.id.btnVerMas);
        }
    }
}