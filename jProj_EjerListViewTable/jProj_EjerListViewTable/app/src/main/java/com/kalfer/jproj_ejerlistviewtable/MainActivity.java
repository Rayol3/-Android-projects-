package com.kalfer.jproj_ejerlistviewtable;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private EditText etNumero;
    private TextView textViewSuma;
    private ListView listView;
    private ArrayList<String> elementos;
    private ArrayAdapter<String> adaptador;
    @SuppressLint("MissingInflatedId")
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
        textViewSuma = findViewById(R.id.textViewSuma);
        listView = findViewById(R.id.listView);
        etNumero = findViewById(R.id.editTextNumero);

        elementos = new ArrayList<>();
        adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, elementos);
        listView.setAdapter(adaptador);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            //String item = elementos.get(position);
            elementos.remove(position);
            adaptador.notifyDataSetChanged();
            actualizarSuma();
        });

    }
    public void mostrar(View v){
        String numeroStr = etNumero.getText().toString();
        if (!numeroStr.isEmpty()) {
            elementos.add(numeroStr);
            adaptador.notifyDataSetChanged();
            etNumero.setText("");
            actualizarSuma();
        } else {
            Toast.makeText(this, "Por favor ingrese un Numero", Toast.LENGTH_SHORT).show();
        }
    }
    private void actualizarSuma() {
        int suma = 0;
        for (String elemento : elementos) {
            suma += Integer.parseInt(elemento);
        }
        textViewSuma.setText("Suma: " + suma);
    }
}