package com.kalfer.jproj_arraylist_14_06_24;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText etNroFact, etFecha, etVendedor, etMonto;
    ArregloFacturas f = new ArregloFacturas();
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
        etNroFact = (EditText) findViewById(R.id.editTxt_NFact);
        etFecha = (EditText) findViewById(R.id.editTxt_Fecha);
        etVendedor = (EditText) findViewById(R.id.editTxt_Vendedor);
        etMonto = (EditText) findViewById(R.id.editTxt_Monto);
    }
    public int getNumFactu(){
        return Integer.parseInt(etNroFact.getText().toString());
    }
    public String getFecha(){
        return etFecha.getText().toString();
    }
    public String getVendedor(){
        return etVendedor.getText().toString();
    }
    public double getMonto(){
        return Double.parseDouble(etMonto.getText().toString());
    }

    private void limpiarCajas(){
        etNroFact.setText("");
        etFecha.setText("");
        etVendedor.setText("");
        etMonto.setText("");
    }
    public void Agregar(View v){
        try {
            Factura fact = new Factura(getNumFactu(),getFecha(), getVendedor(), getMonto());
            f.agregar(fact);
            limpiarCajas();
            Toast.makeText(this, "Factura ingresada correctamente", Toast.LENGTH_LONG).show();
        }catch (Exception e){
            Toast.makeText(this,"Error de ingreso de datos", Toast.LENGTH_LONG).show();
        }
    }
    public void Buscar(View v){
        try{
            int nroFact = getNumFactu();
            Factura fact = f.buscar(nroFact);
            if(fact != null){
                etFecha.setText(fact.getFecha());
                etVendedor.setText(fact.getVendedor());
                etMonto.setText(String.valueOf(fact.getMonto()));
            }else{
                Toast.makeText(this,"Factura no encontrada", Toast.LENGTH_LONG).show();
            }
        }catch (Exception e){
            Toast.makeText(this,"Error de ingreso de datos", Toast.LENGTH_LONG).show();
        }
    }
    public void Eliminar(View v){
        try{
            int nroFact = getNumFactu();
            Factura fact = f.buscar(nroFact);
            if(fact != null){
                f.eliminar(fact);
                Toast.makeText(this, "Factura eliminada", Toast.LENGTH_LONG).show();
                limpiarCajas();
            }else{
                Toast.makeText(this,"No existe el numero de factura ingresada", Toast.LENGTH_LONG).show();
            }
        }catch (Exception e){
            Toast.makeText(this,"No existe el numero de factura ingresada", Toast.LENGTH_LONG).show();
        }
    }

    public void Modificar(View v) {
        try {
            int nroFact = getNumFactu();
            Factura fact = f.buscar(nroFact);
            if(fact != null) {
                fact.setFecha(getFecha());
                fact.setVendedor(getVendedor());
                fact.setMonto(getMonto());
                Toast.makeText(this, "Factura modificada correctamente", Toast.LENGTH_LONG).show();
                limpiarCajas();
            } else {
                Toast.makeText(this, "No existe el número de factura ingresado", Toast.LENGTH_LONG).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error de ingreso de datos", Toast.LENGTH_LONG).show();
        }
    }
}