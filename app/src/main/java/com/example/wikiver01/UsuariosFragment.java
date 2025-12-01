package com.example.wikiver01;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.wikiver01.api.RetrofitCliente;
import com.example.wikiver01.api.WikiApiInterface;
import com.example.wikiver01.modelos.Juegos;
import com.example.wikiver01.modelos.Usuarios;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import org.w3c.dom.Text;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UsuariosFragment extends Fragment {

    private TextView tvTitle, tvRegister;

    private TextInputLayout tilEmail, tilPassword;

    private TextInputEditText idEmail, idPassword;
    private Button btnLogin;

    private ImageButton btnIniciarSesion, btnJuegos, btnVerInicioIcon;



    public UsuariosFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_usuarios, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        tilEmail = view.findViewById(R.id.tilEmail);
        tilPassword = view.findViewById(R.id.tilPassword);
        idEmail = view.findViewById(R.id.idEmail);
        idPassword = view.findViewById(R.id.idPassword);
        tvRegister = view.findViewById(R.id.tvRegister);

        btnVerInicioIcon = view.findViewById(R.id.btnVerInicioIcon);
        btnJuegos = view.findViewById(R.id.btnJuegos);

        btnLogin = view.findViewById(R.id.btnLogin);

        btnJuegos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_usuariosFragment_to_juegosFragment);
            }
        });

        btnVerInicioIcon.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_usuariosFragment_to_inicioFragment);
        });

        RequestQueue queue = Volley.newRequestQueue(getContext());

        tvRegister.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_usuariosFragment_to_registroFragment)
        );


        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                iniciarSesion();
                Navigation.findNavController(v).navigate(R.id.action_usuariosFragment_to_inicioFragment);
            }
        });

    }
    private void iniciarSesion() {
        String email = idEmail.getText().toString();
        String password = idPassword.getText().toString();

        WikiApiInterface api = RetrofitCliente.obtener().create(WikiApiInterface.class);
        Call<Usuarios> call = api.iniciarSesion(email, password);

        call.enqueue(new Callback<Usuarios>() {
            @Override
            public void onResponse(@NonNull Call<Usuarios> call, @NonNull Response<Usuarios> response) {
                if (response.isSuccessful()) {

                    handleLoginSuccess(response.body());
                } else {
                    String errorMessage = "Credenciales incorrectas. Verifique email y contraseña.";

                    if (response.code() == 401) {
                        errorMessage = "Email o contraseña incorrectos.";
                    } else if (response.code() >= 500) {
                        errorMessage = "Error interno del servidor.";
                    }

                    Toast.makeText(getContext(), errorMessage, Toast.LENGTH_LONG).show();
                    idPassword.setText("");
                }
            }

            @Override
            public void onFailure(@NonNull Call<Usuarios> call, @NonNull Throwable t) {
                Toast.makeText(getContext(), "Fallo de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("LOGIN_RETROFIT", "Fallo de red: ", t);
            }
        });
    }

    private void handleLoginSuccess(Usuarios usuario) {
        if (usuario != null) {
            SharedPreferences sp = getContext().getSharedPreferences("Usuario", MODE_PRIVATE);
            SharedPreferences.Editor editor = sp.edit();
            editor.putInt("idUsuario", usuario.getIdusuario());
            editor.putString("Correo", usuario.getEmail());
            editor.apply();
            String mensaje = sp.getAll().toString();
            Toast.makeText(getContext(), mensaje , Toast.LENGTH_LONG).show();

        } else {
            Toast.makeText(getContext(), "Login exitoso, pero datos de usuario no recibidos.", Toast.LENGTH_SHORT).show();
        }
    }
}
