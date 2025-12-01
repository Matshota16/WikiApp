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
import android.widget.ImageButton;

import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Comunidad;
import com.example.wikiver01.modelos.Publicacion;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetalleUsuariosFragment extends Fragment {

    private MaterialTextView tvIdUsuario, tvEmail;
    private MaterialButton btnCerrarSesion;
    private ImageButton btnVerInicioIcon;
    private ImageButton btnIniciarSesion, btnJuegos;
    private RecyclerView recyclerMisPublicaciones;
    private com.example.wikiver01.adaptadores.PublicacionAdapter adapter;

    private final List<Publicacion> listaPublicaciones = new ArrayList<>();


    public DetalleUsuariosFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_detalle_usuarios, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SharedPreferences sp = getActivity().getSharedPreferences("Usuario", MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();

        int idusuario = sp.getInt("idUsuario", -1);
        String email = sp.getString("Correo", "");

        tvIdUsuario = view.findViewById(R.id.tvIdUsuario);
        tvEmail = view.findViewById(R.id.tvEmail);
        btnVerInicioIcon = view.findViewById(R.id.btnVerInicioIcon);
        btnJuegos = view.findViewById(R.id.btnJuegos);
        btnCerrarSesion = view.findViewById(R.id.btnCerrarSesion);
        recyclerMisPublicaciones = view.findViewById(R.id.recyclerMisPublicaciones);

        tvIdUsuario.setText(String.valueOf(idusuario));
        tvEmail.setText(email);

        recyclerMisPublicaciones.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new com.example.wikiver01.adaptadores.PublicacionAdapter(requireContext(), listaPublicaciones);
        recyclerMisPublicaciones.setAdapter(adapter);

        btnJuegos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_detalleUsuariosFragment_to_juegosFragment);
            }
        });

        btnVerInicioIcon.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_detalleUsuariosFragment_to_inicioFragment);
        });

        btnCerrarSesion.setOnClickListener(v -> {
            editor.clear();
            editor.apply();
            Navigation.findNavController(v).navigate(R.id.action_detalleUsuariosFragment_to_juegosFragment);
        });

        mostrarPublicacionesUsuario(idusuario);
    }

    private void mostrarPublicacionesUsuario(int id) {

        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);
        Call<List<Publicacion>> call1 = api.publicacionesPorUsuario(id);

        call1.enqueue(new Callback<List<Publicacion>>() {
            @Override
            public void onResponse(Call<List<Publicacion>> call, Response<List<Publicacion>> response) {
                if (response.isSuccessful() && response.body() != null) {

                    adapter.setJuegos(response.body());
                    recyclerMisPublicaciones.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<List<Publicacion>> call, Throwable throwable) {
            }
        });



    }
}