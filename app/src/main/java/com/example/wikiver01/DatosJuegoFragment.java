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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.wikiver01.adapters.DatosAdapter; // Usamos el adaptador genérico
import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Enemigo;
import com.example.wikiver01.modelos.ItemJuego;
import com.example.wikiver01.modelos.MetroidvaniaData; // Usamos la interfaz base
import com.example.wikiver01.modelos.Mision;
import com.example.wikiver01.modelos.Zonas;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// Renombrado de ItemsJuegoFragment a DatosJuegoFragment
public class DatosJuegoFragment extends Fragment {

    private int idJuego;
    private RecyclerView recyclerView;
    private DatosAdapter adapter;
    private int idJuegoActual = -1;
    private Button btnTagItems, btnTagEnemigos, btnTagZonas, btnTagMision;
    private ImageView btnRegresar;
    private ImageButton btnIrInicio;
    private TextView tvTituloNavbar;
    private Button btnVerItems, btnVerComunidad;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_items_juego, container, false);

        idJuego = getArguments().getInt("idJuego", -1);

        tvTituloNavbar = view.findViewById(R.id.tvTituloNavbar);

        btnTagItems = view.findViewById(R.id.btnTagItems);
        btnTagEnemigos = view.findViewById(R.id.btnTagEnemigos);
        btnTagZonas = view.findViewById(R.id.btnTagZonas);
        btnTagMision = view.findViewById(R.id.btnTagMision);

        btnIrInicio = view.findViewById(R.id.btnIrInicio);
        btnRegresar = view.findViewById(R.id.btnRegresar);
        btnVerItems = view.findViewById(R.id.btnVerItems);
        btnVerComunidad = view.findViewById(R.id.btnVerComunidad);

        recyclerView = view.findViewById(R.id.recyclerItems);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new DatosAdapter(getContext());
        recyclerView.setAdapter(adapter);

        tvTituloNavbar.setText("Objetos");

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
            Navigation.findNavController(v).navigate(R.id.action_detalleJuegoFragment_to_itemsJuegoFragment, args);
        });


        btnVerComunidad.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putInt("idJuego", idJuego);
            Navigation.findNavController(v).navigate(R.id.action_itemsJuegoFragment_to_comunidadJuegoFragment, args);
        });

        if (getArguments() != null) {
            idJuegoActual = getArguments().getInt("idJuego", -1);
            if (idJuegoActual != -1) {
                btnTagItems.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        cargarDatos(MetroidvaniaData.TYPE_ITEM);
                    }
                });

                btnTagEnemigos.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        cargarDatos(MetroidvaniaData.TYPE_ENEMIGO);
                    }
                });
                btnTagZonas.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        cargarDatos(MetroidvaniaData.TYPE_ZONA);
                    }
                });

                btnTagMision.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        cargarDatos(MetroidvaniaData.TYPE_MISION);
                    }
                });

            } else {
                Toast.makeText(getContext(), "ID de juego no válido.", Toast.LENGTH_SHORT).show();
            }
        }

        return view;
    }

    private void cargarDatos(int tipoDatos) {

        if (idJuegoActual == -1) return;

        adapter.setTipoActual(tipoDatos);

        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);

        if (tipoDatos == MetroidvaniaData.TYPE_ITEM) {

            Call<List<ItemJuego>> call = api.obtenerItemsPorJuego(idJuegoActual);
            ejecutarCall(call);

        } else if (tipoDatos == MetroidvaniaData.TYPE_ENEMIGO) {

            Call<List<Enemigo>> call = api.obtenerEnemigosPorJuego(idJuegoActual);
            ejecutarCall(call);

        } else if (tipoDatos == MetroidvaniaData.TYPE_ZONA) {

            Call<List<Zonas>> call = api.obtenerZonasPorJuego(idJuegoActual);
            ejecutarCall(call);

        } else if (tipoDatos == MetroidvaniaData.TYPE_MISION) {

            Call<List<Mision>> call = api.obtenerMisionPorJuego(idJuegoActual);
            ejecutarCall(call);

        } else {
            Toast.makeText(getContext(), "Categoría no soportada.", Toast.LENGTH_SHORT).show();
        }
    }

    private <T extends MetroidvaniaData> void ejecutarCall(Call<List<T>> call) {
        call.enqueue(new Callback<List<T>>() {
            @Override
            public void onResponse(Call<List<T>> call, Response<List<T>> response) {

                if (response.isSuccessful() && response.body() != null) {
                    adapter.setDatos(response.body());
                } else {
                    adapter.setDatos(new ArrayList<>());
                }
            }

            @Override
            public void onFailure(Call<List<T>> call, Throwable t) {
                adapter.setDatos(new ArrayList<>());
            }
        });
    }
}