package com.example.wikiver01;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.google.android.material.textfield.TextInputEditText;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegistroFragment extends Fragment {

    private TextInputEditText idNombre, idEmail, idPassword;
    private ProgressBar progress;
    private Button btnRegistrar;

    private ImageButton btnIniciarSesion, btnJuegos, btnVerInicioIcon;

    public RegistroFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_registro, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        idNombre = view.findViewById(R.id.idNombre);
        idEmail = view.findViewById(R.id.idEmail);
        idPassword = view.findViewById(R.id.idPassword);
        btnRegistrar = view.findViewById(R.id.btnRegistrar);
        progress = view.findViewById(R.id.progress);

        btnVerInicioIcon = view.findViewById(R.id.btnVerInicioIcon);
        btnJuegos = view.findViewById(R.id.btnJuegos);

        btnJuegos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_registroFragment_to_juegosFragment);
            }
        });

        btnVerInicioIcon.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_registroFragment_to_inicioFragment);
        });

        btnRegistrar.setOnClickListener(v -> registrarUsuario());
    }

    private void registrarUsuario() {

        String nombre = idNombre.getText().toString().trim();
        String email = idEmail.getText().toString().trim();
        String password = idPassword.getText().toString().trim();

        if (TextUtils.isEmpty(nombre)) {
            idNombre.setError("Ingresa tu nombre");
            return;
        }

        if (TextUtils.isEmpty(email)) {
            idEmail.setError("Ingresa tu email");
            return;
        }

        if (TextUtils.isEmpty(password)) {
            idPassword.setError("Ingresa una contraseña");
            return;
        }

        progress.setVisibility(View.VISIBLE);
        btnRegistrar.setEnabled(false);

        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);
        Call<Void> call = api.registrarUsuario(nombre, email, password);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {

                progress.setVisibility(View.GONE);
                btnRegistrar.setEnabled(true);

                if (response.isSuccessful()) {
                    Toast.makeText(getContext(), "Registro exitoso", Toast.LENGTH_LONG).show();

                    SharedPreferences sp = requireActivity()
                            .getSharedPreferences("Usuario", MODE_PRIVATE);

                    SharedPreferences.Editor edit = sp.edit();
                    edit.putString("nombre", nombre);
                    edit.apply();

                    Navigation.findNavController(requireView())
                            .navigate(R.id.action_registroFragment_to_loginFragment);

                } else if (response.code() == 400) {
                    Toast.makeText(getContext(), "El email ya está registrado", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(getContext(), "Error en el registro", Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                progress.setVisibility(View.GONE);
                btnRegistrar.setEnabled(true);
                Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
