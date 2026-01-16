package com.kalfer.jproj_login;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText etUsuario, etContra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etUsuario = findViewById(R.id.editTextUsuario);
        etContra = findViewById(R.id.editTextPassword);
    }
    public void login(View v){
        String usuario = etUsuario.getText().toString();
        String contra = etContra.getText().toString();

        if (TextUtils.isEmpty(usuario) || TextUtils.isEmpty(contra)) {
            Toast.makeText(MainActivity.this, "Ingrese usuario y contraseña", Toast.LENGTH_SHORT).show();
            return;
        }

        if (contra.equals("tuxito123")) {
            Intent intent = new Intent(MainActivity.this, welcome.class);
            intent.putExtra("usuario", usuario);
            etUsuario.setText("");
            etContra.setText("");
            startActivity(intent);
        } else {
            Toast.makeText(MainActivity.this, "Contraseña incorrecta", Toast.LENGTH_SHORT).show();
        }
    }
}