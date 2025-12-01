package com.example.wikiver01;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Comentario;
import com.example.wikiver01.modelos.LikeResponse;
import com.example.wikiver01.modelos.Publicacion;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ComentarioComunidadJuegoFragment extends Fragment {

    private TextView tvTituloPublicacion, tvDescripcion, tvAutor, tvComentarios, tvLikes;

    private RecyclerView recyclerComentarios;
    private EditText etComentario;
    private ImageButton btnEnviarComentario;

    private com.example.wikiver01.adaptadores.ComentarioComunidadJuegoAdapter adapter;

    private int idPublicacion;
    private final List<Comentario> listaComentarios = new ArrayList<>();


    public ComentarioComunidadJuegoFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_comentario_comunidad_juego, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerComentarios = view.findViewById(R.id.recyclerComentarios);

        etComentario = view.findViewById(R.id.etComentario);
        tvTituloPublicacion = view.findViewById(R.id.tvTituloPublicacion);
        tvDescripcion = view.findViewById(R.id.tvDescripcion);
        tvAutor = view.findViewById(R.id.tvAutor);
        tvComentarios = view.findViewById(R.id.tvComentarios);
        tvLikes = view.findViewById(R.id.tvLikes);
        btnEnviarComentario = view.findViewById(R.id.btnEnviarComentario);

        idPublicacion = getArguments().getInt("idPublicacion", -1);

        recyclerComentarios.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new com.example.wikiver01.adaptadores.ComentarioComunidadJuegoAdapter(requireContext(), listaComentarios);
        recyclerComentarios.setAdapter(adapter);

        cargarElementos(idPublicacion);
    }

    public void cargarElementos(int id){
        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);
        Call<Publicacion> call = api.obtenerPublicacionDeComunidad(id);

        call.enqueue(new Callback<Publicacion>() {
            @Override
            public void onResponse(Call<Publicacion> call, Response<Publicacion> response) {
                if (response.isSuccessful() && response.body() != null) {

                    mostrarElementos(response.body());
                    cargarComentarios(id);

                } else {
                    Toast.makeText(getContext(), "Error al cargar detalles.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Publicacion> call, Throwable t) {
                Toast.makeText(getContext(), "Fallo de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void cargarComentarios(int id){
        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);

        Call<List<Comentario>> call = api.obtenerComentariosDePublicaciones(id);
        call.enqueue(new Callback<List<Comentario>>() {
            @Override
            public void onResponse(Call<List<Comentario>> call, Response<List<Comentario>> response) {
                if (response.isSuccessful() && response.body() != null) {

                    listaComentarios.clear();
                    listaComentarios.addAll(response.body());
                    adapter.notifyDataSetChanged();

                    recyclerComentarios.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<List<Comentario>> call, Throwable throwable) {}
        });
    }


    public void mostrarElementos(Publicacion publicacion){
        tvTituloPublicacion.setText(publicacion.getTitulop());
        tvDescripcion.setText(publicacion.getContenidop());
        tvLikes.setText(String.valueOf(publicacion.getNumerodelikes()));
        tvAutor.setText(publicacion.getNombre());
        tvComentarios.setText(String.valueOf(publicacion.getNumerodecomentarios()));

        tvLikes.setOnClickListener(v -> {
            WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);

            Call<LikeResponse> call = api.likePublicacion(publicacion.getIdpublicacion());

            tvLikes.setEnabled(false);

            call.enqueue(new Callback<LikeResponse>() {
                @Override
                public void onResponse(Call<LikeResponse> call, Response<LikeResponse> response) {
                    tvLikes.setEnabled(true);
                    tvLikes.setTextColor(Color.BLUE);

                    if (response.isSuccessful() && response.body() != null) {

                        String nuevosLikes = response.body().getNumeroDeLikes();
                        publicacion.setNumerodelikes(Integer.parseInt(nuevosLikes));

                        tvLikes.setText(nuevosLikes);
                    }
                }

                @Override
                public void onFailure(Call<LikeResponse> call, Throwable t) {
                    tvLikes.setEnabled(true);
                    Toast.makeText(getContext(),
                            "Error al dar like: " + t.getMessage(),
                            Toast.LENGTH_SHORT).show();
                }
            });
        });

        btnEnviarComentario.setOnClickListener(v -> {

            String contenidoC = etComentario.getText().toString().trim();

            if (contenidoC.isEmpty()) {
                etComentario.setError("El contenido es obligatorio");
                return;
            }

            SharedPreferences sp = requireActivity().getSharedPreferences("Usuario", MODE_PRIVATE);
            int idusuario = sp.getInt("idUsuario", -1);

            WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);
            Call<Comentario> call = api.comentar(idusuario, idPublicacion, contenidoC);

            call.enqueue(new Callback<Comentario>() {
                @Override
                public void onResponse(Call<Comentario> call, Response<Comentario> response) {
                    if (response.isSuccessful()) {

                        Toast.makeText(getContext(), "Comentario publicado con éxito", Toast.LENGTH_LONG).show();

                        etComentario.setText("");

                        cargarComentarios(idPublicacion);

                    } else {
                        Toast.makeText(getContext(), "Error al comentar", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Comentario> call, Throwable throwable) {
                    Toast.makeText(getContext(), "Fallo de conexión: " + throwable.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        });
    }
}
