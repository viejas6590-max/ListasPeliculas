package com.pelicula.pelicula.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class peliculaRepository {

    private List<String> peliculas = new ArrayList<>();

    public peliculaRepository(){
        peliculas.add("Moana");
        peliculas.add("MadMax");
        peliculas.add("One Piece: FILM RED");
        peliculas.add("La Momia");
    }

    public List<String> obtenerPelicula(){
        return peliculas;
    }

    //Post
    public void agregarPelicula(String nombre){
        peliculas.add(nombre);
    }

    //Delete
    public void eliminarPelicula(String nombre){
        peliculas.remove(nombre);
    }

    //Put
    public void modificarPelicula(String antiguo, String nuevo){
        int index = peliculas.indexOf(antiguo);
        if (index != -1){
            peliculas.set(index, nuevo);
        }
    }

    //Get
    public String buscarPelicula(String nombre){
        if (peliculas.contains(nombre)){
            return nombre;
        }
        return "Pelicula no Encontrada";
    }
}
