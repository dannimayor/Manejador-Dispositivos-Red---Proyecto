
package vistaGUI;

import controlador.*;
import javax.swing.JButton;
import javax.swing.table.DefaultTableModel;
import modelo.IngenieroSoporte;

/**
 *
 * @author fmont
 */
public class IngenieroSoporteGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(IngenieroSoporteGUI.class.getName());
    
    ControladorIngenieroSoporte controladorIngenieroSoporte; // Asegúrate de que tu controlador se llame así
    IngenieroSoporte ingenieroObj;
    Object[] data = new Object[8]; // Son 8 columnas por los atributos totales
    DefaultTableModel model;

    /**
     * Creates new form IngenieroSoporteGUI
     */
    public IngenieroSoporteGUI() {
        initComponents();
        this.setLocationRelativeTo(null); // Centrar ventana
        
        controladorIngenieroSoporte = new ControladorIngenieroSoporte();
        data = new Object[8];
        model = (DefaultTableModel) jTable1.getModel();
        
        cargarDatosDefecto();
        datosUsuarios();
        insertarJTable();
    }
    private void datosUsuarios(){
        IngenieroSoporte ing = new IngenieroSoporte(13, "Pepito", "Jimenez", "320999999", "pepito@gmail.com", "Tecnico Router", 2000000, "Diurno");
        ing.contrasena = "Ing*1234";
        controladorIngenieroSoporte.insertar(ing);
        IngenieroSoporte ing2 = new IngenieroSoporte(1, "Luis", "Pérez", "3201112233", "luis.perez@empresa.com", "Redes", 2500.0, "Mañana");
        ing.contrasena = "Ing*1233";
        controladorIngenieroSoporte.insertar(ing2);
        IngenieroSoporte u1 = new IngenieroSoporte(101, "Carlos Alberto", "Gomez Ruiz", "3001112201", "carlos.gomez@empresa.com", "Redes", 2800000.0, "Mañana");
        u1.contrasena = "Ing*1001";
        controladorIngenieroSoporte.insertar(u1);

        IngenieroSoporte u2 = new IngenieroSoporte(102, "Laura Sofia", "Martinez Diaz", "3001112202", "laura.martinez@empresa.com", "Servidores", 3200000.0, "Tarde");
        u2.contrasena = "Ing*1002";
        controladorIngenieroSoporte.insertar(u2);

        IngenieroSoporte u3 = new IngenieroSoporte(103, "Andres Felipe", "Torres Lopez", "3001112203", "andres.torres@empresa.com", "Seguridad", 3500000.0, "Noche");
        u3.contrasena = "Ing*1003";
        controladorIngenieroSoporte.insertar(u3);

        IngenieroSoporte u4 = new IngenieroSoporte(104, "Valentina", "Rojas Castro", "3001112204", "valentina.rojas@empresa.com", "Soporte Nivel 2", 2400000.0, "Mañana");
        u4.contrasena = "Ing*1004";
        controladorIngenieroSoporte.insertar(u4);

        IngenieroSoporte u5 = new IngenieroSoporte(105, "Mateo", "Vargas Gil", "3001112205", "mateo.vargas@empresa.com", "Cloud", 3800000.0, "Tarde");
        u5.contrasena = "Ing*1005";
        controladorIngenieroSoporte.insertar(u5);

        IngenieroSoporte u6 = new IngenieroSoporte(106, "Camila Andrea", "Mendoza Ortiz", "3001112206", "camila.mendoza@empresa.com", "Bases de Datos", 3400000.0, "Noche");
        u6.contrasena = "Ing*1006";
        controladorIngenieroSoporte.insertar(u6);

        IngenieroSoporte u7 = new IngenieroSoporte(107, "Sebastian", "Herrera Silva", "3001112207", "sebastian.herrera@empresa.com", "Tecnico Router", 2300000.0, "Mañana");
        u7.contrasena = "Ing*1007";
        controladorIngenieroSoporte.insertar(u7);

        IngenieroSoporte u8 = new IngenieroSoporte(108, "Daniela", "Castro Rios", "3001112208", "daniela.castro@empresa.com", "Virtualizacion", 3100000.0, "Tarde");
        u8.contrasena = "Ing*1008";
        controladorIngenieroSoporte.insertar(u8);

        IngenieroSoporte u9 = new IngenieroSoporte(109, "Julian David", "Navarro Mora", "3001112209", "julian.navarro@empresa.com", "Monitoreo NOC", 2600000.0, "Noche");
        u9.contrasena = "Ing*1009";
        controladorIngenieroSoporte.insertar(u9);

        IngenieroSoporte u10 = new IngenieroSoporte(110, "Natalia", "Pineda Cruz", "3001112210", "natalia.pineda@empresa.com", "Infraestructura", 2950000.0, "Mañana");
        u10.contrasena = "Ing*1010";
        controladorIngenieroSoporte.insertar(u10);
        
    }
    private void cargarDatosDefecto() {
        controladorIngenieroSoporte.insertar(new IngenieroSoporte(2, "Sofía", "Ramírez", "3104445566", "sofia.ramirez@empresa.com", "Servidores", 3000.0, "Tarde"));
    }
    
    private void insertarJTable() {  
        model.setRowCount(0); // Limpiar filas viejas
        for (IngenieroSoporte ing : controladorIngenieroSoporte.arregloIngenieros) {
            data[0] = ing.getId();
            data[1] = ing.getNombre();
            data[2] = ing.getApellido();
            data[3] = ing.getTelefono();
            data[4] = ing.getCorreoCorporativo();
            data[5] = ing.getEspecialidad();
            data[6] = ing.getSalario();
            data[7] = ing.getTurno();
            
            model.addRow(data);
        }
        jTable1.setModel(model);
    }
    
        private void insertarDatos() {
        try {
            int id = Integer.parseInt(jTextField1.getText().trim());
            String nombre = jTextField2.getText().trim();
            String apellido = jTextField3.getText().trim();
            String telefono = jTextField4.getText().trim();
            String correo = jTextField5.getText().trim();
            String especialidad = jTextField6.getText().trim();
            String salarioTexto = jTextField7.getText().trim();

            // Validamos con tus excepciones personalizadas
            Excepciones.validarNombre(nombre, "ingeniero");
            Excepciones.validarNombre(apellido, "apellido");
            Excepciones.validarCorreo(correo);
            Excepciones.validarNumero(salarioTexto, "Salario", true);

            ingenieroObj = new IngenieroSoporte();
            ingenieroObj.setId(id);
            ingenieroObj.setNombre(nombre);
            ingenieroObj.setApellido(apellido);
            ingenieroObj.setTelefono(telefono);
            ingenieroObj.setCorreoCorporativo(correo);
            ingenieroObj.setEspecialidad(especialidad);
            ingenieroObj.setSalario(Double.parseDouble(salarioTexto));
            ingenieroObj.setTurno(String.valueOf(jComboBox.getSelectedItem()).trim());

            if (controladorIngenieroSoporte.insertar(ingenieroObj)) {
                insertarJTable();
                limpiarCampos();
                javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingeniero de soporte registrado con éxito.");
            } else {
                javax.swing.JOptionPane.showMessageDialog(rootPane, "ID repetido, no se puede insertar.");
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "El ID debe ser un número entero válido.");
        } catch (Excepciones.NombreInvalidoException | Excepciones.CorreoInvalidoException | Excepciones.DatoNumericoInvalidoException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Dato inválido", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    
        private void actualizarDatos(int id) {
        try {
            String nombre = jTextField2.getText().trim();
            String apellido = jTextField3.getText().trim();
            String telefono = jTextField4.getText().trim();
            String correo = jTextField5.getText().trim();
            String especialidad = jTextField6.getText().trim();
            String salarioTexto = jTextField7.getText().trim();

            // Validamos con tus excepciones personalizadas
            Excepciones.validarNombre(nombre, "ingeniero");
            Excepciones.validarNombre(apellido, "apellido");
            Excepciones.validarCorreo(correo);
            Excepciones.validarNumero(salarioTexto, "Salario", true);

            IngenieroSoporte ingenieroMod = new IngenieroSoporte();
            ingenieroMod.setId(id);
            ingenieroMod.setNombre(nombre);
            ingenieroMod.setApellido(apellido);
            ingenieroMod.setTelefono(telefono);
            ingenieroMod.setCorreoCorporativo(correo);
            ingenieroMod.setEspecialidad(especialidad);
            ingenieroMod.setSalario(Double.parseDouble(salarioTexto));
            ingenieroMod.setTurno(String.valueOf(jComboBox.getSelectedItem()).trim());

            Object resultado = controladorIngenieroSoporte.update(ingenieroMod);
            if (resultado != null) {
                insertarJTable();
                limpiarCampos();
                javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingeniero de soporte actualizado con éxito.");
            } else {
                javax.swing.JOptionPane.showMessageDialog(rootPane, "No se pudo actualizar. Verifique que el ID exista.");
            }
        } catch (Excepciones.NombreInvalidoException | Excepciones.CorreoInvalidoException | Excepciones.DatoNumericoInvalidoException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Dato inválido", javax.swing.JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Error al actualizar los datos.");
        }
    }

    
    private void borrarDatos(int id) {
        IngenieroSoporte objProvisional = new IngenieroSoporte(id, "", "", "", "", "", 0.0, "");

        if (controladorIngenieroSoporte.borrar(objProvisional)) {
            insertarJTable();
            limpiarCampos();
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingeniero de soporte eliminado con éxito.");
        } else {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingeniero de soporte NO encontrado.");
        }
    }
    
    private void limpiarCampos() {
        jTextField1.setText("0");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField5.setText("");
        jTextField6.setText("");
        jTextField7.setText("0.0");

        
        jComboBox.setSelectedIndex(0); 
    }

    
    private void consultarID(int id) {
        IngenieroSoporte objProvisional = new IngenieroSoporte(id, "", "", "", "", "", 0.0, "");
        Object resultado = controladorIngenieroSoporte.consultarUno(objProvisional);

        if (resultado != null) {
            IngenieroSoporte ing = (IngenieroSoporte) resultado;
            jTextField2.setText(ing.getNombre());
            jTextField3.setText(ing.getApellido());
            jTextField4.setText(ing.getTelefono());
            jTextField5.setText(ing.getCorreoCorporativo());
            jTextField6.setText(ing.getEspecialidad());
            jTextField7.setText(String.valueOf(ing.getSalario()));
            if (ing.getTurno() != null) {
                jComboBox.setSelectedItem(ing.getTurno());
             }

            javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingeniero de soporte encontrado con éxito.");
        } else {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingeniero de soporte NO encontrado.");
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

        jButton3 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField7 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jBInsertar = new javax.swing.JButton();
        jBBorrar = new javax.swing.JButton();
        jBConsultarID = new javax.swing.JButton();
        jBConsultarTodos = new javax.swing.JButton();
        jBActualizar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jComboBox = new javax.swing.JComboBox<>();
        jButtonQuickSort = new javax.swing.JButton();
        jButtonMergeSort = new javax.swing.JButton();

        jButton3.setText("jButton1");

        jButton1.setText("jButton1");

        jLabel1.setText("ID");

        jTextField1.setText("0");
        jTextField1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField1FocusLost(evt);
            }
        });

        jLabel2.setText("Nombre");

        jTextField2.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField2FocusLost(evt);
            }
        });

        jLabel3.setText("Apellido");

        jTextField3.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField3FocusLost(evt);
            }
        });
        jTextField3.addActionListener(this::jTextField3ActionPerformed);

        jLabel4.setText("Teléfono");

        jTextField4.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField4FocusLost(evt);
            }
        });

        jLabel5.setText("Correo Corporativo");

        jTextField5.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField5FocusLost(evt);
            }
        });

        jLabel6.setText("Especialidad");

        jLabel7.setText("Salario");

        jTextField7.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField7FocusLost(evt);
            }
        });

        jLabel8.setText("Turno");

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
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Apellido", "Teléfono", "Correo Corporativo", "Especialidad", "Salario", "Turno"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mañana", "Tarde", "Noche" }));
        jComboBox.addActionListener(this::jComboBoxActionPerformed);

        jButtonQuickSort.setText("QuickSort");
        jButtonQuickSort.addActionListener(this::jButtonQuickSortActionPerformed);

        jButtonMergeSort.setText("MergeSort");
        jButtonMergeSort.addActionListener(this::jButtonMergeSortActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 571, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jBInsertar, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jBBorrar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jBConsultarID, javax.swing.GroupLayout.Alignment.TRAILING)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jBActualizar))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jBConsultarTodos, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jButtonMergeSort, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButtonQuickSort, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))))))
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonMergeSort))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonQuickSort))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(jComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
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
        controladorIngenieroSoporte.consultarTodos();
        insertarJTable();
        javax.swing.JOptionPane.showMessageDialog(rootPane, "Ingenieros listados en la tabla.");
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
            Object turnoFila = model.getValueAt(fila, 7); // Asegúrate de que el 7 sea la columna correcta
            if (turnoFila != null) { 
                // .trim() elimina espacios vacíos que arruinan la coincidencia exacta
                    jComboBox.setSelectedItem(turnoFila.toString().trim()); 
            }

        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jButtonMergeSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonMergeSortActionPerformed
        // TODO add your handling code here:
        if (controladorIngenieroSoporte.arregloIngenieros.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "No hay ingenieros registrados para ordenar.");
            return;
        }
        // Invoca el MergeSort del controlador (pasando índices inicial, final y false para ascendente)
        controladorIngenieroSoporte.mergeSort(0, controladorIngenieroSoporte.arregloIngenieros.size() - 1, false);
        insertarJTable();
        javax.swing.JOptionPane.showMessageDialog(rootPane, "Registros ordenados exitosamente usando MergeSort.");
        
        
    }//GEN-LAST:event_jButtonMergeSortActionPerformed

    private void jButtonQuickSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuickSortActionPerformed
        // TODO add your handling code here:
        if (controladorIngenieroSoporte.arregloIngenieros.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, "No hay ingenieros registrados para ordenar.");
            return;
        }
        // Invoca el QuickSort del controlador (pasando bajo, alto y false para ascendente)
        controladorIngenieroSoporte.quickSort(0, controladorIngenieroSoporte.arregloIngenieros.size() - 1, false);
        insertarJTable();
        javax.swing.JOptionPane.showMessageDialog(rootPane, "Registros ordenados exitosamente usando QuickSort.");
    }//GEN-LAST:event_jButtonQuickSortActionPerformed

    private void jComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxActionPerformed

    private void jTextField1FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField1FocusLost
        // TODO add your handling code here:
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

    private void jTextField2FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField2FocusLost
        // TODO add your handling code here:
        String texto = jTextField2.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarNombre(texto, "ingeniero");
        } catch (Excepciones.NombreInvalidoException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Nombre inválido", javax.swing.JOptionPane.ERROR_MESSAGE);
            jTextField2.setText("");
            jTextField2.requestFocus();
        }
        
    }//GEN-LAST:event_jTextField2FocusLost

    private void jTextField5FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField5FocusLost
        // TODO add your handling code here:
        String texto = jTextField5.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarCorreo(texto);
        } catch (Excepciones.CorreoInvalidoException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Correo inválido", javax.swing.JOptionPane.ERROR_MESSAGE);
            jTextField5.setText("");
            jTextField5.requestFocus();
        } 
    }//GEN-LAST:event_jTextField5FocusLost

    private void jTextField7FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField7FocusLost
        // TODO add your handling code here:
        String texto = jTextField7.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarNumero(texto, "Salario", true);
        } catch (Excepciones.DatoNumericoInvalidoException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Salario inválido", javax.swing.JOptionPane.ERROR_MESSAGE);
            jTextField7.setText("0.0");
            jTextField7.requestFocus();
        }
    }//GEN-LAST:event_jTextField7FocusLost

    private void jTextField3FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField3FocusLost
        // TODO add your handling code here:
         String texto = jTextField3.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarNombre(texto, "apellido");
        } catch (Excepciones.NombreInvalidoException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Apellido inválido", javax.swing.JOptionPane.ERROR_MESSAGE);
            jTextField3.setText("");
            jTextField3.requestFocus();
        }
        
    }//GEN-LAST:event_jTextField3FocusLost

    private void jTextField4FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField4FocusLost
        // TODO add your handling code here:
        String texto = jTextField4.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarNumero(texto, "Teléfono", false);
        } catch (Excepciones.DatoNumericoInvalidoException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Teléfono inválido", javax.swing.JOptionPane.ERROR_MESSAGE);
            jTextField4.setText("");
            jTextField4.requestFocus();
        }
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
        java.awt.EventQueue.invokeLater(() -> new IngenieroSoporteGUI().setVisible(true));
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBActualizar;
    private javax.swing.JButton jBBorrar;
    private javax.swing.JButton jBConsultarID;
    private javax.swing.JButton jBConsultarTodos;
    private javax.swing.JButton jBInsertar;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButtonMergeSort;
    private javax.swing.JButton jButtonQuickSort;
    private javax.swing.JComboBox<String> jComboBox;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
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
