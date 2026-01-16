package com.kalfer.jproj_sqlliteguia;

public class Cursos {
    public String codigo;
    public String nombre;
    public String nota;

    /* Constructor con parámetros */
    // Este constructor se utiliza para crear una instancia de Cursos con todos sus atributos inicializados.
    // Es útil cuando ya se tiene toda la información necesaria en el momento de la creación del objeto.
    public Cursos(String codigo, String nombre, String nota) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.nota = nota;
    }

    /* Constructor vacío sin parámetros */
    // Este constructor proporciona flexibilidad para crear una instancia de Cursos sin inicializar los atributos inmediatamente.
    // En este caso, los métodos setter serán necesarios para establecer los valores de los atributos después de la creación del objeto.
    public Cursos() {
    }

    /* Getters y Setters */
    // Los métodos getter y setter permiten acceder y modificar los atributos de la clase después de su creación.
    // Los métodos setters son necesarios para utilizar el constructor vacío y para manipular los atributos de la instancia en cualquier momento.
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

    public String getNota() {
        return nota;
    }

    public void setNota(String nota) {
        this.nota = nota;
    }
}
