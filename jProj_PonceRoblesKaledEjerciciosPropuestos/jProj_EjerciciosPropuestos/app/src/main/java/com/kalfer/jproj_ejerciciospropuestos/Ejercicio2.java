package com.kalfer.jproj_ejerciciospropuestos;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Ejercicio2 extends AppCompatActivity {
    private ArrayList<EditText> listaNotas;
    private Button btnCalcular;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ejercicio2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        listaNotas = new ArrayList<>();
        listaNotas.add(findViewById(R.id.nota1));
        listaNotas.add(findViewById(R.id.nota2));
        listaNotas.add(findViewById(R.id.nota3));
        listaNotas.add(findViewById(R.id.nota4));
        listaNotas.add(findViewById(R.id.nota5));
        listaNotas.add(findViewById(R.id.nota6));
        listaNotas.add(findViewById(R.id.nota7));
        listaNotas.add(findViewById(R.id.nota8));
        listaNotas.add(findViewById(R.id.nota9));
        listaNotas.add(findViewById(R.id.nota10));

        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                calcularPromedioGeometrico();
            }
        });

    }
    private void calcularPromedioGeometrico() {
        ArrayList<Double> notas = new ArrayList<>();
        try {
            for (EditText editText : listaNotas) {
                double nota = Double.parseDouble(editText.getText().toString());
                notas.add(nota);
            }

            if (notas.size() != 10) {
                Toast.makeText(Ejercicio2.this, "Por favor, ingrese todas las 10 notas.", Toast.LENGTH_SHORT).show();
                return;
            }

            double producto = 1.0;
            for (double nota : notas) {
                producto *= nota;
            }

            double promedioGeometrico = Math.pow(producto, 1.0 / notas.size());
            tvResultado.setText(String.format("Promedio Geométrico: %.2f", promedioGeometrico));

        } catch (NumberFormatException e) {
            Toast.makeText(Ejercicio2.this, "Por favor, ingrese valores numéricos válidos.", Toast.LENGTH_SHORT).show();
        }
    }
    public void regresar2(View v){
        finish();
    }
}