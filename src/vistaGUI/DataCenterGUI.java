package vistaGUI;

import controlador.ControladorDataCenter;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.DataCenter;
import modelo.Rack;

/**
 *
 * @author Nikol Daniela
 */
public class DataCenterGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DataCenterGUI.class.getName());
    ControladorDataCenter controlDC;
    DataCenter dataCenterObj;
    Object[] data = new Object[3];
    DefaultTableModel model;
    DefaultListModel<String> modelListaRacks;

    /**
     * Creates new form DataCenterGUI
     */
    public DataCenterGUI() {
        initComponents();
        this.setLocationRelativeTo(null);
        controlDC = new ControladorDataCenter();
        data = new Object[3];
        model = (DefaultTableModel) jTable1.getModel();
        
        modelListaRacks = new DefaultListModel<>();
        jListRacks.setModel(modelListaRacks);
        cargarDatosDefecto();
        insertarJTable();
    }

    private void cargarDatosDefecto() {
        // Usamos el constructor completo de Rack(id, codigo, capacidad)
        DataCenter dc1 = new DataCenter(1, "DC Bogotá Central", null, null);
        dc1.agregarRack(new Rack(101, "Rack-A01", 42));
        dc1.agregarRack(new Rack(102, "Rack-A02", 36));

        DataCenter dc2 = new DataCenter(2, "DC Medellín Sur", null, null);
        dc2.agregarRack(new Rack(201, "Rack-B01", 42));

        controlDC.insertar(dc1);
        controlDC.insertar(dc2);
    }

    private void insertarJTable() {
        model.setRowCount(0); // Limpia filas viejas

        for (DataCenter dc : controlDC.listaDataCenters) {
            data[0] = dc.getIdDataCenter();
            data[1] = dc.getNombre();
            data[2] = "Racks: " + dc.getListaRacks(); // Muestra cuántos racks tiene

            model.addRow(data);
        }
        jTable1.setModel(model);
    }

    private void cargarRacksEnLista(DataCenter dc) {
        modelListaRacks.clear();
        if (dc != null && dc.getListaRacks() != null) {
            for (Rack r : dc.getListaRacks()) {
                modelListaRacks.addElement(r.getCodigoAlfanumerico() + " (" + r.getCapacidadUnidades() + "U)");
            }
        }
    }

    // 1. INSERTAR DATOS
    private void insertarDatos() {
        try {
            int id = Integer.parseInt(jTid.getText().trim());
            String nombre = jTNombre.getText().trim();

            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(rootPane, "El nombre no puede estar vacío.");
                return;
            }

            dataCenterObj = new DataCenter(id, nombre, null, null);

            if (controlDC.insertar(dataCenterObj)) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "DataCenter insertado con éxito");
            } else {
                JOptionPane.showMessageDialog(rootPane, "ID repetido, no se puede insertar");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "El ID debe ser un número entero válido.");
        }
    }

    // 2. CONSULTAR POR ID
    private void consultarID(int id) {
        DataCenter objetoProvisional = new DataCenter(id, "", null, null);
        Object resultado = controlDC.consultarUno(objetoProvisional);

        if (resultado != null) {
            DataCenter dc = (DataCenter) resultado;

            jTNombre.setText(dc.getNombre());
            cargarRacksEnLista(dc); // Muestra sus racks en la JList

            JOptionPane.showMessageDialog(rootPane, "DataCenter consultado con éxito");
        } else {
            JOptionPane.showMessageDialog(rootPane, "DataCenter NO encontrado.");
        }
    }

    // 3. ACTUALIZAR DATOS
    private void actualizarDatos(int id) {
        try {
            String nuevoNombre = jTNombre.getText().trim();
            DataCenter dcModificado = new DataCenter(id, nuevoNombre, null, null);

            Object resultado = controlDC.update(dcModificado);

            if (resultado != null) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "DataCenter actualizado con éxito.");
            } else {
                JOptionPane.showMessageDialog(rootPane, "No se pudo actualizar. Asegúrese de que el ID exista.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "Error al actualizar los datos.");
        }
    }

    // 4. BORRAR DATOS
    private void borrarDatos(int id) {
        DataCenter objetoProvisional = new DataCenter(id, "", null, null);
        boolean borrar = controlDC.borrar(objetoProvisional);

        if (borrar) {
            insertarJTable();
            limpiarCampos();
            JOptionPane.showMessageDialog(rootPane, "DataCenter eliminado con éxito");
        } else {
            JOptionPane.showMessageDialog(rootPane, "DataCenter NO encontrado.");
        }
    }

    // 5. CONSULTAR TODOS
    private void consultarTodos() {
        controlDC.consultarTodos();
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Se han listado todos los DataCenters.");
    }

    // Método auxiliar para limpiar cajas
    private void limpiarCampos() {
        jTid.setText("0");
        jTNombre.setText("");
        modelListaRacks.clear();
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jTid = new javax.swing.JTextField();
        jLabelId = new javax.swing.JLabel();
        jLabelNombre = new javax.swing.JLabel();
        jTNombre = new javax.swing.JTextField();
        jBinsertarButton = new javax.swing.JButton();
        jBborrarButton = new javax.swing.JButton();
        jBConsultariDButton = new javax.swing.JButton();
        jBConsultarTodosButton = new javax.swing.JButton();
        jBActualizarButton = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jListRacks = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        jButtonMergeSort = new javax.swing.JButton();
        jButtonQuickSort = new javax.swing.JButton();

        jButton2.setText("jButton2");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Racks"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jTid.setText("0");
        jTid.addActionListener(this::jTidActionPerformed);

        jLabelId.setText("ID");

        jLabelNombre.setText("Nombre");

        jTNombre.addActionListener(this::jTNombreActionPerformed);

        jBinsertarButton.setText("Insertar");
        jBinsertarButton.addActionListener(this::jBinsertarButtonActionPerformed);

        jBborrarButton.setText("Borrar");
        jBborrarButton.addActionListener(this::jBborrarButtonActionPerformed);

        jBConsultariDButton.setText("Consultar iD");
        jBConsultariDButton.addActionListener(this::jBConsultariDButtonActionPerformed);

        jBConsultarTodosButton.setText("Consultar Todos");
        jBConsultarTodosButton.addActionListener(this::jBConsultarTodosButtonActionPerformed);

        jBActualizarButton.setText("Actualizar");
        jBActualizarButton.addActionListener(this::jBActualizarButtonActionPerformed);

        jScrollPane2.setViewportView(jListRacks);

        jLabel1.setText("Racks");

        jButtonMergeSort.setText("MergeSort");
        jButtonMergeSort.addActionListener(this::jButtonMergeSortActionPerformed);

        jButtonQuickSort.setText("QuickSort");
        jButtonQuickSort.addActionListener(this::jButtonQuickSortActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 665, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelId, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTid, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jBinsertarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBborrarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBConsultariDButton, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBConsultarTodosButton, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jButtonQuickSort, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonMergeSort, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBActualizarButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 134, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelId))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelNombre)
                            .addComponent(jTNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(42, 42, 42)
                                .addComponent(jBborrarButton))
                            .addComponent(jBinsertarButton))
                        .addGap(18, 18, 18)
                        .addComponent(jBConsultariDButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBConsultarTodosButton)
                        .addGap(10, 10, 10)
                        .addComponent(jBActualizarButton)))
                .addGap(18, 18, 18)
                .addComponent(jButtonMergeSort)
                .addGap(18, 18, 18)
                .addComponent(jButtonQuickSort)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 23, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTidActionPerformed

    private void jTNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTNombreActionPerformed

    private void jBinsertarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBinsertarButtonActionPerformed
        // TODO add your handling code here:
        insertarDatos();
    }//GEN-LAST:event_jBinsertarButtonActionPerformed

    private void jBborrarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBborrarButtonActionPerformed
        // TODO add your handling code here:
        try {
        int idABorrar = Integer.parseInt(jTid.getText().trim());
        borrarDatos(idABorrar);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "¡Error! Ingresa un número válido en el ID.");
        }
        
    }//GEN-LAST:event_jBborrarButtonActionPerformed

    private void jBConsultariDButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultariDButtonActionPerformed
        // TODO add your handling code here:
        try {
        int idABuscar = Integer.parseInt(jTid.getText().trim());
        consultarID(idABuscar);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "¡Error! Ingresa un número válido en el ID.");
        }
    }//GEN-LAST:event_jBConsultariDButtonActionPerformed

    private void jBConsultarTodosButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultarTodosButtonActionPerformed
        // TODO add your handling code here:
         consultarTodos();
    }//GEN-LAST:event_jBConsultarTodosButtonActionPerformed

    private void jBActualizarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBActualizarButtonActionPerformed
        // TODO add your handling code here:
        try {
        int idAActualizar = Integer.parseInt(jTid.getText().trim());
        actualizarDatos(idAActualizar);
        } catch (NumberFormatException e) {
             JOptionPane.showMessageDialog(rootPane, "Ingrese un ID válido para actualizar.");
           }
    }//GEN-LAST:event_jBActualizarButtonActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int fila = jTable1.getSelectedRow();
        if (fila != -1) {
            int idSel = Integer.parseInt(model.getValueAt(fila, 0).toString());
            jTid.setText(String.valueOf(idSel));
            jTNombre.setText(model.getValueAt(fila, 1).toString());

            // Buscamos el objeto para cargar sus racks en la JList
            DataCenter dcAux = new DataCenter(idSel, "", null, null);
            DataCenter dcEncontrado = (DataCenter) controlDC.consultarUno(dcAux);
            cargarRacksEnLista(dcEncontrado);
        }

        
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButtonMergeSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonMergeSortActionPerformed
        // TODO add your handling code here:
        if (controlDC.listaDataCenters.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "No hay DataCenters registrados para ordenar.");
            return;
        }
        controlDC.mergeSort(0, controlDC.listaDataCenters.size() - 1, false);
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "DataCenters ordenados exitosamente usando MergeSort.");
        
    }//GEN-LAST:event_jButtonMergeSortActionPerformed

    private void jButtonQuickSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuickSortActionPerformed
        // TODO add your handling code here:
        if (controlDC.listaDataCenters.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "No hay DataCenters registrados para ordenar.");
            return;
        }
        controlDC.quickSort(0, controlDC.listaDataCenters.size() - 1, true);
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "DataCenters ordenados exitosamente usando QuickSort.");
    }//GEN-LAST:event_jButtonQuickSortActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new DataCenterGUI().setVisible(true));
    }

    public JButton getjBActualizarButton() {
        return jBActualizarButton;
    }

    public void setjBActualizarButton(JButton jBActualizarButton) {
        this.jBActualizarButton = jBActualizarButton;
    }

    public JButton getjBConsultarTodosButton() {
        return jBConsultarTodosButton;
    }

    public void setjBConsultarTodosButton(JButton jBConsultarTodosButton) {
        this.jBConsultarTodosButton = jBConsultarTodosButton;
    }

    public JButton getjBConsultariDButton() {
        return jBConsultariDButton;
    }

    public void setjBConsultariDButton(JButton jBConsultariDButton) {
        this.jBConsultariDButton = jBConsultariDButton;
    }

    public JButton getjBborrarButton() {
        return jBborrarButton;
    }

    public void setjBborrarButton(JButton jBborrarButton) {
        this.jBborrarButton = jBborrarButton;
    }

    public JButton getjBinsertarButton() {
        return jBinsertarButton;
    }

    public void setjBinsertarButton(JButton jBinsertarButton) {
        this.jBinsertarButton = jBinsertarButton;
    }

    public JButton getjButton2() {
        return jButton2;
    }

    public void setjButton2(JButton jButton2) {
        this.jButton2 = jButton2;
    }

    public JButton getjButtonMergeSort() {
        return jButtonMergeSort;
    }

    public void setjButtonMergeSort(JButton jButtonMergeSort) {
        this.jButtonMergeSort = jButtonMergeSort;
    }

    public JButton getjButtonQuickSort() {
        return jButtonQuickSort;
    }

    public void setjButtonQuickSort(JButton jButtonQuickSort) {
        this.jButtonQuickSort = jButtonQuickSort;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBActualizarButton;
    private javax.swing.JButton jBConsultarTodosButton;
    private javax.swing.JButton jBConsultariDButton;
    private javax.swing.JButton jBborrarButton;
    private javax.swing.JButton jBinsertarButton;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButtonMergeSort;
    private javax.swing.JButton jButtonQuickSort;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelId;
    private javax.swing.JLabel jLabelNombre;
    private javax.swing.JList<String> jListRacks;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTNombre;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTid;
    // End of variables declaration//GEN-END:variables
}
