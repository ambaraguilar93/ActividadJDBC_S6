/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.CarteleraController;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import model.Cartelera;

/**
 *
 * @author ambar
 */
public class MainFrame extends javax.swing.JFrame {
    
    private CarteleraController controller;
    private DefaultTableModel dtm;

    /**
     * Creates new form MainFrame
     */
    public MainFrame() {
        initComponents();
        
        controller = new CarteleraController();
        
        dtm = new DefaultTableModel(
                new Object[]{"ID", "Titulo", "Director", "Anio", "Duracion", "Genero"}, 0) {
            
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        ;

        };
        
        tabla.setModel(dtm);
        
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        tabla.getSelectionModel().addListSelectionListener( e -> {
            int r = tabla.getSelectedRow();
            if (r >= 0) {
                Integer id = (Integer) dtm.getValueAt(r, 0);
                String titulo = (String) dtm.getValueAt(r, 1);
                String director = (String) dtm.getValueAt(r, 2);
                Integer anio = (Integer) dtm.getValueAt(r, 3);
                Integer duracion = (Integer) dtm.getValueAt(r, 4);
                String genero = (String) dtm.getValueAt(r, 5);      
                cargarFormulario(id, titulo, director, anio, duracion, genero);
            }
        });
        
        refrescarTabla();
    }
    
    private void cargarFormulario(Integer id, String titulo, String director, Integer anio, Integer duracion, String genero){
        txtID.setText(id != null ? id.toString() : "");
        txtTitulo.setText(titulo != null ? titulo : "");
        txtDirector.setText(director != null ? director : "");
        txtDirector.setText(director != null ? director : "");
        txtAnio.setText(anio != null ? anio.toString() : "");
        txtDuracion.setText(duracion != null ? duracion.toString() : "");
        
        //String selectedGenero = (String)cbxGenero.getSelectedItem();
        if (genero != null && !genero.isEmpty()) {
            cbxGenero.setSelectedItem(genero);
            System.out.println(genero);
        } else {
            genero = "";
        }
        
    }
    
