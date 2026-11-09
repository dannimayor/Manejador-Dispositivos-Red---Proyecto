package vistaGUI;

import controlador.ControladorDispRed;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.DispositivosRed;

/**
 *
 * @author Nikol Daniela
 */
public class DispositivosRedGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DispositivosRedGUI.class.getName());
    ControladorDispRed contDR;
    modelo.DispositivosRed dispored;
    Object [] data = new Object[8];
    DefaultTableModel model;

    /**
     * Creates new form DispositivosRedGUI
     */
    public DispositivosRedGUI() {
        initComponents(); //INICIAR COMPONENTES 
        contDR = new ControladorDispRed();
        data = new Object [8];
        model = (DefaultTableModel) jTable1.getModel();
        
        
    }
    private void insertarJTable () {
        model.setRowCount(0); // Limpia filas viejas para evitar duplicados
    
        for (DispositivosRed dr : contDR.arreglodisp) {
            data[0] = dr.getId();
            data[1] = dr.getMarca();
            data[2] = dr.getModelo();
            data[3] = dr.getEstado();
            data[4] = dr.getNumeroSerie();
            data[5] = dr.getConsumoElectrico();
            data[6] = dr.getDireccionIP();
            data[7] = dr.getTipo();

            model.addRow(data); // Agrega la fila completa con las 8 columnas rellenadas
        }
        jTable1.setModel(model); // Refresca la tabla una sola vez al terminar el ciclo
    }
    
    private void consultarID (int id){
        DispositivosRed objetoProvisional = new DispositivosRed();
        objetoProvisional.setId(id);
        Object resultado = contDR.consultarUno(objetoProvisional);
        if (resultado != null){
            DispositivosRed dr =  (DispositivosRed) resultado ;
            jTSerial.setText(dr.getNumeroSerie());
            jTModelo.setText(dr.getModelo());
            jTConsumoelectrico.setText(String.valueOf(dr.getConsumoElectrico())); // Convertir int a String
            jTDireccionIP.setText(dr.getDireccionIP());

            // NOTA: Asegúrate de que el jTNombre corresponda al atributo que manejes en tu modelo
            // jTNombre.setText(dr.getNombre()); 

            // Para los JComboBox, seleccionamos el ítem que coincida con el texto guardado
            jComboBoxMarca.setSelectedItem(dr.getMarca());
            jComboBoxTipo.setSelectedItem(dr.getTipo());
            jCEstado.setSelectedItem(dr.getEstado());

            insertarJTable();JOptionPane.showMessageDialog(rootPane, "Dispositivo consultado con exito con éxito");
            
        } else {
            JOptionPane.showMessageDialog(rootPane, "Dispositivo NO encontrado, inténtelo nuevamente");
            
        }
        
    }
    private void actualizarDatos(int id) {
        // 1. Creamos el objeto donde guardaremos los datos modificados
        DispositivosRed dispModificado = new DispositivosRed();

        // 2. Le asignamos el ID (el cual pasamos por parámetro y no debe cambiar)
        dispModificado.setId(id);

        // 3. Capturamos los nuevos valores desde los componentes de la interfaz
        dispModificado.setNumeroSerie(jTSerial.getText());
        dispModificado.setModelo(jTModelo.getText());
        dispModificado.setDireccionIP(jTDireccionIP.getText());

        // Convertimos el texto del consumo eléctrico a entero de forma segura
        try {
            dispModificado.setConsumoElectrico(Integer.parseInt(jTConsumoelectrico.getText()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "El consumo eléctrico debe ser un número entero válido.");
            return; // Detiene la ejecución si el número es inválido
        }

        // Capturamos las selecciones de los JComboBox
        int indt = jComboBoxTipo.getSelectedIndex();
        dispModificado.setTipo(jComboBoxTipo.getItemAt(indt));

        int indm = jComboBoxMarca.getSelectedIndex();
        dispModificado.setMarca(jComboBoxMarca.getItemAt(indm));

        int ind = jCEstado.getSelectedIndex();
        dispModificado.setEstado(jCEstado.getItemAt(ind));

        // 4. LE ENVIAMOS EL OBJETO COMPLETO AL CONTROLADOR
        Object resultado = contDR.update(dispModificado);

        // 5. Evaluamos la respuesta del controlador
        if (resultado != null) {
            // Si el controlador lo actualizó con éxito, refrescamos la tabla visual
            insertarJTable();
            JOptionPane.showMessageDialog(rootPane, "Dispositivo actualizado con éxito en el sistema.");
        } else {
            JOptionPane.showMessageDialog(rootPane, "No se pudo actualizar. Asegúrese de que el ID exista.");
        }
}

    
  
    
    private void consultarTodos (){
        contDR.consultarTodos();
        insertarJTable();
        // 3. (Opcional) Notifica al usuario en la pantalla que los datos han sido cargados
        JOptionPane.showMessageDialog(rootPane, "Se han listado todos los dispositivos en la tabla.");
        
        
    }
            
    private void borrarDatos (int id){
        DispositivosRed objetoProvisional = new DispositivosRed();
        objetoProvisional.setId(id);
    
        // Ahora le enviamos el OBJETO completo al controlador, no el número entero
        boolean borrar = contDR.borrar(objetoProvisional); 
        if (borrar){
            insertarJTable();JOptionPane.showMessageDialog(rootPane, "Dispositivo eliminado con éxito");
        } else {
            JOptionPane.showMessageDialog(rootPane, "Dispositivo NO encontrado, inténtelo nuevamente");
        }
    }
    private void insertarDatos (){
        dispored = new DispositivosRed();
        
        dispored.setNumeroSerie(jTSerial.getText()); //NUMERO DE SERIE
        
        int indt = jComboBoxTipo.getSelectedIndex(); //TIPO
        dispored.setTipo(jComboBoxTipo.getItemAt(indt)); //TIPO 
        
        
        int indm = jComboBoxMarca.getSelectedIndex(); //MARCA
        dispored.setMarca(jComboBoxMarca.getItemAt(indm)); //MARCA
        
        
        dispored.setConsumoElectrico(Integer.parseInt(jTConsumoelectrico.getText()));
        dispored.setDireccionIP(jTDireccionIP.getText());
        dispored.setModelo(jTModelo.getText());
        dispored.setId(Integer.parseInt(jTid.getText())); //ACÁ HICIMOS UN CASTING
        
        
        
        
        int ind = jCEstado.getSelectedIndex(); //AVERIGUAR ESTO
        dispored.setEstado(jCEstado.getItemAt(ind)); //
        if (contDR.insertar(this.dispored)){
            insertarJTable();
            JOptionPane.showMessageDialog(rootPane, "Dispositivo insertado con exito");
            
        } else{
            JOptionPane.showMessageDialog(rootPane, "Id repetido, no se puede instertar");   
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

        jLabel8 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jTSerial = new javax.swing.JTextField();
        jTNombre = new javax.swing.JTextField();
        jTModelo = new javax.swing.JTextField();
        jTid = new javax.swing.JTextField();
        jTConsumoelectrico = new javax.swing.JTextField();
        jTDireccionIP = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jCEstado = new javax.swing.JComboBox<>();
        jBborrarButton = new javax.swing.JButton();
        jBConsultariDButton = new javax.swing.JButton();
        jBConsultarTodosButton = new javax.swing.JButton();
        jBActualizarButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jComboBoxTipo = new javax.swing.JComboBox<>();
        jComboBoxMarca = new javax.swing.JComboBox<>();
        jButtonMergeSort = new javax.swing.JButton();
        jButtonQuickSort = new javax.swing.JButton();

        jLabel8.setText("jLabel8");

        jLabel11.setText("Tipo");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 153, 255));
        jLabel1.setText("Manejador de Dispositivos de Red");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Serial ");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Nombre  ");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Modelo");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Marca");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("ID");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Consumo Eléctrico");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Estado");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("Direccion IP");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setText("Tipo");

        jTSerial.setText("0");
        jTSerial.addActionListener(this::jTSerialActionPerformed);

        jTid.setText("0");

        jTConsumoelectrico.addActionListener(this::jTConsumoelectricoActionPerformed);

        jTDireccionIP.addActionListener(this::jTDireccionIPActionPerformed);

        jButton1.setText("Insertar");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jCEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Inactivo" }));
        jCEstado.addActionListener(this::jCEstadoActionPerformed);

        jBborrarButton.setText("Borrar");
        jBborrarButton.addActionListener(this::jBborrarButtonActionPerformed);

        jBConsultariDButton.setText("Consultar iD");
        jBConsultariDButton.addActionListener(this::jBConsultariDButtonActionPerformed);

        jBConsultarTodosButton.setText("Consultar todos");
        jBConsultarTodosButton.addActionListener(this::jBConsultarTodosButtonActionPerformed);

        jBActualizarButton.setText("Actualizar");
        jBActualizarButton.addActionListener(this::jBActualizarButtonActionPerformed);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Marca", "Modelo", "Estado", "Serial", "Consumo Electrico", "Dir IP", "Tipo"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jComboBoxTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Router", "Switch", "Módem", "Brouter", "Hub" }));
        jComboBoxTipo.addActionListener(this::jComboBoxTipoActionPerformed);

        jComboBoxMarca.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Huawei", "Cisco", "TP-Link", "Dell", "Ubiquiti" }));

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
                        .addGap(115, 115, 115)
                        .addComponent(jLabel1)
                        .addGap(317, 317, 317)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jLabel6)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jTid, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jLabel4)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jTModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jLabel5)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jComboBoxMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jTSerial, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                .addComponent(jLabel7)
                                                .addGap(18, 18, 18))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel9)
                                                .addGap(98, 98, 98)))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jCEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jTConsumoelectrico, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel10)
                                        .addComponent(jLabel12))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jComboBoxTipo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jTDireccionIP, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(1, 1, 1))))
                        .addGap(611, 611, 611)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jBConsultariDButton, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(34, 34, 34))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 83, Short.MAX_VALUE)
                                    .addComponent(jBborrarButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(82, 82, 82))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jButtonQuickSort, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButtonMergeSort, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jBActualizarButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jBConsultarTodosButton, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(44, 44, 44))))))
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(jButton1)
                        .addGap(18, 18, 18)
                        .addComponent(jBborrarButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jBConsultariDButton)
                        .addGap(18, 18, 18)
                        .addComponent(jBConsultarTodosButton)
                        .addGap(18, 18, 18)
                        .addComponent(jBActualizarButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButtonMergeSort)
                        .addGap(10, 10, 10)
                        .addComponent(jButtonQuickSort))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jTSerial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jTNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addComponent(jComboBoxMarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jTModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jTid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jTConsumoelectrico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jCEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(44, 44, 44)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jTDireccionIP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addComponent(jComboBoxTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 177, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTSerialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTSerialActionPerformed
        // TODO add your handling code here: // LO QUE HACE ESTO ES DISPARAR PARA QUE SE EJECUTE ESTAS INSTRUCCIONES
       

    }//GEN-LAST:event_jTSerialActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
         insertarDatos();
        contDR.consultarTodos();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTConsumoelectricoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTConsumoelectricoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTConsumoelectricoActionPerformed

    private void jCEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCEstadoActionPerformed

    private void jBConsultariDButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultariDButtonActionPerformed
        // TODO add your handling code here:
        try {
            int idABuscar = Integer.parseInt(jTid.getText());
            consultarID (idABuscar);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "¡Error! Debes ingresar un número válido en el campo ID.");
        }
    }//GEN-LAST:event_jBConsultariDButtonActionPerformed

    private void jBConsultarTodosButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBConsultarTodosButtonActionPerformed
        // TODO add your handling code here:
        consultarTodos ();
    }//GEN-LAST:event_jBConsultarTodosButtonActionPerformed

    private void jComboBoxTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxTipoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxTipoActionPerformed

    private void jTDireccionIPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTDireccionIPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTDireccionIPActionPerformed

    private void jBActualizarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBActualizarButtonActionPerformed
        // TODO add your handling code here:
        try {
            int idAActualizar = Integer.parseInt(jTid.getText());
            actualizarDatos(idAActualizar);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "Por favor, ingrese un número de ID válido para poder actualizar.");
            }
    }//GEN-LAST:event_jBActualizarButtonActionPerformed

    private void jBborrarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBborrarButtonActionPerformed
        // TODO add your handling code here:
        try {
    // 1. INTENTAMOS convertir el texto a número
            int idABorrar = Integer.parseInt(jTid.getText());
    
    // Si la conversión funciona, continúa con el borrado normalmente
            borrarDatos(idABorrar);

        } catch (NumberFormatException e) {
    // 2. Si el usuario escribió letras o lo dejó vacío, Java salta DIRECTO a este bloque
    // "e" es una variable que guarda la información detallada del error.
    
    // Aquí controlas la situación avisándole amablemente al usuario
                JOptionPane.showMessageDialog(rootPane, "¡Error! Debes ingresar un número válido en el campo ID.");
}

    }//GEN-LAST:event_jBborrarButtonActionPerformed

    private void jButtonMergeSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonMergeSortActionPerformed
        // TODO add your handling code here:
        if (contDR.arreglodisp.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "No hay dispositivos registrados para ordenar.");
            return;
        }
        contDR.mergeSort(0, contDR.arreglodisp.size() - 1, false);
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Dispositivos ordenados exitosamente usando MergeSort.");
    }//GEN-LAST:event_jButtonMergeSortActionPerformed

    private void jButtonQuickSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuickSortActionPerformed
        // TODO add your handling code here:
        if (contDR.arreglodisp.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "No hay dispositivos registrados para ordenar.");
            return;
        }
        contDR.quickSort(0, contDR.arreglodisp.size() - 1, false);
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Dispositivos ordenados exitosamente usando QuickSort.");
    }//GEN-LAST:event_jButtonQuickSortActionPerformed

    public JButton getjBActualizarButton() {
        return jBActualizarButton;
    }

    public void setjBActualizarButton(JButton jBActualizarButton) {
        this.jBActualizarButton = jBActualizarButton;
    }

    public JButton getjBborrarButton() {
        return jBborrarButton;
    }

    public void setjBborrarButton(JButton jBborrarButton) {
        this.jBborrarButton = jBborrarButton;
    }

    public JButton getjButton1() {
        return jButton1;
    }

    public void setjButton1(JButton jButton1) {
        this.jButton1 = jButton1;
    }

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
        java.awt.EventQueue.invokeLater(() -> new DispositivosRedGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBActualizarButton;
    private javax.swing.JButton jBConsultarTodosButton;
    private javax.swing.JButton jBConsultariDButton;
    private javax.swing.JButton jBborrarButton;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButtonMergeSort;
    private javax.swing.JButton jButtonQuickSort;
    private javax.swing.JComboBox<String> jCEstado;
    private javax.swing.JComboBox<String> jComboBoxMarca;
    private javax.swing.JComboBox<String> jComboBoxTipo;
    public javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTConsumoelectrico;
    private javax.swing.JTextField jTDireccionIP;
    private javax.swing.JTextField jTModelo;
    private javax.swing.JTextField jTNombre;
    private javax.swing.JTextField jTSerial;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTid;
    // End of variables declaration//GEN-END:variables
}
