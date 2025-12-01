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

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Juegos;
import com.example.wikiver01.modelos.Publicacion;
import com.example.wikiver01.modelos.info;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class InicioFragment extends Fragment {

    private static final String TAG = "InicioFragment";
    private Button verJuegos;
    private ImageButton btnIniciarSesion, btnJuegos;
    private TextView tvPublicaciones, tvJuegos;
    private RecyclerView recyclerComunidadReciente, recyclerJuegosDestacados;
    private com.example.wikiver01.adaptadores.PublicacionAdapter adapterP;
    private com.example.wikiver01.adaptadores.JuegosAdapter adapterJ;
    private final List<Publicacion> listaPublicaciones = new ArrayList<>();
    private final List<Juegos> listaJuegos = new ArrayList<>();


    public InicioFragment() {
        // Required empty public constructor
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        recyclerComunidadReciente = view.findViewById(R.id.recyclerComunidadReciente);
        recyclerJuegosDestacados = view.findViewById(R.id.recyclerJuegosDestacados);
        verJuegos = view.findViewById(R.id.verJuegos);

        tvJuegos = view.findViewById(R.id.tvJuegos);
        tvPublicaciones = view.findViewById(R.id.tvPublicaciones);

        btnIniciarSesion = view.findViewById(R.id.btnIniciarSesion);
        btnJuegos = view.findViewById(R.id.btnJuegos);

        recyclerComunidadReciente.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerJuegosDestacados.setLayoutManager(new LinearLayoutManager(getContext()));
        adapterP = new com.example.wikiver01.adaptadores.PublicacionAdapter(requireContext(), listaPublicaciones);
        adapterJ = new com.example.wikiver01.adaptadores.JuegosAdapter(requireContext(), listaJuegos);
        recyclerComunidadReciente.setAdapter(adapterP);
        recyclerJuegosDestacados.setAdapter(adapterJ);

        SharedPreferences sp = getActivity().getSharedPreferences("Usuario", MODE_PRIVATE);
        int idusuario = sp.getInt("idUsuario", -1);
        String email = sp.getString("Correo", "");
        String contenido = sp.getAll().toString();

        btnIniciarSesion.setOnClickListener(v -> {
            if (email.isEmpty()){
                Toast.makeText(getContext(), "No se a iniciado sesion", Toast.LENGTH_LONG).show();
                Navigation.findNavController(v).navigate(R.id.action_inicioFragment_to_usuariosFragment);
            } else {
                Navigation.findNavController(v).navigate(R.id.action_inicioFragment_to_detalleUsuariosFragment);
            }

        });

        btnJuegos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_inicioFragment_to_juegosFragment);
            }
        });

        verJuegos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_inicioFragment_to_juegosFragment);
            }
        });


        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);

        Call<List<Juegos>> call = api.obtenerJuegos();

        Call<info> call2 = api.obtenerInfo();

        call2.enqueue(new Callback<info>() {
            @Override
            public void onResponse(Call<info> call, Response<info> response) {
                mostrarDetalles((info) response.body());
            }

            @Override
            public void onFailure(Call<info> call, Throwable t) {
                Toast.makeText(getContext(), "Error de red: " + t.getMessage(), Toast.LENGTH_LONG).show();
                Log.e(TAG, "Error de conexión o red", t);
            }
        });

        call.enqueue(new Callback<List<Juegos>>() {
            @Override
            public void onResponse(@NonNull Call<List<Juegos>> call, @NonNull Response<List<Juegos>> response) {
                //progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    adapterJ.setJuegos(response.body());
                    recyclerJuegosDestacados.setVisibility(View.VISIBLE);
                } else {
                    Toast.makeText(getContext(), "Error al cargar juegos. Código: " + response.code(), Toast.LENGTH_LONG).show();
                    Log.e(TAG, "Respuesta no exitosa: " + response.code());
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Juegos>> call, @NonNull Throwable t) {
                //progressBar.setVisibility(View.GONE);

                Toast.makeText(getContext(), "Error de red: " + t.getMessage(), Toast.LENGTH_LONG).show();
                Log.e(TAG, "Error de conexión o red", t);
            }
        });

        Call<List<Publicacion>> call1 =
                api.publicacionesPopulares();

        call1.enqueue(new Callback<List<Publicacion>>() {
            @Override
            public void onResponse(Call<List<Publicacion>> call, Response<List<Publicacion>> response) {
                if (response.isSuccessful() && response.body() != null) {

                    adapterP.setJuegos(response.body());
                    recyclerComunidadReciente.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<List<Publicacion>> call, Throwable throwable) {
            }
        });



    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_inicio, container, false);
    }

    private void mostrarDetalles(info inf) {
        tvJuegos.setText(String.valueOf(inf.getTotal_juegos()));
        tvPublicaciones.setText(String.valueOf(inf.getTotal_publicaciones()));
    }
}

