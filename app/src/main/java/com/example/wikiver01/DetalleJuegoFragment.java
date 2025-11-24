package com.example.wikiver01;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.bumptech.glide.Glide;
import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Juegos;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetalleJuegoFragment extends Fragment {

    private int idJuego;
    private TextView tvNombre, tvResumen, tvGenero, tvPlataforma, tvTituloNavbar;
    private ImageView btnRegresar;
    private ImageView ivIcono;
    private Button btnVerItems, btnVerComunidad;
    private ImageButton btnIrInicio;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_detalle_juego, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvNombre = view.findViewById(R.id.textViewDetalleNombre);
        tvResumen = view.findViewById(R.id.textViewDetalleResumen);
        tvGenero = view.findViewById(R.id.textViewDetalleGenero);
        tvPlataforma = view.findViewById(R.id.textViewDetallePlataforma);
        tvTituloNavbar = view.findViewById(R.id.tvTituloNavbar);
        ivIcono = view.findViewById(R.id.imageViewDetalleIcono);
        btnIrInicio = view.findViewById(R.id.btnIrInicio);
        btnRegresar = view.findViewById(R.id.btnRegresar);
        btnVerItems = view.findViewById(R.id.btnVerItems);
        btnVerComunidad = view.findViewById(R.id.btnVerComunidad);

        btnIrInicio.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_juegosFragment_to_inicioFragment);
        });

        btnRegresar.setOnClickListener(v -> {
            Navigation.findNavController(v).popBackStack();
        });


        btnVerItems.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putInt("idJuego", idJuego);
            Navigation.findNavController(v).navigate(R.id.action_detalleJuegoFragment_to_itemsJuegoFragment, args);
        });


        btnVerComunidad.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putInt("idJuego", idJuego);
            Navigation.findNavController(v).navigate(R.id.action_detalleJuegoFragment_to_comunidadJuegoFragment, args);
        });


        if (getArguments() != null) {
            idJuego = getArguments().getInt("idJuego", -1);
            if (idJuego != -1) {
                cargarDetallesJuego(idJuego);
            } else {
                Toast.makeText(getContext(), "ID no válido.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void cargarDetallesJuego(int id) {
        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);
        Call<Juegos> call = api.obtenerJuegoPorId(id);

        call.enqueue(new Callback<Juegos>() {
            @Override
            public void onResponse(Call<Juegos> call, Response<Juegos> response) {
                if (response.isSuccessful() && response.body() != null) {
                    mostrarDetalles(response.body());
                } else {
                    Toast.makeText(getContext(), "Error al cargar detalles.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Juegos> call, Throwable t) {
                Toast.makeText(getContext(), "Fallo de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void mostrarDetalles(Juegos juego) {
        tvNombre.setText(juego.getNombre());
        tvResumen.setText(juego.getResumen());
        tvGenero.setText("Género: " + juego.getGenero());
        tvPlataforma.setText("Plataforma: " + juego.getPlataforma());
        tvTituloNavbar.setText(juego.getNombre());

        Glide.with(this)
                .load(juego.getIconUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .into(ivIcono);
    }
}
