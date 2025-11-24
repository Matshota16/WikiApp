package com.example.wikiver01.adaptadores;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.wikiver01.R;
import com.example.wikiver01.modelos.Comentario;
import com.example.wikiver01.modelos.Juegos;

import java.util.List;

public class ComentarioComunidadJuegoAdapter extends RecyclerView.Adapter<ComentarioComunidadJuegoAdapter.ComentarioViewHolder> {

    private final Context context;
    private List<Comentario> listaComentarios;

    public ComentarioComunidadJuegoAdapter(Context context, List<Comentario> listaComentarios) {
        this.context = context;
        this.listaComentarios = listaComentarios;
    }

    @NonNull
    @Override
    public ComentarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_comentario_card, parent, false);
        return new ComentarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ComentarioViewHolder holder, int position) {
        Comentario comentario = listaComentarios.get(position);

        holder.tvAutorComentario.setText(comentario.getNombre());
        holder.tvFechaComentario.setText(comentario.getFechadepublicacionc());
        holder.tvContenidoComentario.setText(comentario.getContenidoc());
        holder.tvLikesComentario.setText(String.valueOf(comentario.getNumerodelikes()));


    }

    @Override
    public int getItemCount() {
        return listaComentarios != null ? listaComentarios.size() : 0;
    }

    public void setComentario(List<Comentario> nuevosComentarios) {
        this.listaComentarios = nuevosComentarios;
        notifyDataSetChanged();
    }

    static class ComentarioViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAvatarComentario;
        TextView tvAutorComentario, tvFechaComentario, tvContenidoComentario, btnResponderComentario, tvLikesComentario;

        public ComentarioViewHolder(@NonNull View itemView) {
            super(itemView);

            ivAvatarComentario = itemView.findViewById(R.id.ivAvatarComentario);

            tvAutorComentario = itemView.findViewById(R.id.tvAutorComentario);
            tvFechaComentario = itemView.findViewById(R.id.tvFechaComentario);
            tvLikesComentario = itemView.findViewById(R.id.tvLikesComentario);
            tvContenidoComentario = itemView.findViewById(R.id.tvContenidoComentario);
            btnResponderComentario = itemView.findViewById(R.id.btnResponderComentario);
        }
    }
}
