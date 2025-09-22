/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.ArrayList; // Lista dinámica que puede crecer o disminuir
import java.util.List; 
import java.sql.*;
import model.Cartelera;

/**
 *
 * @author ambar
 */
public class CarteleraDAO {
    
    public boolean crear(Cartelera c){
        String sql = "INSERT INTO Cartelera (titulo, director, anio, duracion, genero) VALUES (?,?,?,?,?)";
        
        try (Connection conn = DBConnection.getConnection();          
             PreparedStatement ps = conn.prepareStatement(sql)){
            
            ps.setString(1, c.getTitulo());
            ps.setString(2, c.getDirector());
            ps.setInt(3, c.getAnio());
            ps.setInt(4, c.getDuracion());
            ps.setString(5, c.getGenero());
            
            return ps.executeUpdate() == 1;
        } catch (SQLException e){
            System.out.println("Error crear(): "+e.getMessage());
            return false;
        }
                
    }
    
    public boolean actualizar(Cartelera c) {
        // UPDATE modifica los datos de un registro existente, WHERE especifica cuál registro
        String sql = "UPDATE Cartelera SET titulo = ?, director = ?, anio = ?, duracion = ?, genero = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Establece los nuevos valores
            ps.setString(1, c.getTitulo());   
            ps.setString(2, c.getDirector()); 
            ps.setInt(3, c.getAnio());   
            ps.setInt(4, c.getDuracion());    
            ps.setString(5, c.getGenero()); 
            ps.setInt(6, c.getId()); 

            // Si se actualizó exactamente 1 fila, fue exitoso
            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.out.println("Error actualizar(): " + e.getMessage());
            return false;
        }
    }
    
    public boolean eliminar(int id){
        // DELETE elimina registros, WHERE especifica cuál eliminar
        String sql = "DELETE FROM Cartelera WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id); // Establece el ID del contacto a eliminar

            // Si se eliminó exactamente 1 fila, fue exitoso
            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.out.println("Error eliminar(): " + e.getMessage());
            return false;
        }
    }
    
    public List<Cartelera> listar(){
        List<Cartelera> registros = new ArrayList<>();
        
        String sql = "SELECT id, titulo, director, anio, duracion, genero FROM Cartelera ORDER BY id";
        
        try(Connection conn = DBConnection.getConnection();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)){
            while(rs.next()){
                registros.add(new Cartelera(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("director"),
                        rs.getInt("anio"),
                        rs.getInt("duracion"),
                        rs.getString("genero")
                ));
            }
        } catch(SQLException e){
            System.out.println("Error listar(): "+e.getMessage());
        }
        return registros;
    }
    
    public List<Cartelera> buscarPorTitulo(String patron) {
        List<Cartelera> out = new ArrayList<>();

        String sql = "SELECT id, titulo, director, anio, duracion, genero FROM Cartelera WHERE titulo LIKE ? ORDER BY id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + patron + "%"); 

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    out.add(new Cartelera(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("director"),
                        rs.getInt("anio"),
                        rs.getInt("duracion"),
                        rs.getString("genero")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error buscarPorTitulo(): " + e.getMessage());
        }
        return out;
    }
    
}
