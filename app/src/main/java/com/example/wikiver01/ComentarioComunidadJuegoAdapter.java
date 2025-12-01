package com.example.wikiver01.adaptadores;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.wikiver01.R;
import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Comentario;
import com.example.wikiver01.modelos.Juegos;
import com.example.wikiver01.modelos.LikeResponse;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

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

        String fechaPublicacion = comentario.getFechadepublicacionc();
        String fechaActualizacion = comentario.getFechadeactualizacionc();

        if (fechaActualizacion != null && !fechaActualizacion.trim().isEmpty()) {

            String fechaFormateada = tiempoTranscurrido(fechaActualizacion);
            holder.tvFechaComentario.setText("Editado: " + fechaFormateada);

        } else {
            String fechaFormateada = tiempoTranscurrido(fechaPublicacion);
            holder.tvFechaComentario.setText(fechaFormateada);
        }

        holder.tvAutorComentario.setText(comentario.getNombre());        holder.tvContenidoComentario.setText(comentario.getContenidoc());
        holder.tvLikesComentario.setText(String.valueOf(comentario.getNumerodelikes()));

        holder.tvLikesComentario.setOnClickListener(v -> {

            WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);

            Call<LikeResponse> call = api.likeComentario(comentario.getIdcomentario());

            holder.tvLikesComentario.setEnabled(false);

            call.enqueue(new Callback<LikeResponse>() {
                @Override
                public void onResponse(Call<LikeResponse> call, Response<LikeResponse> response) {
                    holder.tvLikesComentario.setEnabled(true);
                    holder.tvLikesComentario.setTextColor(Color.BLUE);

                    if (response.isSuccessful() && response.body() != null) {

                        String nuevosLikes = response.body().getNumeroDeLikes();
                        comentario.setNumerodelikes(Integer.parseInt(nuevosLikes));

                        holder.tvLikesComentario.setText(nuevosLikes);
                    }
                }

                @Override
                public void onFailure(Call<LikeResponse> call, Throwable t) {
                    holder.tvLikesComentario.setEnabled(true);
                    Toast.makeText(holder.itemView.getContext(),
                            "Error al dar like: " + t.getMessage(),
                            Toast.LENGTH_SHORT).show();
                }
            });
        });

    }

    public static String tiempoTranscurrido(String fechaTexto) {
        try {
            LocalDateTime fechaPublicacion = null;

            DateTimeFormatter[] formatos = new DateTimeFormatter[]{
                    DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSS"),
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS"),
                    DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS"),
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"),
                    DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"),
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            };

            for (DateTimeFormatter f : formatos) {
                try {
                    fechaPublicacion = LocalDateTime.parse(fechaTexto, f);
                    break;
                } catch (Exception ignored) {}
            }

            if (fechaPublicacion == null) {
                return "";
            }

            LocalDateTime ahora = LocalDateTime.now();

            Duration duracion = Duration.between(fechaPublicacion, ahora);

            long segundos = duracion.getSeconds();
            long minutos = duracion.toMinutes();
            long horas = duracion.toHours();
            long dias = duracion.toDays();
            long semanas = dias / 7;
            long meses = dias / 30;
            long años = dias / 365;

            if (segundos < 60) return "hace un momento";
            if (minutos < 60) return "hace " + minutos + " min";
            if (horas < 24)   return "hace " + horas + " h";
            if (dias == 1)    return "hace 1 día";
            if (dias < 7)     return "hace " + dias + " días";
            if (semanas == 1) return "hace 1 semana";
            if (semanas < 4)  return "hace " + semanas + " semanas";
            if (meses == 1)   return "hace 1 mes";
            if (meses < 12)   return "hace " + meses + " meses";
            if (años == 1)    return "hace 1 año";

            return "hace " + años + " años";

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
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
