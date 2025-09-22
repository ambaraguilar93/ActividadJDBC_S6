/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.CarteleraDAO;
import java.util.List;
import model.Cartelera;

/**
 *
 * @author ambar
 */
public class CarteleraController {
    
    private final CarteleraDAO dao = new CarteleraDAO();
    
    public List<Cartelera> listar(){
        return dao.listar();
    }
    
//    public String crear(String titulo, String director, Integer anio, Integer duracion, String genero){
//        String v = validar(titulo, director, anio, duracion, genero);
//        if (v != null) {
//            return v;
//        }
//        
//        return dao.crear(new Cartelera(titulo, director, anio, duracion, genero))
//                ? "Registro creado."
//                : "No se pudo crear el registro.";
//    }
    
    public boolean crear(Cartelera cartelera){
        return dao.crear(cartelera);
    }
    
    public boolean actualizar(Integer id, String titulo, String director, Integer anio, Integer duracion, String genero) {
        // Verifica que se haya seleccionado un contacto (ID no nulo)
        if (id == null) return false;

        // Valida los datos nuevos
        String v = validar(titulo, director, anio, duracion, genero);
        if (v != null) return false;

        // Intenta actualizar el contacto con todos los datos (incluyendo el ID)
        return dao.actualizar(new Cartelera(id, titulo, director, anio, duracion, genero));
    }
    
    public boolean eliminar(Integer id) {
        // Verifica que se haya seleccionado un contacto
        if (id == null) return false;

        // Intenta eliminar el contacto
        return dao.eliminar(id);
    }
    
    public List<Cartelera> buscarPorTitulo(String patron) {
        if (patron == null) patron = "";
        
        return patron.isBlank() ? dao.listar() : dao.buscarPorTitulo(patron);
    }

    
    private String validar(String titulo, String director, Integer anio, Integer duracion, String genero){
        if (titulo == null || titulo.isBlank()) {
            return "El campo titulo es obligatorio.";
        }
        if (director == null || director.isBlank()) {
            return "El campo director es obligatorio.";
        }
        if (anio <= 0) {
            return "El campo anio no puede ser menor o igual a cero.";
        }
        if (duracion <= 0) {
            return "El campo duracion no puede ser menor o igual a cero.";
        }
        if (genero == null || genero.isBlank()) {
            return "El campo genero es obligatorio.";
        }
        
        return null;
    }
    
}
