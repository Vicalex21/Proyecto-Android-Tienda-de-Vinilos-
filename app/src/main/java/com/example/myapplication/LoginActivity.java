package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private Usuario usuarioDemo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // El unico usuario de momento con credenciales
        usuarioDemo = new Usuario("admin", "1234");

        TextInputEditText etUsuario = findViewById(R.id.etUsuario);
        TextInputEditText etContrasena = findViewById(R.id.etContrasena);
        MaterialButton btnLogin = findViewById(R.id.btnIniciarSesion);
        TextView tvError = findViewById(R.id.tvError);

        btnLogin.setOnClickListener(v -> {
            String user = etUsuario.getText().toString().trim();
            String pass = etContrasena.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                tvError.setText("Completa todos los campos");
                tvError.setVisibility(TextView.VISIBLE);
                return;
            }

            if (usuarioDemo.validar(user, pass)) {
                tvError.setVisibility(TextView.GONE);
                Toast.makeText(this, "¡Bienvenido!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            } else {
                tvError.setText("Usuario o contraseña incorrectos");
                tvError.setVisibility(TextView.VISIBLE);
            }
        });
    }
}
