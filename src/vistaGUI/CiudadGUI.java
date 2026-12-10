/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to character this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vistaGUI;

import controlador.*;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Ciudad;
import modelo.Pais;

/**
 * Interfaz Gráfica para la gestión de Ciudades.
 * 
 * @author Nikol Daniela
 */
public class CiudadGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CiudadGUI.class.getName());

    ControladorCiudad contCiudad;
    Ciudad ciudadObj;
    Object[] data = new Object[3];
    DefaultTableModel model;

    /**
     * Creates new form CiudadGUI
     */
    public CiudadGUI() {
        initComponents();
        this.setLocationRelativeTo(null); // Centra la pantalla

        contCiudad = new ControladorCiudad();
        data = new Object[3];
        model = (DefaultTableModel) jTable1.getModel();

        insertarDatosDefecto();
        insertarJTable();
    }

    private void insertarDatosDefecto() {
        Pais paisBrasil = new Pais(1, "Brasil", "BRA");
        Pais paisColombia = new Pais(2, "Colombia", "COL");
        Pais paisArgentina = new Pais(3, "Argentina", "ARG");
        Pais paisMexico = new Pais(4, "México", "MEX");
        Pais paisPeru = new Pais(5, "Perú", "PER");
        Pais paisChile = new Pais(6, "Chile", "CHL");
        Pais paisEspana = new Pais(7, "España", "ESP");
        Pais paisEstadosUnidos = new Pais(8, "Estados Unidos", "USA");
        Pais paisCanada = new Pais(9, "Canadá", "CAN");
        Pais paisJapon = new Pais(10, "Japón", "JPN");

        contCiudad.insertar(new Ciudad(61, "Brasilia", paisBrasil));
        contCiudad.insertar(new Ciudad(10, "Bogotá", paisColombia));
        contCiudad.insertar(new Ciudad(80, "Buenos Aires", paisArgentina));
        contCiudad.insertar(new Ciudad(55, "Ciudad de México", paisMexico));
        contCiudad.insertar(new Ciudad(1, "Lima", paisPeru));
        contCiudad.insertar(new Ciudad(2, "Santiago", paisChile));
        contCiudad.insertar(new Ciudad(34, "Madrid", paisEspana));
        contCiudad.insertar(new Ciudad(212, "Washington D. C.", paisEstadosUnidos));
        contCiudad.insertar(new Ciudad(613, "Ottawa", paisCanada));
        contCiudad.insertar(new Ciudad(3, "Tokio", paisJapon));
    }

    private void insertarJTable() {
        model.setRowCount(0);

        for (Ciudad c : contCiudad.listaCiudades) {
            data[0] = c.getIdCiudad();
            data[1] = c.getNombre();
            
            if (c.getP() != null) {
                data[2] = c.getP().getNombre();
            } else {
                data[2] = "Sin país";
            }

            model.addRow(data);
        }
        jTable1.setModel(model);
    }

        private void insertarDatos() {
        try {
            int id = Integer.parseInt(jTiD.getText().trim());
            String nombre = jTNombre.getText().trim();

            // Validamos el nombre con tu excepción personalizada antes de crear el objeto
            Excepciones.validarNombre(nombre, "ciudad");

            ciudadObj = new Ciudad();
            ciudadObj.setIdCiudad(id);
            ciudadObj.setNombre(nombre);

            Pais pAsociado = new Pais();
            pAsociado.setNombre(jCPais.getSelectedItem().toString());
            ciudadObj.setP(pAsociado);

            if (contCiudad.insertar(ciudadObj)) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "Ciudad insertada con éxito");
            } else {
                JOptionPane.showMessageDialog(rootPane, "ID repetido, no se puede insertar");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "El ID debe ser un número entero válido.");
        } catch (Excepciones.NombreInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Nombre inválido", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void consultarID(int id) {
        Ciudad objetoProvisional = new Ciudad();
        objetoProvisional.setIdCiudad(id);

        Object resultado = contCiudad.consultarUno(objetoProvisional);

        if (resultado != null) {
            Ciudad c = (Ciudad) resultado;
            jTiD.setText(String.valueOf(c.getIdCiudad()));
            jTNombre.setText(c.getNombre());
            
            if (c.getP() != null) {
                jCPais.setSelectedItem(c.getP().getNombre());
            }

            JOptionPane.showMessageDialog(rootPane, "Ciudad consultada con éxito");
        } else {
            JOptionPane.showMessageDialog(rootPane, "Ciudad NO encontrada, inténtelo nuevamente");
        }
    }

        private void actualizarDatos(int id) {
        try {
            String nombre = jTNombre.getText().trim();
            
            // Validamos también al actualizar
            Excepciones.validarNombre(nombre, "ciudad");

            Ciudad ciudadModificada = new Ciudad();
            ciudadModificada.setIdCiudad(id);
            ciudadModificada.setNombre(nombre);

            Pais pAsociado = new Pais();
            pAsociado.setNombre(jCPais.getSelectedItem().toString());
            ciudadModificada.setP(pAsociado);

            Object resultado = contCiudad.update(ciudadModificada);

            if (resultado != null) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "Ciudad actualizada con éxito en el sistema.");
            } else {
                JOptionPane.showMessageDialog(rootPane, "No se pudo actualizar. Asegúrese de que el ID exista.");
            }
        } catch (Excepciones.NombreInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Nombre inválido", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane, "Error al actualizar los datos.");
        }
    }


    private void borrarDatos(int id) {
        Ciudad objetoProvisional = new Ciudad();
        objetoProvisional.setIdCiudad(id);

        boolean borrar = contCiudad.borrar(objetoProvisional);

        if (borrar) {
            insertarJTable();
            limpiarCampos();
            JOptionPane.showMessageDialog(rootPane, "Ciudad eliminada con éxito");
        } else {
            JOptionPane.showMessageDialog(rootPane, "Ciudad NO encontrada, inténtelo nuevamente");
        }
    }

    private void consultarTodos() {
        contCiudad.consultarTodos();
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Se han listado todas las ciudades en la tabla.");
    }

    private void limpiarCampos() {
        jTiD.setText("0");
        jTNombre.setText("");
        jCPais.setSelectedIndex(0);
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
        jLabel2 = new javax.swing.JLabel();
        jTiD = new javax.swing.JTextField();
        jTNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jCPais = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jBinsertarButton = new javax.swing.JButton();
        jBborrarButton = new javax.swing.JButton();
        jBConsultariDButton = new javax.swing.JButton();
        jBConsultarTodosButton = new javax.swing.JButton();
        jBActualizarButton = new javax.swing.JButton();
        jButtonMergeSort = new javax.swing.JButton();
        jButtonQuickSort = new javax.swing.JButton();

        jLabel1.setText("ID");

        jLabel2.setText("Nombre");

        jTiD.setText("0");
        jTiD.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTiDFocusLost(evt);
            }
        });

        jTNombre.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTNombreFocusLost(evt);
            }
        });

        jLabel3.setText("Pais");

        jCPais.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Colombia", "Argentina", "Brasil" }));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Pais"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jBinsertarButton.setText("Insertar");
        jBinsertarButton.addActionListener(this::jBinsertarButtonActionPerformed);

        jBborrarButton.setText("Borrar");
        jBborrarButton.addActionListener(this::jBborrarButtonActionPerformed);

        jBConsultariDButton.setText("Consultar ID");
        jBConsultariDButton.addActionListener(this::jBConsultariDButtonActionPerformed);

        jBConsultarTodosButton.setText("Consultar Todos");
        jBConsultarTodosButton.addActionListener(this::jBConsultarTodosButtonActionPerformed);

        jBActualizarButton.setText("Actualizar");
        jBActualizarButton.addActionListener(this::jBActualizarButtonActionPerformed);

        jButtonMergeSort.setText("MergeSort");
        jButtonMergeSort.addActionListener(this::jButtonMergeSortActionPerformed);

        jButtonQuickSort.setText("QuickSort");
        jButtonQuickSort.addActionListener(this::jButtonQuickSortActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addGap(6, 6, 6))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jBActualizarButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButtonMergeSort, javax.swing.GroupLayout.DEFAULT_SIZE, 114, Short.MAX_VALUE)
                            .addComponent(jButtonQuickSort, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTiD, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jCPais, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 78, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jBConsultariDButton)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(25, 25, 25)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jBborrarButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jBinsertarButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBConsultarTodosButton)))
                .addGap(41, 41, 41))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTiD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBinsertarButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBborrarButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCPais, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(jBConsultariDButton))
                .addGap(18, 18, 18)
                .addComponent(jBConsultarTodosButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jBActualizarButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonMergeSort)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonQuickSort)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jBActualizarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBActualizarButtonActionPerformed
        // TODO add your handling code here:
        try {
            int idAActualizar = Integer.parseInt(jTiD.getText().trim());
            actualizarDatos(idAActualizar);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "Por favor, ingrese un número de ID válido para poder actualizar.");
        }
    }//GEN-LAST:event_jBActualizarButtonActionPerformed

    private void jBinsertarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBinsertarButtonActionPerformed
        // TODO add your handling code here:
        insertarDatos();
        
    }//GEN-LAST:event_jBinsertarButtonActionPerformed

    private void jBborrarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBborrarButtonActionPerformed
        // TODO add your handling code here:
        try {
            int idABorrar = Integer.parseInt(jTiD.getText().trim());
            borrarDatos(idABorrar);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "¡Error! Debes ingresar un número válido en el campo ID.");
        }
    }//GEN-LAST:event_jBborrarButtonActionPerformed

    private void jBConsultariDButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultariDButtonActionPerformed
        // TODO add your handling code here:
        try {
            int idABuscar = Integer.parseInt(jTiD.getText().trim());
            consultarID(idABuscar);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "¡Error! Debes ingresar un número válido en el campo ID.");
        }
    }//GEN-LAST:event_jBConsultariDButtonActionPerformed

    private void jBConsultarTodosButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultarTodosButtonActionPerformed
        // TODO add your handling code here:
        consultarTodos();
    }//GEN-LAST:event_jBConsultarTodosButtonActionPerformed

    private void jButtonMergeSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonMergeSortActionPerformed
        // TODO add your handling code here:
        if (contCiudad.listaCiudades.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "No hay ciudades registradas para ordenar.");
            return;
        }
        contCiudad.mergeSort(0, contCiudad.listaCiudades.size() - 1, false);
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Ciudades ordenadas exitosamente usando MergeSort.");
    }//GEN-LAST:event_jButtonMergeSortActionPerformed

    private void jButtonQuickSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuickSortActionPerformed
        // TODO add your handling code here:
        if (contCiudad.listaCiudades.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "No hay ciudades registradas para ordenar.");
            return;
        }
        contCiudad.quickSort(0, contCiudad.listaCiudades.size() - 1, true);
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Ciudades ordenadas exitosamente usando QuickSort.");
    }//GEN-LAST:event_jButtonQuickSortActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int fila = jTable1.getSelectedRow();
        if (fila != -1) {
            int idSel = Integer.parseInt(model.getValueAt(fila, 0).toString());
            consultarID(idSel);
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jTNombreFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTNombreFocusLost
        // TODO add your handling code here:
         String texto = jTNombre.getText().trim();

        // Si está vacío, dejamos que salga sin bloquear (por si solo quiere cerrar la ventana)
        if (texto.isEmpty()) {
            return;
        }

        try {
            // Llamas a tu validador que lanza NombreInvalidoException si no cumple
            Excepciones.validarNombre(texto, "ciudad");

        } catch (Excepciones.NombreInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Nombre inválido", JOptionPane.ERROR_MESSAGE);
            jTNombre.setText(""); // Lo limpiamos para evitar un bucle infinito con jTiD
            jTNombre.requestFocus();
        }
        
    }//GEN-LAST:event_jTNombreFocusLost

    private void jTiDFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTiDFocusLost
        // TODO add your handling code here:
        String texto = jTiD.getText().trim();

        // Si el campo está vacío, no bloqueamos al usuario todavía
        if (texto.isEmpty()) {
            return;
        }

        try {
            // Intentamos convertir a entero. Si tiene letras o punto decimal (ej: "12.5"),
            // Java lanzará automáticamente una NumberFormatException.
            int id = Integer.parseInt(texto);

            // Opcional: Si no quieres permitir números negativos
            if (id < 0) {
                throw new NumberFormatException("El ID no puede ser negativo.");
            }

        } catch (NumberFormatException e) {
            // 1. Mostrar mensaje de error
            JOptionPane.showMessageDialog(rootPane, 
                "El ID solo debe contener números enteros (sin letras ni decimales).", 
                "Dato inválido", 
                JOptionPane.ERROR_MESSAGE);
            
            // 2. Regresar el valor a "0" (como lo tienes en limpiarCampos)
            jTiD.setText("0");
            
            // 3. Devolver el cursor obligatoriamente a jTiD para no dejarlo avanzar
            jTiD.requestFocus();
        }
       
    }//GEN-LAST:event_jTiDFocusLost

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
        java.awt.EventQueue.invokeLater(() -> new CiudadGUI().setVisible(true));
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBActualizarButton;
    private javax.swing.JButton jBConsultarTodosButton;
    private javax.swing.JButton jBConsultariDButton;
    private javax.swing.JButton jBborrarButton;
    private javax.swing.JButton jBinsertarButton;
    private javax.swing.JButton jButtonMergeSort;
    private javax.swing.JButton jButtonQuickSort;
    private javax.swing.JComboBox<String> jCPais;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTNombre;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTiD;
    // End of variables declaration//GEN-END:variables
}
