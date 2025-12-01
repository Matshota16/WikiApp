package com.example.wikiver01;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Publicacion;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class PublicarFragment extends Fragment {

    private int idComunidad;
    private EditText etTituloPublicacion, etContenidoPublicacion;
    private Button btnPublicar;

    private ImageButton btnIrInicio, btnRegresar;

    public PublicarFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_publicar, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etTituloPublicacion = view.findViewById(R.id.etTituloPublicacion);
        etContenidoPublicacion = view.findViewById(R.id.etContenidoPublicacion);
        btnRegresar = view.findViewById(R.id.btnRegresar);
        btnIrInicio = view.findViewById(R.id.btnIrInicio);
        btnPublicar = view.findViewById(R.id.btnPublicar);

        idComunidad = getArguments().getInt("idComunidad", -1);

        SharedPreferences sp = getActivity().getSharedPreferences("Usuario", MODE_PRIVATE);
        int idusuario = sp.getInt("idUsuario", -1);

        btnIrInicio.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_publicarFragment_to_inicioFragment);
        });

        btnRegresar.setOnClickListener(v -> {
            Navigation.findNavController(v).popBackStack();
        });

        btnPublicar.setOnClickListener(v -> {

            String tituloP = etTituloPublicacion.getText().toString().trim();
            String contenidoP = etContenidoPublicacion.getText().toString().trim();

            if (tituloP.isEmpty()) {
                etTituloPublicacion.setError("El título es obligatorio");
                return;
            }

            if (contenidoP.isEmpty()) {
                etContenidoPublicacion.setError("El contenido es obligatorio");
                return;
            }

            WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);
            Call<Publicacion> call = api.publicar(idusuario, idComunidad, tituloP, contenidoP);

            call.enqueue(new Callback<Publicacion>() {
                @Override
                public void onResponse(Call<Publicacion> call, Response<Publicacion> response) {
                    if (response.isSuccessful()) {
                        Toast.makeText(getContext(), "Publicación añadida con éxito", Toast.LENGTH_LONG).show();
                        Navigation.findNavController(v).popBackStack();
                    } else {
                        Toast.makeText(getContext(), "Error al publicar", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Publicacion> call, Throwable throwable) {
                    Toast.makeText(getContext(), "Fallo de conexión: " + throwable.getMessage(), Toast.LENGTH_LONG).show();
                }
            });

        });

    }
}
