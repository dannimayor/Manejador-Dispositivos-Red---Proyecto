/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vistaGUI;

import controlador.ControladorGerenteIT;
import controlador.Excepciones;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.GerenteIT;

/**
 *
 * @author fmont
 */
public class GerenteITGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GerenteITGUI.class.getName());
    
    ControladorGerenteIT controlGerente;
    GerenteIT gerenteObj;
    Object[] data = new Object[7];
    DefaultTableModel model;

    /**
     * Creates new form GerenteITGUI
     */
    public GerenteITGUI() {
        initComponents();
        this.setLocationRelativeTo(null); // Centrar ventana
        
        controlGerente = new ControladorGerenteIT();
        data = new Object[7];
        model = (DefaultTableModel) jTable1.getModel();
        
        cargarDatosDefecto();
        insertarJTable();
        solicitarIdYBorrar();
    }
    
    private void cargarDatosDefecto() {
        GerenteIT g1 = new GerenteIT(1, "Carlos", "Gómez", "3001234567", "carlos@empresa.com", "Alto", "123");
        GerenteIT g2 = new GerenteIT(2, "Ana", "Martínez", "3109876543", "ana@empresa.com", "Medio", "456");
        GerenteIT g3 = new GerenteIT(3, "Luis", "Pérez", "3201112233", "luis@empresa.com", "Bajo", "789");
        GerenteIT g4 = new GerenteIT(4, "Sofía", "Rodríguez", "3154445566", "sofia@empresa.com", "Alto", "321");
        GerenteIT g5 = new GerenteIT(5, "Jorge", "Hernández", "3017778899", "jorge@empresa.com", "Medio", "654");
        GerenteIT g6 = new GerenteIT(6, "Valentina", "López", "3122223344", "valentina@empresa.com", "Alto", "987");
        GerenteIT g7 = new GerenteIT(7, "Andrés", "Castro", "3185556677", "andres@empresa.com", "Bajo", "147");
        GerenteIT g8 = new GerenteIT(8, "Camila", "Vargas", "3058889900", "camila@empresa.com", "Medio", "258");
        GerenteIT g9 = new GerenteIT(9, "Mateo", "Morales", "3143334455", "mateo@empresa.com", "Alto", "369");
        GerenteIT g10 = new GerenteIT(10, "Isabella", "Ramírez", "3176667788", "isabella@empresa.com", "Bajo", "741");

        // 2. Almacenarlos en el controlador (validando que no se creen repetidos)
        controlGerente.insertar(g1);
        controlGerente.insertar(g2);
        controlGerente.insertar(g3);
        controlGerente.insertar(g4);
        controlGerente.insertar(g5);
        controlGerente.insertar(g6);
        controlGerente.insertar(g7);
        controlGerente.insertar(g8);
        controlGerente.insertar(g9);
        controlGerente.insertar(g10);
    }
    
    private void insertarJTable() {  
        model.setRowCount(0); // Limpiar filas viejas
       for (GerenteIT g : controlGerente.getArregloGerentes()) { // Ajusta el getter si en tu controlador se llama diferente (ej: getListaGerentes)
            data[0] = g.getId();
            data[1] = g.getNombre();
            data[2] = g.getApellido();
            data[3] = g.getTelefono();
            data[4] = g.getCorreoCorporativo();
            data[5] = g.getNivelAcceso();
            data[6] = g.getContrasena();
            
            model.addRow(data);
        }
        jTable1.setModel(model);
    }
    //BORRAR // BORRAR
    private void solicitarIdYBorrar() {
    try {
        String input = javax.swing.JOptionPane.showInputDialog(rootPane, "Ingrese el ID del registro que desea borrar:");
        if (input != null && !input.trim().isEmpty()) {
            int idBuscado = Integer.parseInt(input.trim());
            
            // Objeto provisional para que la búsqueda binaria y el borrado lo encuentren
            GerenteIT provisional = new GerenteIT(idBuscado, "", "", "", "", "", "");
            
            boolean eliminado = controlGerente.borrar(provisional);
            
            if (eliminado) {
                javax.swing.JOptionPane.showMessageDialog(rootPane, "¡Registro borrado con éxito!");
                insertarJTable(); // Actualiza la tabla inmediatamente
            } else {
                javax.swing.JOptionPane.showMessageDialog(rootPane, "No se encontró ningún registro con el ID ingresado.");
            }
        }
    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(rootPane, "Por favor, ingrese un número entero válido.");
    }
}
    
    private void insertarDatos() {
        try {
            gerenteObj = new GerenteIT();
            gerenteObj.setId(Integer.parseInt(jTextField1.getText().trim()));
            gerenteObj.setNombre(jTextField2.getText().trim());
            gerenteObj.setApellido(jTextField3.getText().trim());
            gerenteObj.setTelefono(jTextField4.getText().trim());
            gerenteObj.setCorreoCorporativo(jTextField5.getText().trim());
            gerenteObj.setNivelAcceso(jTextField6.getText().trim());
            gerenteObj.setContrasena(jTextField7.getText().trim());

            if (controlGerente.insertar(gerenteObj)) {
                insertarJTable();
                limpiarCampos();
                javax.swing.JOptionPane.showMessageDialog(rootPane, "Gerente de IT registrado con éxito.");
            } else {
                javax.swing.JOptionPane.showMessageDialog(rootPane, "ID repetido, no se puede insertar.");
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "El ID debe ser un número entero válido.");
        }
    }
    
    private void consultarID(int id) {
        GerenteIT objProvisional = new GerenteIT(id, "", "", "", "", "", "");
        Object resultado = controlGerente.consultarUno(objProvisional);

        if (resultado != null) {
            GerenteIT g = (GerenteIT) resultado;
            jTextField2.setText(g.getNombre());
            jTextField3.setText(g.getApellido());
            jTextField4.setText(g.getTelefono());
            jTextField5.setText(g.getCorreoCorporativo());
            jTextField6.setText(g.getNivelAcceso());
            jTextField7.setText(g.getContrasena());
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Gerente de IT encontrado con éxito.");
        } else {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Gerente de IT NO encontrado.");
        }
    }
    
    private void actualizarDatos(int id) {
        try {
            GerenteIT gerenteMod = new GerenteIT();
            gerenteMod.setId(id);
            gerenteMod.setNombre(jTextField2.getText().trim());
            gerenteMod.setApellido(jTextField3.getText().trim());
            gerenteMod.setTelefono(jTextField4.getText().trim());
            gerenteMod.setCorreoCorporativo(jTextField5.getText().trim());
            gerenteMod.setNivelAcceso(jTextField6.getText().trim());
            gerenteMod.setContrasena(jTextField7.getText().trim());

            Object resultado = controlGerente.update(gerenteMod);
            if (resultado != null) {
                insertarJTable();
                limpiarCampos();
                javax.swing.JOptionPane.showMessageDialog(rootPane, "Gerente de IT actualizado con éxito.");
            } else {
                javax.swing.JOptionPane.showMessageDialog(rootPane, "No se pudo actualizar. Verifique que el ID exista.");
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingrese valores válidos.");
        }
    }
    
    
    private void borrarDatos(int id) {
        GerenteIT objProvisional = new GerenteIT(id, "", "", "", "", "", "");

        if (controlGerente.borrar(objProvisional)) {
            insertarJTable();
            limpiarCampos();
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Gerente de IT eliminado con éxito.");
        } else {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Gerente de IT NO encontrado.");
        }
    }
    
    private void limpiarCampos() {
        jTextField1.setText("0");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField5.setText("");
        jTextField6.setText("");
        jTextField7.setText("");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton4 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField7 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jBInsertar = new javax.swing.JButton();
        jBBorrar = new javax.swing.JButton();
        jBConsultarID = new javax.swing.JButton();
        jBConsultarTodos = new javax.swing.JButton();
        jBActualizar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButtonMergeSort = new javax.swing.JButton();
        jButtonQuickSort = new javax.swing.JButton();

        jButton4.setText("jButton1");

        jButton6.setText("jButton1");

        jLabel1.setText("ID");

        jTextField1.setText("0");
        jTextField1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField1FocusLost(evt);
            }
        });
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        jTextField2.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField2FocusLost(evt);
            }
        });

        jLabel2.setText("Nombre");

        jTextField3.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField3FocusLost(evt);
            }
        });

        jLabel3.setText("Apellido");

        jTextField4.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField4FocusLost(evt);
            }
        });
        jTextField4.addActionListener(this::jTextField4ActionPerformed);

        jLabel4.setText("Telefono");

        jLabel5.setText("Correo");

        jLabel6.setText("Nivel Acceso");

        jLabel7.setText("Contraseña");

        jBInsertar.setText("Insertar");
        jBInsertar.addActionListener(this::jBInsertarActionPerformed);

        jBBorrar.setText("Borrar");
        jBBorrar.addActionListener(this::jBBorrarActionPerformed);

        jBConsultarID.setText("Consultar ID");
        jBConsultarID.addActionListener(this::jBConsultarIDActionPerformed);

        jBConsultarTodos.setText("Consultar Todos");
        jBConsultarTodos.addActionListener(this::jBConsultarTodosActionPerformed);

        jBActualizar.setText("Actualizar");
        jBActualizar.addActionListener(this::jBActualizarActionPerformed);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Apellido", "Telefono", "Correo", "Nivel Acceso", "Contraseña"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 580, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(76, 76, 76)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(72, 72, 72)
                                .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(83, 83, 83)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(42, 42, 42)
                                .addComponent(jBInsertar, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jBConsultarTodos)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(42, 42, 42)
                                .addComponent(jBBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addComponent(jBConsultarID))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(35, 35, 35)
                                .addComponent(jBActualizar))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(83, 83, 83)
                                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButtonQuickSort, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonMergeSort, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBInsertar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBBorrar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBConsultarID))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBConsultarTodos))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBActualizar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonMergeSort))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButtonQuickSort)))
                .addGap(19, 19, 19)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jBInsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBInsertarActionPerformed
        // TODO add your handling code here:
        insertarDatos();
    }//GEN-LAST:event_jBInsertarActionPerformed

    private void jBBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBBorrarActionPerformed
        // TODO add your handling code here:
        try {
            borrarDatos(Integer.parseInt(jTextField1.getText().trim()));
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingrese un ID válido.");
        }
    }//GEN-LAST:event_jBBorrarActionPerformed

    private void jBConsultarIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultarIDActionPerformed
        // TODO add your handling code here:
        try {
            consultarID(Integer.parseInt(jTextField1.getText().trim()));
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingrese un ID válido.");
        }
    }//GEN-LAST:event_jBConsultarIDActionPerformed

    private void jBConsultarTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultarTodosActionPerformed
        // TODO add your handling code here:
        controlGerente.consultarTodos();
        insertarJTable();
        javax.swing.JOptionPane.showMessageDialog(rootPane, "Gerentes listados en la tabla.");
    }//GEN-LAST:event_jBConsultarTodosActionPerformed

    private void jBActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBActualizarActionPerformed
        // TODO add your handling code here:
        try {
            actualizarDatos(Integer.parseInt(jTextField1.getText().trim()));
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingrese un ID válido.");
        }
    }//GEN-LAST:event_jBActualizarActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int fila = jTable1.getSelectedRow();
        if (fila != -1) {
            jTextField1.setText(model.getValueAt(fila, 0).toString());
            jTextField2.setText(model.getValueAt(fila, 1).toString());
            jTextField3.setText(model.getValueAt(fila, 2).toString());
            jTextField4.setText(model.getValueAt(fila, 3).toString());
            jTextField5.setText(model.getValueAt(fila, 4).toString());
            jTextField6.setText(model.getValueAt(fila, 5).toString());
            jTextField7.setText(model.getValueAt(fila, 6).toString());
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButtonMergeSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonMergeSortActionPerformed
        // TODO add your handling code here:
        if (controlGerente.arregloGerentes.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "No hay gerentes registrados para ordenar.");
            return;
        }
        // Llama a mergeSort (izquierda, derecha, ascendente=false)
        controlGerente.mergeSort(0, controlGerente.arregloGerentes.size() - 1, true);
        insertarJTable();
        javax.swing.JOptionPane.showMessageDialog(rootPane, "Gerentes ordenados exitosamente usando MergeSort.");
    }//GEN-LAST:event_jButtonMergeSortActionPerformed

    private void jButtonQuickSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuickSortActionPerformed
        // TODO add your handling code here:
        if (controlGerente.arregloGerentes.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "No hay gerentes registrados para ordenar.");
            return;
        }
        // Llama a quickSort (bajo, alto, descendente=false)
        controlGerente.quickSort(0, controlGerente.arregloGerentes.size() - 1, false);
        insertarJTable();
        javax.swing.JOptionPane.showMessageDialog(rootPane, "Gerentes ordenados exitosamente usando QuickSort.");
    }//GEN-LAST:event_jButtonQuickSortActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void jTextField1FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField1FocusLost
        // TODO add your handling code here:}
        String texto = jTextField1.getText().trim();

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
            jTextField1.setText("0");
            
            // Devuelve el cursor obligatoriamente al campo del ID
            jTextField1.requestFocus();
        }
    }//GEN-LAST:event_jTextField1FocusLost

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jTextField2FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField2FocusLost
        // TODO add your handling code here:
        String texto = jTextField2.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarNombre(texto, "DataCenter");
        } catch (Excepciones.NombreInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Nombre inválido", JOptionPane.ERROR_MESSAGE);
            jTextField2.setText("");
            jTextField2.requestFocus();
        }
    }//GEN-LAST:event_jTextField2FocusLost

    private void jTextField3FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField3FocusLost
        // TODO add your handling code here:
        String texto = jTextField3.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarNombre(texto, "DataCenter");
        } catch (Excepciones.NombreInvalidoException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Nombre inválido", JOptionPane.ERROR_MESSAGE);
            jTextField3.setText("");
            jTextField3.requestFocus();
        }
    }//GEN-LAST:event_jTextField3FocusLost

    private void jTextField4FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField4FocusLost
        // TODO add your handling code here:
        
    }//GEN-LAST:event_jTextField4FocusLost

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
        java.awt.EventQueue.invokeLater(() -> new GerenteITGUI().setVisible(true));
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

    public JButton getjBInsertar() {
        return jBInsertar;
    }

    public void setjBInsertar(JButton jBInsertar) {
        this.jBInsertar = jBInsertar;
    }

    public JButton getjButton4() {
        return jButton4;
    }

    public void setjButton4(JButton jButton4) {
        this.jButton4 = jButton4;
    }

    public JButton getjButton6() {
        return jButton6;
    }

    public void setjButton6(JButton jButton6) {
        this.jButton6 = jButton6;
    }
   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBActualizar;
    private javax.swing.JButton jBBorrar;
    private javax.swing.JButton jBConsultarID;
    private javax.swing.JButton jBConsultarTodos;
    private javax.swing.JButton jBInsertar;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButtonMergeSort;
    private javax.swing.JButton jButtonQuickSort;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    // End of variables declaration//GEN-END:variables
}
