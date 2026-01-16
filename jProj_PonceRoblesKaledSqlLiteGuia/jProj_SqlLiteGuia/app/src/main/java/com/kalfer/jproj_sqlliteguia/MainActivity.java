package com.kalfer.jproj_sqlliteguia;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText etCod, etNombre, etNota; // Declaración de EditText para capturar código, nombre y nota
    private Repositorio cursoRepositorio; // Declaración del repositorio de cursos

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
        // Inicializar los EditTexts
        etCod = findViewById(R.id.editTextCod);
        etNombre = findViewById(R.id.editTextNombre);
        etNota = findViewById(R.id.editTextNota);

        // Inicializa el CursoRepositorio
        cursoRepositorio = new Repositorio(this);

    }
    // Método para crear un curso
    public void CrearCurso(View view) {
        // Obtiene los valores de los EditTexts
        String codigo = etCod.getText().toString();
        String nombre = etNombre.getText().toString();
        String nota = etNota.getText().toString();

        // Crea una nueva instancia de Cursos utilizando el constructor con parámetros
        Cursos curso = new Cursos(codigo, nombre, nota);

        // Inserta el curso en la base de datos a través del repositorio
        cursoRepositorio.insertarCurso(curso);

        // Se limpian los campos después de insertar/crear el Curso
        etCod.setText("");
        etNota.setText("");
        etNombre.setText("");

        Toast.makeText(this, "Curso creado exitosamente", Toast.LENGTH_SHORT).show();
    }

    // Método para buscar un curso por código
    public void BuscarCodigo(View view) {
        // Obtiene el código del EditText
        String codigo = etCod.getText().toString();

        // Busca el curso en la base de datos a través del repositorio
        Cursos curso = cursoRepositorio.buscarPorCodigo(codigo);

        // Si se encuentra el curso, actualiza los EditTexts con los datos del curso
        if (curso != null) {
            etNombre.setText(curso.getNombre());
            etNota.setText(curso.getNota());
        } else {
            Toast.makeText(this, "No se encontró el curso", Toast.LENGTH_SHORT).show();
        }
    }

    // Método para buscar un curso por nombre
    public void BuscarNombre(View view) {
        // Obtiene el nombre del EditText
        String nombre = etNombre.getText().toString();

        // Busca el curso en la base de datos a través del repositorio
        Cursos curso = cursoRepositorio.buscarPorNombre(nombre);

        // Si se encuentra el curso, actualiza los EditTexts con los datos del curso
        if (curso != null) {
            etCod.setText(curso.getCodigo());
            etNota.setText(curso.getNota());
        } else {
            // Muestra un mensaje si no se encuentra el curso
            Toast.makeText(this, "No se encontró el curso", Toast.LENGTH_SHORT).show();
        }
    }

    // Método para modificar un curso
    public void Modificar(View view) {
        // Obtiene los valores de los EditTexts
        String codigo = etCod.getText().toString();
        String nombre = etNombre.getText().toString();
        String nota = etNota.getText().toString();

        // Crea una nueva instancia de Cursos utilizando el constructor con parámetros
        Cursos curso = new Cursos(codigo, nombre, nota);

        // Llama al método actualizarCurso del repositorio para actualizar el curso en la base de datos
        cursoRepositorio.actualizarCurso(curso);

        Toast.makeText(this, "Curso modificado exitosamente", Toast.LENGTH_SHORT).show();
    }

    // Método para eliminar un curso
    public void Eliminar(View view) {
        // Obtiene el código del EditText
        String codigo = etCod.getText().toString();

        // Elimina el curso de la base de datos a través del repositorio
        cursoRepositorio.eliminarCurso(codigo);

        // Muestra un mensaje de éxito y limpia los EditTexts
        Toast.makeText(this, "Curso eliminado exitosamente", Toast.LENGTH_SHORT).show();
        etCod.setText("");
        etNota.setText("");
        etNombre.setText("");
    }
}