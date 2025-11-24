package com.example.wikiver01;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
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
import android.widget.ProgressBar;
import android.widget.Toast;

import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Publicacion;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class EditarPublicacionFragment extends Fragment {

    private EditText etContenidoEditar;
    private Button btnActualizar;

    private int idPublicacion;
    private String contenidoActual;

    public EditarPublicacionFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_editar_publicacion, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etContenidoEditar = view.findViewById(R.id.editContenidoPublicacion);
        btnActualizar = view.findViewById(R.id.btnGuardarPublicacion);

        idPublicacion = getArguments().getInt("idPublicacion", -1);
        contenidoActual = getArguments().getString("contenidoActual", "");

        etContenidoEditar.setText(contenidoActual);

        SharedPreferences sp = getActivity().getSharedPreferences("Usuario", MODE_PRIVATE);
        int idUsuario = sp.getInt("idUsuario", -1);

        btnActualizar.setOnClickListener(v -> {

            String nuevoContenido = etContenidoEditar.getText().toString().trim();

            if (nuevoContenido.isEmpty()) {
                etContenidoEditar.setError("El contenido no puede estar vacío");
                return;
            }

            WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);
            Call<Publicacion> call = api.actualizarPublicacion(idPublicacion, idUsuario, nuevoContenido);

            call.enqueue(new Callback<Publicacion>() {
                @Override
                public void onResponse(Call<Publicacion> call, Response<Publicacion> response) {
                    if (response.isSuccessful()) {
                        Toast.makeText(getContext(), "Publicación actualizada", Toast.LENGTH_SHORT).show();
                        Navigation.findNavController(v).popBackStack();
                    } else {
                        Toast.makeText(getContext(), "Error al actualizar", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<Publicacion> call, Throwable t) {
                    Toast.makeText(getContext(), "Error de conexión: " + t.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        });
    }
}

