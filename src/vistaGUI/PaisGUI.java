package vistaGUI;

import controlador.*;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Pais;

/**
 * Interfaz Gráfica para la gestión de Países.
 * 
 * @author Nikol Daniela
 */
public class PaisGUI extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PaisGUI.class.getName());


    ControladorPais contPais; //se añade acá 
    Pais paisObj;
    Object[] data = new Object[4];
    DefaultTableModel model;
    DefaultComboBoxModel<String> modelListaCiudad;

    /**
     * Creates new form PaisGUI
     */
    public PaisGUI() {
        initComponents();
        this.setLocationRelativeTo(null); // Centra la pantalla

        contPais = new ControladorPais();
        model = (DefaultTableModel) jTable1.getModel();

        // Datos iniciales de prueba
        insertarDatosDefecto();
        insertarJTable();
    }

    private void insertarDatosDefecto() {
        contPais.insertar(new Pais(1, "Brasil", "BRA", "País más grande de Sudamérica"));
        contPais.insertar(new Pais(2, "Colombia", "COL", "Ubicado en Sudamérica"));
        contPais.insertar(new Pais(3, "Argentina", "ARG", "Ubicado en el sur del continente"));
        contPais.insertar(new Pais(4, "México", "MEX", "Ubicado en Norteamérica"));
        contPais.insertar(new Pais(5, "Perú", "PER", "Conocido por su historia andina y gastronomía"));
        contPais.insertar(new Pais(6, "Chile", "CHL", "Franja larga y angosta en el cono sur"));
        contPais.insertar(new Pais(7, "España", "ESP", "Ubicado en la península ibérica"));
        contPais.insertar(new Pais(8, "Estados Unidos", "USA", "País de Norteamérica con gran diversidad geográfica"));
        contPais.insertar(new Pais(9, "Canadá", "CAN", "Segundo país más grande del mundo por superficie"));
        contPais.insertar(new Pais(10, "Japón", "JPN", "Archipiélago ubicado en el este de Asia"));
    }

    // Recorre el ArrayList del controlador y llena la JTable
    private void insertarJTable() {
        model.setRowCount(0); // Limpia filas viejas para evitar duplicados

        for (Pais p : contPais.listaPaises) {
            data[0] = p.getIdPais();
            data[1] = p.getNombre();
            data[2] = p.getCodigoISO();
            data[3] = p.getDecrip();

            model.addRow(data); // Agrega la fila completa con las 4 columnas
        }
        jTable1.setModel(model); // Refresca la tabla
    }

    // 1. INSERTAR DATOS
    private void insertarDatos() {
        try {
            int id = Integer.parseInt(jTid.getText().trim());
            String nombre = jTNombre.getText().trim();

            // Validamos con tu excepción personalizada
            Excepciones.validarNombre(nombre, "Pais");

            paisObj = new Pais();
            paisObj.setIdPais(id);
            paisObj.setNombre(nombre);
            paisObj.setCodigoISO(jTCodigoISO.getText().trim());
            paisObj.setDecrip(jTDescripcion.getText().trim());

            if (contPais.insertar(paisObj)) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "País insertado con éxito");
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
        Pais objetoProvisional = new Pais();
        objetoProvisional.setIdPais(id);

        Object resultado = contPais.consultarUno(objetoProvisional);

        if (resultado != null) {
            Pais p = (Pais) resultado;

            jTNombre.setText(p.getNombre());
            jTCodigoISO.setText(p.getCodigoISO());
            jTDescripcion.setText(p.getDecrip());

            JOptionPane.showMessageDialog(rootPane, "País consultado con éxito");
        } else {
            JOptionPane.showMessageDialog(rootPane, "País NO encontrado, inténtelo nuevamente");
        }
    }

    // 3. ACTUALIZAR DATOS
    private void actualizarDatos(int id) {
            try {
            String nuevoNombre = jTNombre.getText().trim();

            // Validamos con tu excepción personalizada
            Excepciones.validarNombre(nuevoNombre, "Pais");

            Pais paisModificado = new Pais();
            paisModificado.setIdPais(id);
            paisModificado.setNombre(nuevoNombre);
            paisModificado.setCodigoISO(jTCodigoISO.getText().trim());
            paisModificado.setDecrip(jTDescripcion.getText().trim());

            Object resultado = contPais.update(paisModificado);

            if (resultado != null) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "País actualizado con éxito.");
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
        Pais objetoProvisional = new Pais();
        objetoProvisional.setIdPais(id);

        boolean borrar = contPais.borrar(objetoProvisional);

        if (borrar) {
            insertarJTable();
            limpiarCampos();
            JOptionPane.showMessageDialog(rootPane, "País eliminado con éxito");
        } else {
            JOptionPane.showMessageDialog(rootPane, "País NO encontrado, inténtelo nuevamente");
        }
    }

    // 5. CONSULTAR TODOS
    private void consultarTodos() {
        contPais.consultarTodos();
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Se han listado todos los países en la tabla.");
    }

    // Método auxiliar para limpiar cajas
    private void limpiarCampos() {
        jTid.setText("");
        jTNombre.setText("");
        jTCodigoISO.setText("");
        jTDescripcion.setText("");
        jTid.requestFocus();
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jLabelDescripcion = new javax.swing.JLabel();
        jLabeliD = new javax.swing.JLabel();
        jLabelNombre = new javax.swing.JLabel();
        jLabelCoodigoISO = new javax.swing.JLabel();
        jLabeListaCiudades = new javax.swing.JLabel();
        jTid = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jTNombre = new javax.swing.JTextField();
        jTCodigoISO = new javax.swing.JTextField();
        jTDescripcion = new javax.swing.JTextField();
        jBinsertarButton = new javax.swing.JButton();
        jBborrarButton = new javax.swing.JButton();
        jBConsultariDButton = new javax.swing.JButton();
        jBConsultarTodosButton = new javax.swing.JButton();
        jBActualizarButton = new javax.swing.JButton();
        jButtonMergeSort = new javax.swing.JButton();
        jButtonQuickSort = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();

        jButton1.setText("jButton1");

        jLabelDescripcion.setText("Descripcion");

        jLabeliD.setText("ID");

        jLabelNombre.setText("Nombre");

        jLabelCoodigoISO.setText("Codigo ISO");

        jLabeListaCiudades.setText("Lista Ciudades");

        jTid.setText("0");
        jTid.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTidFocusLost(evt);
            }
        });
        jTid.addActionListener(this::jTidActionPerformed);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Código ISO", "Descripción"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jTNombre.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTNombreFocusLost(evt);
            }
        });
        jTNombre.addActionListener(this::jTNombreActionPerformed);

        jTCodigoISO.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTCodigoISOFocusLost(evt);
            }
        });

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

        jButtonMergeSort.setText("MergeSort");
        jButtonMergeSort.addActionListener(this::jButtonMergeSortActionPerformed);

        jButtonQuickSort.setText("QuickSort");
        jButtonQuickSort.addActionListener(this::jButtonQuickSortActionPerformed);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Brasilia", "Bogotá", "Buenos Aires" }));
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 418, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jBActualizarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jBborrarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jBConsultarTodosButton, javax.swing.GroupLayout.DEFAULT_SIZE, 172, Short.MAX_VALUE)
                                    .addComponent(jBConsultariDButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(jScrollPane1))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabelNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabeliD, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(62, 62, 62)
                                .addComponent(jTid, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelCoodigoISO, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabelDescripcion)
                                    .addComponent(jLabeListaCiudades))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTCodigoISO, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jButtonMergeSort, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE)
                                .addComponent(jButtonQuickSort, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jBinsertarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(67, 67, 67))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabeliD)
                            .addComponent(jTid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBborrarButton))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabelNombre)
                                    .addComponent(jTNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jBConsultariDButton)
                                .addGap(7, 7, 7)
                                .addComponent(jBConsultarTodosButton)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabelCoodigoISO)
                                    .addComponent(jTCodigoISO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(jBActualizarButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButtonMergeSort)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelDescripcion)
                            .addComponent(jTDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButtonQuickSort)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabeListaCiudades)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBinsertarButton))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTNombreActionPerformed

    private void jBborrarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBborrarButtonActionPerformed
        // TODO add your handling code here:
        try {
        int idABorrar = Integer.parseInt(jTid.getText().trim());
        borrarDatos(idABorrar);
         } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(rootPane, "¡Error! Debes ingresar un número válido en el campo ID.");
           }
    }//GEN-LAST:event_jBborrarButtonActionPerformed

    private void jBConsultariDButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultariDButtonActionPerformed
        // TODO add your handling code here:
        try {
        int idABuscar = Integer.parseInt(jTid.getText().trim());
        consultarID(idABuscar);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "¡Error! Debes ingresar un número válido en el campo ID.");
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
                JOptionPane.showMessageDialog(rootPane, "Por favor, ingrese un número de ID válido para poder actualizar.");
            }

    }//GEN-LAST:event_jBActualizarButtonActionPerformed

    private void jTidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTidActionPerformed

    private void jButtonMergeSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonMergeSortActionPerformed
        // TODO add your handling code here:
        if (contPais.listaPaises.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "No hay países registrados para ordenar.");
            return;
        }
        contPais.mergeSort(0, contPais.listaPaises.size() - 1, false);
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Países ordenados exitosamente usando MergeSort.");
        
    }//GEN-LAST:event_jButtonMergeSortActionPerformed

    private void jButtonQuickSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuickSortActionPerformed
        // TODO add your handling code here:
        if (contPais.listaPaises.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "No hay países registrados para ordenar.");
            return;
        }
        contPais.quickSort(0, contPais.listaPaises.size() - 1, true);
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Países ordenados exitosamente usando QuickSort.");
    }//GEN-LAST:event_jButtonQuickSortActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jBinsertarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBinsertarButtonActionPerformed
        // TODO add your handling code here:
        insertarDatos();
    }//GEN-LAST:event_jBinsertarButtonActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int fila = jTable1.getSelectedRow();
        if (fila != -1) {
            int idSel = Integer.parseInt(model.getValueAt(fila, 0).toString());
            jTid.setText(String.valueOf(idSel));

            Pais paisAux = new Pais();
            paisAux.setIdPais(idSel);
            Pais paisEncontrado = (Pais) contPais.consultarUno(paisAux);

            if (paisEncontrado != null) {
                jTNombre.setText(paisEncontrado.getNombre());
                jTCodigoISO.setText(paisEncontrado.getCodigoISO());
                jTDescripcion.setText(paisEncontrado.getDecrip());
            }
        }
    }//GEN-LAST:event_jTable1MouseClicked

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
            Excepciones.validarNombre(texto, "Pais");
        } catch (Excepciones.NombreInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Nombre inválido", JOptionPane.ERROR_MESSAGE);
            jTNombre.setText("");
            jTNombre.requestFocus();
        }
    }//GEN-LAST:event_jTNombreFocusLost

    private void jTCodigoISOFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTCodigoISOFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_jTCodigoISOFocusLost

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
        java.awt.EventQueue.invokeLater(() -> new PaisGUI().setVisible(true));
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
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButtonMergeSort;
    private javax.swing.JButton jButtonQuickSort;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabeListaCiudades;
    private javax.swing.JLabel jLabelCoodigoISO;
    private javax.swing.JLabel jLabelDescripcion;
    private javax.swing.JLabel jLabelNombre;
    private javax.swing.JLabel jLabeliD;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTCodigoISO;
    private javax.swing.JTextField jTDescripcion;
    private javax.swing.JTextField jTNombre;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTid;
    // End of variables declaration//GEN-END:variables
}