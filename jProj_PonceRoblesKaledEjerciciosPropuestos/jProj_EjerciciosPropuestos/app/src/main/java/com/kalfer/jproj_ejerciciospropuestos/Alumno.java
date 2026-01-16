package com.kalfer.jproj_ejerciciospropuestos;

public class Alumno {
    private String codigo;
    private String nombre;
    private double notaParcial1;
    private double notaParcial2;
    private double notaPractica;

    public Alumno(String codigo, String nombre, double notaParcial1, double notaParcial2, double notaPractica) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notaParcial1 = notaParcial1;
        this.notaParcial2 = notaParcial2;
        this.notaPractica = notaPractica;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNotaParcial1() {
        return notaParcial1;
    }

    public void setNotaParcial1(double notaParcial1) {
        this.notaParcial1 = notaParcial1;
    }

    public double getNotaParcial2() {
        return notaParcial2;
    }

    public void setNotaParcial2(double notaParcial2) {
        this.notaParcial2 = notaParcial2;
    }

    public double getNotaPractica() {
        return notaPractica;
    }

    public void setNotaPractica(double notaPractica) {
        this.notaPractica = notaPractica;
    }

    public double calcularPromedio(){
        return (notaParcial1 * 2 + notaParcial2 * 2 + notaPractica)/5;
    }
}
