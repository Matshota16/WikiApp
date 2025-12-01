package com.example.wikiver01;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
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
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Comunidad;
import com.example.wikiver01.adaptadores.PublicacionAdapter;
import com.example.wikiver01.modelos.Juegos;
import com.example.wikiver01.modelos.Publicacion;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ComunidadJuegoFragment extends Fragment {


    private int idJuego;
    private TextView txtTituloNavbar, tvNombreJuegoComunidad, tvNumeroDeUsuarios, tvNumeroDePublicaciones;
    private ImageView btnIniciarSesion, btnRegresar;
    private ImageButton btnIrInicio, btnPublicar;
    private Button btnVerItems, btnVerComunidad, btnVerMapas;
    private RecyclerView recyclerView;
    private PublicacionAdapter adapter;
    private ProgressBar progressBar;

    private final List<Publicacion> listaPublicaciones = new ArrayList<>();

    public ComunidadJuegoFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_comunidad_juego, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        idJuego = getArguments().getInt("idJuego", -1);

        recyclerView = view.findViewById(R.id.recyclerViewPublicaciones);
        //progressBar = view.findViewById(R.id.progressBarCarga);
        txtTituloNavbar = view.findViewById(R.id.txtTituloNavbar);
        tvNombreJuegoComunidad = view.findViewById(R.id.tvNombreJuegoComunidad);
        tvNumeroDeUsuarios = view.findViewById(R.id.tvNumeroDeUsuarios);
        tvNumeroDePublicaciones = view.findViewById(R.id.tvNumeroDePublicaciones);
        btnIrInicio = view.findViewById(R.id.btnIrInicio);
        btnPublicar = view.findViewById(R.id.btnPublicar);
        btnRegresar = view.findViewById(R.id.btnRegresar);
        btnVerItems = view.findViewById(R.id.btnVerItems);
        btnVerMapas = view.findViewById(R.id.btnVerMapas);
        btnVerComunidad = view.findViewById(R.id.btnVerComunidad);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new com.example.wikiver01.adaptadores.PublicacionAdapter(requireContext(), listaPublicaciones);
        recyclerView.setAdapter(adapter);


        SharedPreferences sp = getActivity().getSharedPreferences("Usuario", MODE_PRIVATE);
        int idusuario = sp.getInt("idUsuario", -1);
        String email = sp.getString("Correo", "");
        String contenido = sp.getAll().toString();


        btnIrInicio.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_juegosFragment_to_inicioFragment);
        });

        btnRegresar.setOnClickListener(v -> {
            Navigation.findNavController(v).popBackStack();
        });


        btnVerItems.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putInt("idJuego", idJuego);
            Navigation.findNavController(v).navigate(R.id.action_comunidadJuegoFragment_to_itemsJuegoFragment, args);
        });

        btnVerMapas.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_comunidadJuegoFragment_to_mapasFragment);
        });

        if (getArguments() != null) {
            idJuego = getArguments().getInt("idJuego", -1);
            if (idJuego != -1) {
                cargarDetallesComunidad(idJuego);
            } else {
                Toast.makeText(getContext(), "ID no válido.", Toast.LENGTH_SHORT).show();
            }
        }

    }

    private void cargarDetallesComunidad(int id) {
        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);
        Call<Comunidad> call = api.obtenerComunidadPorId(id);

        call.enqueue(new Callback<Comunidad>() {
            @Override
            public void onResponse(Call<Comunidad> call, Response<Comunidad> response) {
                if (response.isSuccessful() && response.body() != null) {
                    mostrarDetalles(response.body());

                    btnPublicar.setOnClickListener(v -> {
                        Bundle args = new Bundle();
                        args.putInt("idComunidad", response.body().getIdcomunidad());
                        Navigation.findNavController(v).navigate(R.id.action_comunidadJuegoFragment_to_publicarFragment, args);
                    });

                    Call<List<Publicacion>> call1 =
                            api.obtenerPublicacionDeComunidadPorId(response.body().getIdcomunidad());

                    call1.enqueue(new Callback<List<Publicacion>>() {
                        @Override
                        public void onResponse(Call<List<Publicacion>> call, Response<List<Publicacion>> response) {
                            if (response.isSuccessful() && response.body() != null){

                                adapter.setJuegos(response.body());
                                recyclerView.setVisibility(View.VISIBLE);
                            }
                        }

                        @Override
                        public void onFailure(Call<List<Publicacion>> call, Throwable throwable) {
                        }
                    });
                } else {
                    Toast.makeText(getContext(), "Error al cargar detalles.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Comunidad> call, Throwable throwable) {
                Toast.makeText(getContext(), "Fallo de red: " + throwable.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void mostrarDetalles(Comunidad comunidad) {
        txtTituloNavbar.setText("Comunidad: " + comunidad.getNombrejuego());
        tvNombreJuegoComunidad.setText(comunidad.getNombrejuego());
        tvNumeroDeUsuarios.setText(String.valueOf(comunidad.getNumerodeusuarios()));
        tvNumeroDePublicaciones.setText(String.valueOf(comunidad.getNumerodepublicaciones()));


    }
}
