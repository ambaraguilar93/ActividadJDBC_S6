/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jdbc_s6;

import dao.DBConnection;
import java.sql.SQLException;
import view.FormularioAgregar;
import view.MainFrame;


/**
 *
 * @author ambar
 */
public class JDBC_s6 {

    public static void main(String[] args) throws SQLException {
        
        DBConnection dbc = new DBConnection();
        dbc.getConnection();
        
        
      javax.swing.SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));     
    }
    
}
