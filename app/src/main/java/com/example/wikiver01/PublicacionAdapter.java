package com.example.wikiver01.adaptadores;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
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
import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Juegos;
import com.example.wikiver01.modelos.LikeResponse;
import com.example.wikiver01.modelos.Publicacion;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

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

        String fechaPublicacion = publicacion.getFechadepublicacionp();
        String fechaActualizacion = publicacion.getFechadeactualizacionp();

        if (fechaActualizacion != null && !fechaActualizacion.trim().isEmpty()) {

            String fechaFormateada = tiempoTranscurrido(fechaActualizacion);
            holder.tvFecha.setText("Editado: " + fechaFormateada);

        } else {
            String fechaFormateada = tiempoTranscurrido(fechaPublicacion);
            holder.tvFecha.setText(fechaFormateada);
        }


        holder.tvTituloPublicacion.setText(publicacion.getTitulop());
        holder.tvDescripcion.setText(publicacion.getContenidop());
        holder.tvLikes.setText(String.valueOf(publicacion.getNumerodelikes()));
        holder.tvAutor.setText(publicacion.getNombre());
        holder.tvComentarios.setText(String.valueOf(publicacion.getNumerodecomentarios()));

        holder.tvLikes.setOnClickListener(v -> {

            WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);

            Call<LikeResponse> call = api.likePublicacion(publicacion.getIdpublicacion());

            holder.tvLikes.setEnabled(false);

            call.enqueue(new Callback<LikeResponse>() {
                @Override
                public void onResponse(Call<LikeResponse> call, Response<LikeResponse> response) {
                    holder.tvLikes.setEnabled(true);
                    holder.tvLikes.setTextColor(Color.BLUE);

                    if (response.isSuccessful() && response.body() != null) {

                        String nuevosLikes = response.body().getNumeroDeLikes();
                        publicacion.setNumerodelikes(Integer.parseInt(nuevosLikes));

                        holder.tvLikes.setText(nuevosLikes);
                    }
                }

                @Override
                public void onFailure(Call<LikeResponse> call, Throwable t) {
                    holder.tvLikes.setEnabled(true);
                    Toast.makeText(holder.itemView.getContext(),
                            "Error al dar like: " + t.getMessage(),
                            Toast.LENGTH_SHORT).show();
                }
            });
        });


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

                        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);

                        Call<ResponseBody> call = api.eliminarPublicacion(
                                publicacion.getIdpublicacion(),
                                idusuario
                        );
                        call.enqueue(new Callback<ResponseBody>() {
                            @Override
                            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                                if (response.isSuccessful()) {
                                    Toast.makeText(holder.itemView.getContext(),
                                            "Publicación eliminada", Toast.LENGTH_SHORT).show();
                                    listaPublicaciones.remove(holder.getAdapterPosition());
                                    notifyItemRemoved(holder.getAdapterPosition());
                                    notifyItemRangeChanged(holder.getAdapterPosition(), listaPublicaciones.size());
                                }
                                else {
                                    Toast.makeText(holder.itemView.getContext(),
                                            "Error al eliminar (código " + response.code() + ")",
                                            Toast.LENGTH_LONG).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<ResponseBody> call, Throwable t) {
                                Toast.makeText(holder.itemView.getContext(),
                                        "Error: " + t.getMessage(),
                                        Toast.LENGTH_LONG).show();
                            }
                        });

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
        return listaPublicaciones != null ? listaPublicaciones.size() : 0;
    }

    public void setJuegos(List<Publicacion> nuevasPublicaciones) {
        this.listaPublicaciones = nuevasPublicaciones;
        notifyDataSetChanged();
    }

    static class PublicacionViewHolder extends RecyclerView.ViewHolder {
        ImageView imageIcono;
        TextView tvTituloPublicacion, tvDescripcion, tvLikes, tvAutor, tvComentarios, tvFecha;
        ImageButton btnRegresar, btnDetalleJuego, btnVerMas;

        public PublicacionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTituloPublicacion = itemView.findViewById(R.id.tvTituloPublicacion);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvLikes = itemView.findViewById(R.id.tvLikes);
            tvAutor = itemView.findViewById(R.id.tvAutor);
            tvFecha = itemView.findViewById(R.id.tvFecha);
            tvComentarios = itemView.findViewById(R.id.tvComentarios);
            btnVerMas = itemView.findViewById(R.id.btnVerMas);
        }
    }
}