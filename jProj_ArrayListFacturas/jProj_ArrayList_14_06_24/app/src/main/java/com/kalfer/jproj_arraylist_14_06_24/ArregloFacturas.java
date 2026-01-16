package com.kalfer.jproj_arraylist_14_06_24;

import java.util.ArrayList;

public class ArregloFacturas {
    private ArrayList<Factura> fact;
    private int idice;

    public ArregloFacturas() {
        fact = new ArrayList<Factura>();
    }

    public int getTamano(){
        return fact.size();
    }

    public void agregar(Factura f){
        fact.add(f);
    }

    public Factura obtener(int pos){
        return fact.get(pos);
    }

    public Factura buscar(int num){
        for(Factura f:fact)
            if(f.getnFactura() == num)
                return f;
        return null;
    }

    public void eliminar(Factura x){
        fact.remove(x);
    }

}
