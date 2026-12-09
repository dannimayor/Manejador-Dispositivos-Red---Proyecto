package vistaGUI;

import controlador.*;
import javax.swing.DefaultComboBoxModel;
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
    DefaultComboBoxModel<String> modelListaRacks;

    /**
     * Creates new form DataCenterGUI
     */
    public DataCenterGUI() {
        initComponents();
        this.setLocationRelativeTo(null);
        controlDC = new ControladorDataCenter();
        data = new Object[3];
        model = (DefaultTableModel) jTable1.getModel();
        
        modelListaRacks = new DefaultComboBoxModel<>();
        jListRacks.setModel(modelListaRacks);

        cargarDatosDefecto();
        insertarJTable();
    }

    private void cargarDatosDefecto() {
        DataCenter dc1 = new DataCenter(1, "DC Bogota Central", null, null);
        dc1.agregarRack(new Rack(101, "Rack-A01", 42));
        dc1.agregarRack(new Rack(102, "Rack-A02", 36));

        DataCenter dc2 = new DataCenter(2, "DC Medellin Sur", null, null);
        dc2.agregarRack(new Rack(201, "Rack-B01", 42));

        DataCenter dc3 = new DataCenter(3, "DC Cali Norte", null, null);
        dc3.agregarRack(new Rack(301, "Rack-C01", 48));
        dc3.agregarRack(new Rack(302, "Rack-C02", 42));

        DataCenter dc4 = new DataCenter(4, "DC Barranquilla Este", null, null);
        dc4.agregarRack(new Rack(401, "Rack-D01", 36));

        DataCenter dc5 = new DataCenter(5, "DC Manizales Principal", null, null);
        dc5.agregarRack(new Rack(501, "Rack-E01", 42));
        dc5.agregarRack(new Rack(502, "Rack-E02", 42));

        DataCenter dc6 = new DataCenter(6, "DC Cartagena Costa", null, null);
        dc6.agregarRack(new Rack(601, "Rack-F01", 48));

        DataCenter dc7 = new DataCenter(7, "DC Bucaramanga Norte", null, null);
        dc7.agregarRack(new Rack(701, "Rack-G01", 42));

        DataCenter dc8 = new DataCenter(8, "DC Pereira Centro", null, null);
        dc8.agregarRack(new Rack(801, "Rack-H01", 36));
        dc8.agregarRack(new Rack(802, "Rack-H02", 42));

        DataCenter dc9 = new DataCenter(9, "DC Santa Marta Sur", null, null);
        dc9.agregarRack(new Rack(901, "Rack-I01", 42));

        DataCenter dc10 = new DataCenter(10, "DC Cundinamarca Oeste", null, null);
        dc10.agregarRack(new Rack(1001, "Rack-J01", 48));
        dc10.agregarRack(new Rack(1002, "Rack-J02", 48));

        controlDC.insertar(dc1);
        controlDC.insertar(dc2);
        controlDC.insertar(dc3);
        controlDC.insertar(dc4);
        controlDC.insertar(dc5);
        controlDC.insertar(dc6);
        controlDC.insertar(dc7);
        controlDC.insertar(dc8);
        controlDC.insertar(dc9);
        controlDC.insertar(dc10);
    }

    private void insertarJTable() {
        model.setRowCount(0); // Limpia filas viejas

        for (DataCenter dc : controlDC.listaDataCenters) {
            data[0] = dc.getIdDataCenter();
            data[1] = dc.getNombre();
            int cantidadRacks = (dc.getListaRacks() != null) ? dc.getListaRacks().size() : 0;
            data[2] = "Racks: " + cantidadRacks;

            model.addRow(data);
        }
        jTable1.setModel(model);
    }

    private void cargarRacksEnLista(DataCenter dc) {
        modelListaRacks.removeAllElements();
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

            // Validamos con tu excepción personalizada
            Excepciones.validarNombre(nombre, "DataCenter");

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
        } catch (Excepciones.NombreInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Nombre inválido", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 2. CONSULTAR POR ID
    private void consultarID(int id) {
        DataCenter objetoProvisional = new DataCenter(id, "", null, null);
        Object resultado = controlDC.consultarUno(objetoProvisional);

        if (resultado != null) {
            DataCenter dc = (DataCenter) resultado;

            jTNombre.setText(dc.getNombre());
            cargarRacksEnLista(dc); // Muestra sus racks en el ComboBox

            JOptionPane.showMessageDialog(rootPane, "DataCenter consultado con éxito");
        } else {
            JOptionPane.showMessageDialog(rootPane, "DataCenter NO encontrado.");
        }
    }

    // 3. ACTUALIZAR DATOS
    // 3. ACTUALIZAR DATOS
    private void actualizarDatos(int id) {
        try {
            String nuevoNombre = jTNombre.getText().trim();

            // Validamos con tu excepción personalizada
            Excepciones.validarNombre(nuevoNombre, "DataCenter");

            DataCenter dcModificado = new DataCenter(id, nuevoNombre, null, null);

            Object resultado = controlDC.update(dcModificado);

            if (resultado != null) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "DataCenter actualizado con éxito.");
            } else {
                JOptionPane.showMessageDialog(rootPane, "No se pudo actualizar. Asegúrese de que el ID exista.");
            }
        } catch (Excepciones.NombreInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Nombre inválido", JOptionPane.ERROR_MESSAGE);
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
        modelListaRacks.removeAllElements();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton2 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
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
        jLabel1 = new javax.swing.JLabel();
        jButtonMergeSort = new javax.swing.JButton();
        jButtonQuickSort = new javax.swing.JButton();
        jListRacks = new javax.swing.JComboBox<>();

        jButton2.setText("jButton2");

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane3.setViewportView(jList1);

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
        jTid.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTidFocusLost(evt);
            }
        });
        jTid.addActionListener(this::jTidActionPerformed);

        jLabelId.setText("ID");

        jLabelNombre.setText("Nombre");

        jTNombre.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTNombreFocusLost(evt);
            }
        });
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

        jLabel1.setText("Racks");

        jButtonMergeSort.setText("MergeSort");
        jButtonMergeSort.addActionListener(this::jButtonMergeSortActionPerformed);

        jButtonQuickSort.setText("QuickSort");
        jButtonQuickSort.addActionListener(this::jButtonQuickSortActionPerformed);

        jListRacks.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selectivo", "Compacto", "Dinámico", "Móvil" }));
        jListRacks.addActionListener(this::jListRacksActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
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
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jListRacks, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jBinsertarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBborrarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBConsultariDButton, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBConsultarTodosButton, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jButtonQuickSort, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonMergeSort, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBActualizarButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 134, Short.MAX_VALUE)))
                .addContainerGap(221, Short.MAX_VALUE))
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
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jListRacks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                        .addComponent(jBActualizarButton)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonMergeSort)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonQuickSort)))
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

    private void jTNombreFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTNombreFocusLost
        // TODO add your handling code here:
        String texto = jTNombre.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarNombre(texto, "DataCenter");
        } catch (Excepciones.NombreInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Nombre inválido", JOptionPane.ERROR_MESSAGE);
            jTNombre.setText("");
            jTNombre.requestFocus();
        }
    }//GEN-LAST:event_jTNombreFocusLost

    private void jListRacksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jListRacksActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jListRacksActionPerformed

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
    private javax.swing.JList<String> jList1;
    private javax.swing.JComboBox<String> jListRacks;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField jTNombre;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTid;
    // End of variables declaration//GEN-END:variables
}
