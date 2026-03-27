package com.pelicula.pelicula.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pelicula.pelicula.service.peliculaService;

@RestController
@RequestMapping("/peliculas")
public class peliculaController {

    private final peliculaService service;

    public peliculaController(peliculaService service){
        this.service = service;
    }

    @GetMapping("/Listar")
    public List<String> listar(){
        return service.listar();
    }

    @PostMapping("/agregar")
    public String agregar(@RequestBody java.util.Map<String, String> body){
        String nombre = body.get("nombre");
        service.agregar(nombre);
        return "Pelicula Agregada correctamente";
    }

    @DeleteMapping("/eliminar/{nombre}")
    public String eliminar(@PathVariable String nombre){
        service.eliminar(nombre);
        return "Se elimino la Pelicula";
    }

    @PutMapping("/modificar")
    public String modificar(@RequestBody Map<String, String> body){
        String antiguo = body.get("antiguo");
        String nuevo = body.get("nuevo");

        service.modificar(antiguo, nuevo);
        return "Pelicula Modificada correctamente";
    }

    @GetMapping("/buscar/{nombre}")
    public String buscar(@PathVariable String nombre){
        return ("Pelicula Encontrada: \n",service.buscar(nombre)); 
    }

}
