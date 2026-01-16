package com.kalfer.jproj_sqlliteguia;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class Repositorio {
    private SQLiteHelper dbHelper;

    // Constructor que inicializa el dbHelper con el contexto
    public Repositorio(Context context) {
        /* Inicializa el dbHelper para gestionar la base de datos */
        /* Inyección de Dependencias mediante el Constructor 
         * Recibe context a través de su constructor
        */
        dbHelper = new SQLiteHelper(context, "cursosDB", null, 1);
    }

    // Método para insertar un curso en la base de datos
    public void insertarCurso(Cursos curso) {
        // Obtiene una instancia de la base de datos en modo escritura
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        // Crea un objeto ContentValues para almacenar los valores del curso
        ContentValues values = new ContentValues();
        // Agrega el código del curso al ContentValues
        values.put("codigo", curso.getCodigo());
        // Agrega el nombre del curso al ContentValues
        values.put("nombre", curso.getNombre());
        // Agrega la nota del curso al ContentValues
        values.put("nota", curso.getNota());

        // Inserta el curso en la tabla 'cursos'
        db.insert("cursos", null, values);
        // Cierra la base de datos para liberar recursos
        db.close();
    }

    // Método para actualizar un curso en la base de datos
    public void actualizarCurso(Cursos curso) {
        // Obtiene una instancia de la base de datos en modo escritura
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        // Crea un objeto ContentValues para almacenar los valores actualizados del curso
        ContentValues values = new ContentValues();
        // Agrega el nombre actualizado del curso al ContentValues
        values.put("nombre", curso.getNombre());
        // Agrega la nota actualizada del curso al ContentValues
        values.put("nota", curso.getNota());

        // Actualiza el curso en la tabla 'cursos' donde el código coincida
        db.update("cursos", values, "codigo = ?", new String[]{curso.getCodigo()});
        // Cierra la base de datos para liberar recursos
        db.close();
    }

    // Método para eliminar un curso de la base de datos
    public void eliminarCurso(String codigo) {
        // Obtiene una instancia de la base de datos en modo escritura
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        // Elimina el curso de la tabla 'cursos' donde el código coincida
        db.delete("cursos", "codigo = ?", new String[]{codigo});
        // Cierra la base de datos para liberar recursos
        db.close();
    }

    // Método para buscar un curso por código
    public Cursos buscarPorCodigo(String codigo) {
        // Obtiene una instancia de la base de datos en modo lectura
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        // Realiza una consulta para buscar el curso por código
        Cursor cursor = db.rawQuery("SELECT * FROM cursos WHERE codigo = ?", new String[]{codigo});

        // Verifica si se encontró el curso
        if (cursor.moveToFirst()) {
            // Obtiene los valores del cursor
            String nombreCurso = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
            String nota = cursor.getString(cursor.getColumnIndexOrThrow("nota"));
            // Crea un nuevo objeto y se devuelve el objeto Curso usando los setters
            /*Uso del Constructor Vacio*/
            Cursos curso = new Cursos();
            curso.setCodigo(codigo);
            curso.setNombre(nombreCurso);
            curso.setNota(nota);
            cursor.close();
            db.close();
            return curso;
        } else {
            // Cierra el cursor para liberar recursos
            cursor.close();
            // Cierra la base de datos para liberar recursos
            db.close();
            // Devuelve null si no se encontró el curso
            return null;
        }
    }

    // Método para buscar un curso por nombre
    public Cursos buscarPorNombre(String nombre) {
        // Obtiene una instancia de la base de datos en modo lectura
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        // Realiza una consulta para buscar el curso por nombre
        Cursor cursor = db.rawQuery("SELECT * FROM cursos WHERE nombre = ?", new String[]{nombre});

        // Verifica si se encontró el curso
        if (cursor.moveToFirst()) {
            // Obtiene los valores del cursor
            String codigo = cursor.getString(cursor.getColumnIndexOrThrow("codigo"));
            String nota = cursor.getString(cursor.getColumnIndexOrThrow("nota"));
            // Crea un nuevo objeto y se devuelve el objeto Curso usando los setters
            /*Uso del Constructor Vacio*/
            Cursos curso = new Cursos();
            curso.setCodigo(codigo);
            curso.setNombre(nombre);
            curso.setNota(nota);
            cursor.close();
            db.close();
            return curso;
        } else {
            // Cierra el cursor para liberar recursos
            cursor.close();
            // Cierra la base de datos para liberar recursos
            db.close();
            // Devuelve null si no se encontró el curso
            return null;
        }
    }
}
