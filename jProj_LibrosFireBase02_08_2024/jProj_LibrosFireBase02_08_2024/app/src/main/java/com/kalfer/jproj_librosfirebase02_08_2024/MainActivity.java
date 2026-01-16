package com.kalfer.jproj_librosfirebase02_08_2024;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {
    private EditText etCod, etTitulo, etAutor, etEditorial, etPublic;
    private Spinner spAsig;
    DatabaseReference DbLibro;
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
        etCod = findViewById(R.id.editTextCodigo);
        etTitulo = findViewById(R.id.editTextTitulo);
        etAutor = findViewById(R.id.editTextAutor);
        etEditorial = findViewById(R.id.editTextEditorial);
        etPublic = findViewById(R.id.editTextPublicacion);
        spAsig = findViewById(R.id.spinnerAsig);
        FirebaseDatabase db = FirebaseDatabase.getInstance();
        DbLibro = db.getReference("Libro");
    }
    public void agregar(View v){
        String cod = etCod.getText().toString().trim();
        String titulo = etTitulo.getText().toString().trim();
        String autor = etAutor.getText().toString().trim();
        String editorial = etEditorial.getText().toString().trim();
        String publi = etPublic.getText().toString().trim();
        String asig = spAsig.getSelectedItem().toString();

        if(!TextUtils.isEmpty(cod) && !TextUtils.isEmpty(titulo) && !TextUtils.isEmpty(autor)
            && !TextUtils.isEmpty(editorial) && !TextUtils.isEmpty(publi)){
            libro Libro = new libro(cod, titulo, autor, editorial, publi, asig);
            DbLibro.child(cod).setValue(Libro);
            etCod.setText("");
            etTitulo.setText("");
            etAutor.setText("");
            etPublic.setText("");
            etEditorial.setText("");

            Toast.makeText(this, "Libro Agregado", Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(this, "Ingrese todos los datos solicitados", Toast.LENGTH_SHORT).show();
        }
    }
    public void modificar(View v){
        String cod = etCod.getText().toString().trim();
        String titulo = etTitulo.getText().toString().trim();
        String autor = etAutor.getText().toString().trim();
        String editorial = etEditorial.getText().toString().trim();
        String publi = etPublic.getText().toString().trim();
        String asig = spAsig.getSelectedItem().toString();

        if(!TextUtils.isEmpty(cod) && !TextUtils.isEmpty(titulo) && !TextUtils.isEmpty(autor)
                && !TextUtils.isEmpty(editorial) && !TextUtils.isEmpty(publi)) {

            actualizarLibro(cod, titulo, autor, editorial, publi, asig);
        }
    }
    private boolean actualizarLibro(String cod, String titulo, String autor, String editorial, String publi, String asig){
        DatabaseReference dbR = FirebaseDatabase.getInstance().getReference("Libro").child(cod);
        libro Libro = new libro(cod, titulo, autor, editorial, publi, asig);
        dbR.setValue(Libro);
        Toast.makeText(this, "Libro actualizado!", Toast.LENGTH_SHORT).show();
        return true;
    }
    public void eliminar(View v){
        String cod = etCod.getText().toString().trim();
        if(!TextUtils.isEmpty(cod)){
            eliminarLibro(cod);
        }
    }
    private boolean eliminarLibro(String cod){
        DatabaseReference dbR = FirebaseDatabase.getInstance().getReference("Libro").child(cod);
        dbR.removeValue();
        Toast.makeText(this, "Libro eliminado", Toast.LENGTH_SHORT).show();
        return true;
    }

}