    private void refrescarTabla() {
        try {
            List<Cartelera> datos = controller.listar();

            dtm.setRowCount(0); 
            if (datos != null) {
                for (Cartelera cartelera : datos) {
                    dtm.addRow(new Object[]{cartelera.getId(), cartelera.getTitulo(), cartelera.getDirector(), cartelera.getAnio(),
                        cartelera.getDuracion(), cartelera.getGenero()  
                    });
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al listar: " + e.getMessage());
        }
    }
    
    private void limpiarFormulario() {
        txtID.setText("");
        txtTitulo.setText("");
        txtDirector.setText("");
        txtAnio.setText("");
        txtDuracion.setText("");
        cbxGenero.setSelectedIndex(0);

        tabla.clearSelection();
    }
    
    private boolean validarFormulario() {
        if (txtTitulo.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "El campo titulo es obligatorio.");
            txtTitulo.requestFocus();
            return false;
        } else if (txtDirector.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "El campo director es obligatorio");
            txtDirector.requestFocus();
            return false;
        }else if (txtAnio.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "El campo anio es obligatorio");
            txtAnio.requestFocus();
            return false;
        }else if (txtDuracion.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "El campo duracion es obligatorio");
            txtDuracion.requestFocus();
            return false;
        }else if((String)cbxGenero.getSelectedItem() == "Seleccione una opcion") {
            JOptionPane.showMessageDialog(this, "El campo genero es incorrecto");
            cbxGenero.requestFocus();
            return false;
        }
        return true;
    }
    
    private void aplicarBusqueda() {
        String q = txtBuscar.getText().trim();
        List<Cartelera> datos = q.isBlank() ? controller.listar() : controller.buscarPorTitulo(q);
        dtm.setRowCount(0); 
        if (datos != null) {
            for (Cartelera cartelera : datos) {
                dtm.addRow(new Object[]{cartelera.getId(), cartelera.getTitulo(), cartelera.getDirector(), cartelera.getAnio(),
                        cartelera.getDuracion(), cartelera.getGenero()});
            }
        }                        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jToolBar2 = new javax.swing.JToolBar();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnRefrescar = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JToolBar.Separator();
        btnBuscar = new javax.swing.JButton();
        txtBuscar = new javax.swing.JTextField();
        btnLimpiar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtDirector = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtAnio = new javax.swing.JTextField();
        txtDuracion = new javax.swing.JTextField();
        cbxGenero = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Formulario Cartelera");

        jPanel2.setLayout(new java.awt.BorderLayout());

        jToolBar2.setRollover(true);

        btnNuevo.setText("Nuevo");
        btnNuevo.setFocusable(false);
        btnNuevo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNuevo.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });
        jToolBar2.add(btnNuevo);

        btnGuardar.setText("Guardar");
        btnGuardar.setFocusable(false);
        btnGuardar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnGuardar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        jToolBar2.add(btnGuardar);

        btnActualizar.setText("Actualizar");
        btnActualizar.setFocusable(false);
        btnActualizar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnActualizar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        jToolBar2.add(btnActualizar);

        btnEliminar.setText("Eliminar");
        btnEliminar.setFocusable(false);
        btnEliminar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEliminar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        jToolBar2.add(btnEliminar);

        btnRefrescar.setText("Refrescar");
        btnRefrescar.setFocusable(false);
        btnRefrescar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnRefrescar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnRefrescar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefrescarActionPerformed(evt);
            }
        });
        jToolBar2.add(btnRefrescar);
        jToolBar2.add(jSeparator2);

        btnBuscar.setText("Buscar");
        btnBuscar.setFocusable(false);
        btnBuscar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnBuscar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jToolBar2.add(btnBuscar);
        jToolBar2.add(txtBuscar);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.setFocusable(false);
        btnLimpiar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnLimpiar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        jToolBar2.add(btnLimpiar);

        jPanel2.add(jToolBar2, java.awt.BorderLayout.PAGE_START);

        jLabel1.setText("ID:");

        txtID.setEditable(false);

        jLabel2.setText("TITULO:");

        jLabel3.setText("DIRECTOR:");

        jLabel4.setText("ANIO:");

        jLabel5.setText("DURACION:");

        jLabel6.setText("GENERO:");

        txtAnio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAnioActionPerformed(evt);
            }
        });

        cbxGenero.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione una opcion", "Comedia", "Drama", "Accion", "Terror", "Romance", "Suspenso" }));
        cbxGenero.setName(""); // NOI18N
        cbxGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxGeneroActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                        .addComponent(txtDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtAnio, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtDirector, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cbxGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(24, 24, 24))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(125, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(42, 42, 42)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(38, 38, 38)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDirector, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(35, 35, 35)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtAnio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(cbxGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(104, 104, 104))
        );

        jPanel2.add(jPanel1, java.awt.BorderLayout.LINE_START);

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tabla);

        jPanel2.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void txtAnioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAnioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAnioActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (validarFormulario()) {
            Cartelera cartelera = new Cartelera();
            
            cartelera.setTitulo(txtTitulo.getText().trim());
            cartelera.setDirector(txtDirector.getText().trim());
            String anioTexto = txtAnio.getText().trim();
            try {
                Integer anio = Integer.parseInt(anioTexto);
                cartelera.setAnio(anio);
            } catch (NumberFormatException e) {
                System.err.println("Campo anio inválido: " + anioTexto);
            }
            String duracionTexto = txtDuracion.getText().trim();
            try {
                Integer duracion = Integer.parseInt(duracionTexto);
                cartelera.setDuracion(duracion);
            } catch (NumberFormatException e) {
                System.err.println("Campo duracion inválido: " + duracionTexto);
            }

            String selectedGenero = (String)cbxGenero.getSelectedItem();
            cartelera.setGenero(selectedGenero);
            System.out.println("Inicio prueba");
            System.out.println(selectedGenero);
            System.out.println("Fin prueba");
            
            try {
                controller.crear(cartelera);
                JOptionPane.showMessageDialog(this, "Contacto creado");
                refrescarTabla();
                limpiarFormulario();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al guardar");
            }
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        refrescarTabla();
    }//GEN-LAST:event_btnRefrescarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtBuscar.setText("");
        limpiarFormulario();
        refrescarTabla();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void cbxGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxGeneroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxGeneroActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        if (txtID.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Selecciona un contacto de la tabla");
        } else {
            if (validarFormulario()) {
                Cartelera cartelera = new Cartelera();

                cartelera.setId(Integer.valueOf(txtID.getText().trim()));
                cartelera.setTitulo(txtTitulo.getText().trim());
                cartelera.setDirector(txtDirector.getText().trim());
                String anioTexto = txtAnio.getText().trim();
                try {
                    Integer anio = Integer.parseInt(anioTexto);
                    cartelera.setAnio(anio);
                } catch (NumberFormatException e) {
                    System.err.println("Campo anio inválido: " + anioTexto);
                }
                String duracionTexto = txtDuracion.getText().trim();
                try {
                    Integer duracion = Integer.parseInt(duracionTexto);
                    cartelera.setDuracion(duracion);
                } catch (NumberFormatException e) {
                    System.err.println("Campo duracion inválido: " + duracionTexto);
                }

                String selectedGenero = (String)cbxGenero.getSelectedItem();
                cartelera.setGenero(selectedGenero);

                try {
                    controller.actualizar(cartelera.getId(), cartelera.getTitulo(), cartelera.getDirector(),
                            cartelera.getAnio(), cartelera.getDuracion(), cartelera.getGenero());
                    JOptionPane.showMessageDialog(this, "Registro actualizado");
                    refrescarTabla();
                    limpiarFormulario();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error al actualizar");
                }

            } else {
                JOptionPane.showConfirmDialog(this, validarFormulario());
            }
        }
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (txtID.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Selecciona un registro de la tabla");
        } else {
            int op = JOptionPane.showConfirmDialog(this, "¿Eliminar el registro?", "Confirmación", JOptionPane.YES_NO_OPTION);
            if (op == JOptionPane.YES_OPTION) {
                int id = Integer.valueOf(txtID.getText().trim());

                try {
                    controller.eliminar(id);
                    JOptionPane.showMessageDialog(this, "Registro eliminado");
                    refrescarTabla();
                    limpiarFormulario();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error al elmininar: " + e.getMessage());
                }

            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        aplicarBusqueda();
    }//GEN-LAST:event_btnBuscarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JComboBox<String> cbxGenero;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JToolBar.Separator jSeparator2;
    private javax.swing.JToolBar jToolBar2;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtAnio;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtDirector;
    private javax.swing.JTextField txtDuracion;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}
