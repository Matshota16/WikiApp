package com.example.wikiver01;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Comentario;
import com.example.wikiver01.modelos.Juegos;
import com.example.wikiver01.modelos.Publicacion;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ComentarioComunidadJuegoFragment extends Fragment {

    private TextView tvTituloPublicacion, tvDescripcion, tvAutor, tvComentarios, tvLikes;

    private RecyclerView recyclerComentarios;
    private com.example.wikiver01.adaptadores.ComentarioComunidadJuegoAdapter adapter;

    private int idPublicacion;
    private final List<Comentario> listaComentarios = new ArrayList<>();


    public ComentarioComunidadJuegoFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_comentario_comunidad_juego, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerComentarios = view.findViewById(R.id.recyclerComentarios);

        tvTituloPublicacion = view.findViewById(R.id.tvTituloPublicacion);
        tvDescripcion = view.findViewById(R.id.tvDescripcion);
        tvAutor = view.findViewById(R.id.tvAutor);
        tvComentarios = view.findViewById(R.id.tvComentarios);
        tvLikes = view.findViewById(R.id.tvLikes);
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
                    Call<List<Comentario>> call1 = api.obtenerComentariosDePublicaciones(id);
                    call1.enqueue(new Callback<List<Comentario>>() {
                        @Override
                        public void onResponse(Call<List<Comentario>> call, Response<List<Comentario>> response) {
                            adapter.setComentario(response.body());
                            recyclerComentarios.setVisibility(View.VISIBLE);
                        }

                        @Override
                        public void onFailure(Call<List<Comentario>> call, Throwable throwable) {

                        }
                    });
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
    public void mostrarElementos(Publicacion publicacion){
        tvTituloPublicacion.setText(publicacion.getTitulop());
        tvDescripcion.setText(publicacion.getContenidop());
        tvLikes.setText(String.valueOf(publicacion.getNumerodelikes()));
        tvAutor.setText(publicacion.getNombre());
        tvComentarios.setText(String.valueOf(publicacion.getNumerodecomentarios()));
    }
}