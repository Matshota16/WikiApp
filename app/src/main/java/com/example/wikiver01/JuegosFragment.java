package com.example.wikiver01;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wikiver01.R;
import com.example.wikiver01.adaptadores.JuegosAdapter;
import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Juegos;
import com.example.wikiver01.modelos.Usuarios;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class JuegosFragment extends Fragment {

    private static final String TAG = "JuegosFragment";

    private RecyclerView recyclerView;
    private ImageView btnIrInicio, btnRegresar, btnVerInicioIcon, btnIniciarSesion;
    private JuegosAdapter adapter;
    private ProgressBar progressBar;

    private final List<Juegos> listaJuegos = new ArrayList<>();

    public JuegosFragment() {

    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_juegos, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recyclerViewJuegos);
        progressBar = view.findViewById(R.id.progressBarCarga);
        btnIrInicio = view.findViewById(R.id.btnIrInicio);
        btnRegresar = view.findViewById(R.id.btnRegresar);
        btnVerInicioIcon = view.findViewById(R.id.btnVerInicioIcon);
        btnIniciarSesion = view.findViewById(R.id.btnIniciarSesion);

        SharedPreferences sp = getActivity().getSharedPreferences("Usuario", MODE_PRIVATE);
        int idusuario = sp.getInt("idUsuario", -1);
        String email = sp.getString("Correo", "");
        String contenido = sp.getAll().toString();

        btnIrInicio.setOnClickListener(v -> {
                Navigation.findNavController(v).navigate(R.id.action_juegosFragment_to_inicioFragment);
        });

        btnIniciarSesion.setOnClickListener(v -> {
            if (email.isEmpty()){
                Toast.makeText(getContext(), "No se a iniciado sesion", Toast.LENGTH_LONG).show();
                Navigation.findNavController(v).navigate(R.id.action_juegosFragment_to_usuariosFragment);
            } else {
                Navigation.findNavController(v).navigate(R.id.action_juegosFragment_to_detalleUsuariosFragment);
            }

        });

        btnRegresar.setOnClickListener(v -> {
            Navigation.findNavController(v).popBackStack();
        });

        btnVerInicioIcon.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_juegosFragment_to_inicioFragment);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new JuegosAdapter(requireContext(), listaJuegos);
        recyclerView.setAdapter(adapter);

        cargarJuegos();
    }

    private void cargarJuegos() {
        progressBar.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);

        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);
        Call<List<Juegos>> call = api.obtenerJuegos();

        call.enqueue(new Callback<List<Juegos>>() {
            @Override
            public void onResponse(@NonNull Call<List<Juegos>> call, @NonNull Response<List<Juegos>> response) {
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    adapter.setJuegos(response.body());
                    recyclerView.setVisibility(View.VISIBLE);
                } else {
                    Toast.makeText(getContext(), "Error al cargar juegos. Código: " + response.code(), Toast.LENGTH_LONG).show();
                    Log.e(TAG, "Respuesta no exitosa: " + response.code());
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Juegos>> call, @NonNull Throwable t) {
                progressBar.setVisibility(View.GONE);

                Toast.makeText(getContext(), "Error de red: " + t.getMessage(), Toast.LENGTH_LONG).show();
                Log.e(TAG, "Error de conexión o red", t);
            }
        });
    }
}