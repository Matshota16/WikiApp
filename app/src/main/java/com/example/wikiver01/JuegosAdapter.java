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
import com.example.wikiver01.modelos.Juegos;

import java.util.List;

public class JuegosAdapter extends RecyclerView.Adapter<JuegosAdapter.JuegoViewHolder> {

    private final Context context;
    private List<Juegos> listaJuegos;

    public JuegosAdapter(Context context, List<Juegos> listaJuegos) {
        this.context = context;
        this.listaJuegos = listaJuegos;
    }

    @NonNull
    @Override
    public JuegoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_juego, parent, false);
        return new JuegoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JuegoViewHolder holder, int position) {
        Juegos juego = listaJuegos.get(position);

        holder.textNombre.setText(juego.getNombre());
        holder.textGenero.setText("Género: " + juego.getGenero());
        holder.textPlataforma.setText("Plataforma: " + juego.getPlataforma());

        Glide.with(context)
                .load(juego.getIconUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.imageIcono);


        holder.itemView.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putInt("idJuego", juego.getIdJuego());
            Navigation.findNavController(v)
                    .navigate(R.id.action_juegosFragment_to_detalleJuegoFragment, args);
        });
        holder.btnRegresar.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putInt("idJuego", juego.getIdJuego());
            Navigation.findNavController(v)
                    .navigate(R.id.action_juegosFragment_to_detalleJuegoFragment, args);
        });
        holder.btnDetalleJuego.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putInt("idJuego", juego.getIdJuego());
            Navigation.findNavController(v)
                    .navigate(R.id.action_juegosFragment_to_detalleJuegoFragment, args);
        });
    }

    @Override
    public int getItemCount() {
        return listaJuegos != null ? listaJuegos.size() : 0;
    }

    public void setJuegos(List<Juegos> nuevosJuegos) {
        this.listaJuegos = nuevosJuegos;
        notifyDataSetChanged();
    }

    static class JuegoViewHolder extends RecyclerView.ViewHolder {
        ImageView imageIcono;
        TextView textNombre, textGenero, textPlataforma, textId;
        ImageButton btnRegresar, btnDetalleJuego;

        public JuegoViewHolder(@NonNull View itemView) {
            super(itemView);
            imageIcono = itemView.findViewById(R.id.imageViewIcono);
            textNombre = itemView.findViewById(R.id.textViewNombre);
            textGenero = itemView.findViewById(R.id.textViewGenero);
            textPlataforma = itemView.findViewById(R.id.textViewPlataforma);
            btnRegresar = itemView.findViewById(R.id.btnRegresar);
            btnDetalleJuego = itemView.findViewById(R.id.btnDetalleJuego);
            //textId = itemView.findViewById(R.id.textViewId);
        }
    }
}


