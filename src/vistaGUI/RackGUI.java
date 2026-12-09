/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vistaGUI;

import controlador.ControladorRack;
import controlador.Excepciones;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Rack;

/**
 *
 * @author fmont
 */
public class RackGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RackGUI.class.getName());
    
    ControladorRack contRack;
    Rack rackObj;
    Object[] data = new Object[4];
    DefaultTableModel model;
    
    /**
     * Creates new form RackGUI
     */
    
    public RackGUI() {
        initComponents();
        this.setLocationRelativeTo(null);
        
        contRack = new ControladorRack();
        data = new Object[4];
        model = (DefaultTableModel) jTable1.getModel();
        
        cargarDatosDefecto();
        insertarJTable();
    }
    
    private void cargarDatosDefecto() {
        contRack.insertar(new Rack(1, "RK-01", 42));
        contRack.insertar(new Rack(2, "RK-02", 24));
        contRack.insertar(new Rack(3, "RK-03", 42));
        contRack.insertar(new Rack(4, "RK-04", 48));
        contRack.insertar(new Rack(5, "RK-05", 42));
        contRack.insertar(new Rack(6, "RK-06", 24));
        contRack.insertar(new Rack(7, "RK-07", 42));
        contRack.insertar(new Rack(8, "RK-08", 18));
        contRack.insertar(new Rack(9, "RK-09", 42));
        contRack.insertar(new Rack(10, "RK-10", 48));
    }
    
    private void insertarJTable() {
        model.setRowCount(0); // Limpiar filas viejas
        for (Rack r : contRack.arregloRacks) { // Ajusta el método getter según tu ControladorRack si cambia el nombre
            data[0] = r.getIdRack();
            data[1] = r.getCodigoAlfanumerico();
            data[2] = r.getCapacidadUnidades();
            String nombreDC;
            if (r.getDataCenter() != null) {
                nombreDC = r.getDataCenter().getNombre();
            } else {
                nombreDC = "Sin asignar";
            }
            data[3] = nombreDC;
            
            model.addRow(data);
        }
        jTable1.setModel(model);
    }
    private void insertarDatos() {
        try {
            int id = Integer.parseInt(jTid.getText().trim());
            String codigo = jTcodigoAlfanumerico.getText().trim();
            String capacidadTexto = jTcapacidadUnidades.getText().trim();

            Excepciones.validarCodigoRack(codigo);
            Excepciones.validarNumero(capacidadTexto, "Capacidad Unidades", false);

            rackObj = new Rack();
            rackObj.setIdRack(id);
            rackObj.setCodigoAlfanumerico(codigo);
            rackObj.setCapacidadUnidades(Integer.parseInt(capacidadTexto));

            if (contRack.insertar(rackObj)) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "Rack insertado con éxito.");
            } else {
                JOptionPane.showMessageDialog(rootPane, "ID repetido, no se puede insertar.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "El ID debe ser un número entero válido.");
        } catch (Excepciones.CodigoAlfanumericoInvalidoException | Excepciones.DatoNumericoInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Dato inválido", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void consultarID(int id) {
        Rack objProvisional = new Rack();
        objProvisional.setIdRack(id);
        Object resultado = contRack.consultarUno(objProvisional);

        if (resultado != null) {
            Rack r = (Rack) resultado;
            jTcodigoAlfanumerico.setText(r.getCodigoAlfanumerico());
            jTcapacidadUnidades.setText(String.valueOf(r.getCapacidadUnidades()));
            
            // Pantalla flotante informativa si quieres ver el DataCenter al consultar
            if (r.getDataCenter() != null) {
                JOptionPane.showMessageDialog(rootPane, "Rack consultado con éxito.\nDataCenter: " + r.getDataCenter().getNombre());
            } else {
                JOptionPane.showMessageDialog(rootPane, "Rack consultado con éxito.\n(Sin DataCenter asignado)");
            }
        } else {
            JOptionPane.showMessageDialog(rootPane, "Rack NO encontrado.");
        }
    }

    private void actualizarDatos(int id) {
        try {
            Rack rackMod = new Rack();
            rackMod.setIdRack(id);
            rackMod.setCodigoAlfanumerico(jTcodigoAlfanumerico.getText().trim());
            rackMod.setCapacidadUnidades(Integer.parseInt(jTcapacidadUnidades.getText().trim()));

            Object resultado = contRack.update(rackMod);
            if (resultado != null) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "Rack actualizado con éxito.");
            } else {
                JOptionPane.showMessageDialog(rootPane, "No se pudo actualizar. Verifique que el ID exista.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "Ingrese valores numéricos válidos.");
        }
    }

    private void borrarDatos(int id) {
        Rack objProvisional = new Rack();
        objProvisional.setIdRack(id);

        if (contRack.borrar(objProvisional)) {
            insertarJTable();
            limpiarCampos();
            JOptionPane.showMessageDialog(rootPane, "Rack eliminado con éxito.");
        } else {
            JOptionPane.showMessageDialog(rootPane, "Rack NO encontrado.");
        }
    }

    private void limpiarCampos() {
        jTid.setText("0");
        jTcodigoAlfanumerico.setText("");
        jTcapacidadUnidades.setText("0");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTid = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTcodigoAlfanumerico = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTcapacidadUnidades = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jCdataCenter = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jBinsertar = new javax.swing.JButton();
        jBBorrar = new javax.swing.JButton();
        jBConsultarID = new javax.swing.JButton();
        jBConsultarTodos = new javax.swing.JButton();
        jBActualizar = new javax.swing.JButton();
        jButtonQuicksort = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("ID");

        jTid.setText("0");
        jTid.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTidFocusLost(evt);
            }
        });
        jTid.addActionListener(this::jTidActionPerformed);

        jLabel2.setText("Codigo Alfanumerico");

        jTcodigoAlfanumerico.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTcodigoAlfanumericoFocusLost(evt);
            }
        });
        jTcodigoAlfanumerico.addActionListener(this::jTcodigoAlfanumericoActionPerformed);

        jLabel3.setText("Capacidad Unidades");

        jTcapacidadUnidades.setText("0");
        jTcapacidadUnidades.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTcapacidadUnidadesFocusLost(evt);
            }
        });
        jTcapacidadUnidades.addActionListener(this::jTcapacidadUnidadesActionPerformed);

        jLabel4.setText("Data Center");

        jCdataCenter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Codigo Alfanumerico", "Capacidad Unidades", "Data Center"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jBinsertar.setText("Insertar");
        jBinsertar.addActionListener(this::jBinsertarActionPerformed);

        jBBorrar.setText("Borrar");
        jBBorrar.addActionListener(this::jBBorrarActionPerformed);

        jBConsultarID.setText("Consultar ID");
        jBConsultarID.addActionListener(this::jBConsultarIDActionPerformed);

        jBConsultarTodos.setText("Consultar Todos");
        jBConsultarTodos.addActionListener(this::jBConsultarTodosActionPerformed);

        jBActualizar.setText("Actualizar");
        jBActualizar.addActionListener(this::jBActualizarActionPerformed);

        jButtonQuicksort.setText("QuickSort");
        jButtonQuicksort.addActionListener(this::jButtonQuicksortActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTcapacidadUnidades, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jCdataCenter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTid, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTcodigoAlfanumerico, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jBBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBinsertar, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBConsultarID)
                            .addComponent(jBConsultarTodos)
                            .addComponent(jBActualizar)
                            .addComponent(jButtonQuicksort, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(128, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBinsertar))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jTcodigoAlfanumerico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jTcapacidadUnidades, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBBorrar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBConsultarID)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jCdataCenter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBConsultarTodos)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jBActualizar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonQuicksort)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 52, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTidActionPerformed

    private void jTcodigoAlfanumericoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTcodigoAlfanumericoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTcodigoAlfanumericoActionPerformed

    private void jTcapacidadUnidadesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTcapacidadUnidadesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTcapacidadUnidadesActionPerformed

    private void jBinsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBinsertarActionPerformed
        // TODO add your handling code here:
        insertarDatos();
    }//GEN-LAST:event_jBinsertarActionPerformed

    private void jBConsultarTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultarTodosActionPerformed
        // TODO add your handling code here:
        contRack.consultarTodos();
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Racks listados en la tabla.");
    }//GEN-LAST:event_jBConsultarTodosActionPerformed

    private void jBBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBBorrarActionPerformed
        // TODO add your handling code here:
        try {
            borrarDatos(Integer.parseInt(jTid.getText().trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "Ingrese un ID válido.");
        }
    }//GEN-LAST:event_jBBorrarActionPerformed

    private void jBConsultarIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultarIDActionPerformed
        // TODO add your handling code here:
        try {
            consultarID(Integer.parseInt(jTid.getText().trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "Ingrese un ID válido.");
        }
    }//GEN-LAST:event_jBConsultarIDActionPerformed

    private void jBActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBActualizarActionPerformed
        // TODO add your handling code here:
        try {
            actualizarDatos(Integer.parseInt(jTid.getText().trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "Ingrese un ID válido.");
        }
    }//GEN-LAST:event_jBActualizarActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int fila = jTable1.getSelectedRow();
        if (fila != -1) {
            jTid.setText(model.getValueAt(fila, 0).toString());
            jTcodigoAlfanumerico.setText(model.getValueAt(fila, 1).toString());
            jTcapacidadUnidades.setText(model.getValueAt(fila, 2).toString());
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButtonQuicksortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuicksortActionPerformed
        // TODO add your handling code here:
        if (contRack.arregloRacks.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "No hay racks registrados para ordenar.");
            return;
        }
        contRack.quickSort(0, contRack.arregloRacks.size() - 1, true);
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Racks ordenados exitosamente usando QuickSort.");
    }//GEN-LAST:event_jButtonQuicksortActionPerformed

    private void jTidFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTidFocusLost
        // TODO add your handling code here:
        String texto = jTid.getText().trim();

        // Si está vacío, no bloqueamos al usuario todavía
        if (texto.isEmpty()) {
            return;
        }

        try {
            // Valida que sea entero (si tiene letras o punto decimal como "12.5", falla y va al catch)
            int id = Integer.parseInt(texto);

            // Evita números negativos
            if (id < 0) {
                throw new NumberFormatException("El ID no puede ser negativo.");
            }

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, 
                "El ID solo debe contener números enteros (sin letras ni decimales).", 
                "Dato inválido", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            
            // Regresa el valor a "0" (igual que en tu método limpiarCampos)
            jTid.setText("0");
            
            // Devuelve el cursor obligatoriamente al campo del ID
            jTid.requestFocus();
        } 
    }//GEN-LAST:event_jTidFocusLost

    private void jTcapacidadUnidadesFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTcapacidadUnidadesFocusLost
        // TODO add your handling code here:
        String texto = jTcapacidadUnidades.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarNumero(texto, "Salario", true);
        } catch (Excepciones.DatoNumericoInvalidoException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Salario inválido", javax.swing.JOptionPane.ERROR_MESSAGE);
            jTcapacidadUnidades.setText("0.0");
            jTcapacidadUnidades.requestFocus();
        }
    }//GEN-LAST:event_jTcapacidadUnidadesFocusLost

    private void jTcodigoAlfanumericoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTcodigoAlfanumericoFocusLost
        // TODO add your handling code here:
        String texto = jTcodigoAlfanumerico.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarCodigoRack(texto);
        } catch (Excepciones.CodigoAlfanumericoInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Código inválido", JOptionPane.ERROR_MESSAGE);
            jTcodigoAlfanumerico.setText("");
            jTcodigoAlfanumerico.requestFocus();
        }
    }//GEN-LAST:event_jTcodigoAlfanumericoFocusLost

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new RackGUI().setVisible(true));
    }

    public JButton getjBActualizar() {
        return jBActualizar;
    }

    public void setjBActualizar(JButton jBActualizar) {
        this.jBActualizar = jBActualizar;
    }

    public JButton getjBBorrar() {
        return jBBorrar;
    }

    public void setjBBorrar(JButton jBBorrar) {
        this.jBBorrar = jBBorrar;
    }

    public JButton getjBConsultarID() {
        return jBConsultarID;
    }

    public void setjBConsultarID(JButton jBConsultarID) {
        this.jBConsultarID = jBConsultarID;
    }

    public JButton getjBConsultarTodos() {
        return jBConsultarTodos;
    }

    public void setjBConsultarTodos(JButton jBConsultarTodos) {
        this.jBConsultarTodos = jBConsultarTodos;
    }

    public JButton getjBinsertar() {
        return jBinsertar;
    }

    public void setjBinsertar(JButton jBinsertar) {
        this.jBinsertar = jBinsertar;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBActualizar;
    private javax.swing.JButton jBBorrar;
    private javax.swing.JButton jBConsultarID;
    private javax.swing.JButton jBConsultarTodos;
    private javax.swing.JButton jBinsertar;
    private javax.swing.JButton jButtonQuicksort;
    private javax.swing.JComboBox<String> jCdataCenter;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTcapacidadUnidades;
    private javax.swing.JTextField jTcodigoAlfanumerico;
    private javax.swing.JTextField jTid;
    // End of variables declaration//GEN-END:variables
}
