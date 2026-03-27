package com.pelicula.pelicula.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pelicula.pelicula.repository.peliculaRepository;

@Service
public class peliculaService {

    private final peliculaRepository repository;

    public peliculaService(peliculaRepository repository){
        this.repository = repository;
    }

    public List<String> listar(){
        return repository.obtenerPelicula();
    }

    public void agregar(String nombre){
        repository.agregarPelicula(nombre);
    }

    public void eliminar(String nombre){
        repository.eliminarPelicula(nombre);
    }

    public void modificar(String antiguo, String nuevo){
        repository.modificarPelicula(antiguo, nuevo);
    }

    public String buscar(String nombre){
        return repository.buscarPelicula(nombre);
    }

}
