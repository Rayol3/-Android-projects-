package com.kalfer.jproj_ejerciciospropuestos;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio1 extends AppCompatActivity {
    private List<Alumno> listaAlumnos;
    private ListView listViewAlumnos;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ejercicio1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        listViewAlumnos = findViewById(R.id.listViewAlumnos);
        listaAlumnos = new ArrayList<>();

        listaAlumnos.add(new Alumno("001", "Juan Pérez", 18, 17, 16));
        listaAlumnos.add(new Alumno("002", "Ana Gómez", 15, 14,17));
        listaAlumnos.add(new Alumno("003", "Carlos Ruiz", 19, 11, 16));
        listaAlumnos.add(new Alumno("004", "Pedro López", 14, 17, 20));
        listaAlumnos.add(new Alumno("005", "Brian Ortega", 17, 16,14));
        listaAlumnos.add(new Alumno("006", "Armando Casas", 14, 15, 18));
        listaAlumnos.add(new Alumno("007", "Laura Sánchez", 20, 19, 18));
        listaAlumnos.add(new Alumno("008", "Marta Fernández", 18, 18, 19));
        listaAlumnos.add(new Alumno("009", "Luis García", 16, 17, 15));
        listaAlumnos.add(new Alumno("010", "Sofía Torres", 14, 14, 13));
        listaAlumnos.add(new Alumno("011", "Miguel Ramírez", 13, 12, 15));
        listaAlumnos.add(new Alumno("012", "Rosa Navarro", 15, 16, 17));

        List<String> datosAlumnos = new ArrayList<>();
        for (Alumno alumno : listaAlumnos) {
            datosAlumnos.add(alumno.getCodigo() + " - " + alumno.getNombre());
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, datosAlumnos);
        listViewAlumnos.setAdapter(adapter);

        listViewAlumnos.setOnItemClickListener(new AdapterView.OnItemClickListener(){
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Alumno seleccionado = listaAlumnos.get(position);
                double promedio = seleccionado.calcularPromedio();
                String mensaje = "Código: " + seleccionado.getCodigo() + ", Promedio: " + promedio;
                Toast.makeText(Ejercicio1.this, mensaje, Toast.LENGTH_LONG).show();
            }
        });
    }
    public void regresar(View v){
        finish();
    }
}