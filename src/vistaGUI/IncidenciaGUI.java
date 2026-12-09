/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vistaGUI;

import controlador.ControladorIncidencia;
import controlador.Excepciones;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Incidencia;

/**
 *
 * @author Nikol Daniela
 */
public class IncidenciaGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(IncidenciaGUI.class.getName());
    ControladorIncidencia contInc;
    Incidencia incidenciaObj;
    Object[] data = new Object[8];
    DefaultTableModel model;

    /**
     * Creates new form IncidenciaGUI
     */
    public IncidenciaGUI() {
        initComponents();
         contInc = new ControladorIncidencia();
         data = new Object[8];
         model = (DefaultTableModel) jTable.getModel();
         insertarDatosDefecto();
         insertarJTable();
    }
    private void insertarDatosDefecto() {
        contInc.insertar(new Incidencia(1, "ERR-500", "Fallo de conexión en Switch", "Crítico", "19/10/2026", "ABIERTA", 10, 101));
        contInc.insertar(new Incidencia(2, "ERR-404", "Router inaccesible", "Medio", "18/10/2026", "EN_PROCESO", 12, 102));
        contInc.insertar(new Incidencia(3, "ERR-503", "Servicio de autenticación no disponible", "Crítico", "17/10/2026", "CERRADA", 11, 103));
        contInc.insertar(new Incidencia(4, "ERR-408", "Tiempo de espera agotado en enlace WAN", "Alto", "16/10/2026", "ABIERTA", 14, 104));
        contInc.insertar(new Incidencia(5, "ERR-429", "Saturación de peticiones en puerta de enlace", "Medio", "15/10/2026", "EN_PROCESO", 10, 105));
        contInc.insertar(new Incidencia(6, "ERR-502", "Respuesta inválida del servidor proxy", "Alto", "14/10/2026", "ABIERTA", 15, 106));
        contInc.insertar(new Incidencia(7, "ERR-401", "Error de credenciales en punto de acceso Wi-Fi", "Bajo", "13/10/2026", "CERRADA", 12, 107));
        contInc.insertar(new Incidencia(8, "ERR-504", "Enlace troncal sin respuesta en piso 3", "Crítico", "12/10/2026", "EN_PROCESO", 13, 108));
        contInc.insertar(new Incidencia(9, "ERR-403", "Bloqueo de puerto en firewall perimetral", "Medio", "11/10/2026", "ABIERTA", 11, 109));
        contInc.insertar(new Incidencia(10, "ERR-500", "Caída intermitente en servidor de respaldo", "Alto", "10/10/2026", "CERRADA", 14, 110));
    }
    // Llenar la JTable recorriendo la lista del controlador
    private void insertarJTable() {
        model.setRowCount(0); // Limpia filas viejas para evitar duplicados

        for (Incidencia inc : contInc.arregloIncidencias) {
            data[0] = inc.getId();
            data[1] = inc.getCodigoError();
            data[2] = inc.getDescripcionFalla();
            data[3] = inc.getNivelSeveridad();
            data[4] = inc.getFecha();
            data[5] = inc.getEstado();
            data[6] = inc.getIdDispositivoAfectado();
            data[7] = inc.getIdIngenieroAtendio();

            model.addRow(data); // Agrega la fila con las 8 columnas
        }
        jTable.setModel(model);
    }
        private void insertarDatos() {
        try {
            int id = Integer.parseInt(jTid.getText().trim());
            String codigoError = jTCodigoError.getText().trim();
            String descripcion = jTDescripcionFalla.getText().trim();
            String fecha = jTFecha.getText().trim();
            int idDispositivo = Integer.parseInt(jTIdDispositivo.getText().trim());
            int idIngeniero = Integer.parseInt(jTIdIngeniero.getText().trim());

            // Validamos la fecha estricta DD/MM/AAAA con tu excepción personalizada
            Excepciones.validarFecha(fecha);

            incidenciaObj = new Incidencia();
            incidenciaObj.setId(id);
            incidenciaObj.setCodigoError(codigoError);
            incidenciaObj.setDescripcionFalla(descripcion);
            incidenciaObj.setFecha(fecha);
            incidenciaObj.setIdDispositivoAfectado(idDispositivo);
            incidenciaObj.setIdIngenieroAtendio(idIngeniero);

            // ComboBoxes
            int indSev = jCBSeveridad.getSelectedIndex();
            incidenciaObj.setNivelSeveridad(jCBSeveridad.getItemAt(indSev));

            int indEst = jCBEstado.getSelectedIndex();
            incidenciaObj.setEstado(jCBEstado.getItemAt(indEst));

            if (contInc.insertar(incidenciaObj)) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "Incidencia insertada con éxito");
            } else {
                JOptionPane.showMessageDialog(rootPane, "ID repetido, no se puede insertar");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "Los campos ID, ID Dispositivo e ID Ingeniero deben ser números enteros.");
        } catch (Excepciones.FechaInvalidaException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Fecha inválida", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 2. CONSULTAR POR ID
    private void consultarID(int id) {
        Incidencia objetoProvisional = new Incidencia();
        objetoProvisional.setId(id);

        Object resultado = contInc.consultarUno(objetoProvisional);

        if (resultado != null) {
            Incidencia inc = (Incidencia) resultado;

            jTCodigoError.setText(inc.getCodigoError());
            jTDescripcionFalla.setText(inc.getDescripcionFalla());
            jTFecha.setText(inc.getFecha());
            jTIdDispositivo.setText(String.valueOf(inc.getIdDispositivoAfectado()));
            jTIdIngeniero.setText(String.valueOf(inc.getIdIngenieroAtendio()));

            // Seleccionar ítems de los ComboBoxes
            jCBSeveridad.setSelectedItem(inc.getNivelSeveridad());
            jCBEstado.setSelectedItem(inc.getEstado());

            JOptionPane.showMessageDialog(rootPane, "Incidencia consultada con éxito");
        } else {
            JOptionPane.showMessageDialog(rootPane, "Incidencia NO encontrada, inténtelo nuevamente");
        }
    }
    // 3. ACTUALIZAR DATOS
        private void actualizarDatos(int id) {
        try {
            String codigoError = jTCodigoError.getText().trim();
            String descripcion = jTDescripcionFalla.getText().trim();
            String fecha = jTFecha.getText().trim();
            int idDispositivo = Integer.parseInt(jTIdDispositivo.getText().trim());
            int idIngeniero = Integer.parseInt(jTIdIngeniero.getText().trim());

            // Validamos la fecha estricta DD/MM/AAAA
            Excepciones.validarFecha(fecha);

            Incidencia incModificada = new Incidencia();
            incModificada.setId(id);
            incModificada.setCodigoError(codigoError);
            incModificada.setDescripcionFalla(descripcion);
            incModificada.setFecha(fecha);
            incModificada.setIdDispositivoAfectado(idDispositivo);
            incModificada.setIdIngenieroAtendio(idIngeniero);

            int indSev = jCBSeveridad.getSelectedIndex();
            incModificada.setNivelSeveridad(jCBSeveridad.getItemAt(indSev));

            int indEst = jCBEstado.getSelectedIndex();
            incModificada.setEstado(jCBEstado.getItemAt(indEst));

            Object resultado = contInc.update(incModificada);

            if (resultado != null) {
                insertarJTable();
                limpiarCampos();
                JOptionPane.showMessageDialog(rootPane, "Incidencia actualizada con éxito en el sistema.");
            } else {
                JOptionPane.showMessageDialog(rootPane, "No se pudo actualizar. Asegúrese de que el ID exista.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(rootPane, "Asegúrese de ingresar enteros válidos en los IDs.");
        } catch (Excepciones.FechaInvalidaException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Fecha inválida", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 4. BORRAR DATOS
    private void borrarDatos(int id) {
        Incidencia objetoProvisional = new Incidencia();
        objetoProvisional.setId(id);

        boolean borrar = contInc.borrar(objetoProvisional);

        if (borrar) {
            insertarJTable();
            limpiarCampos();
            JOptionPane.showMessageDialog(rootPane, "Incidencia eliminada con éxito");
        } else {
            JOptionPane.showMessageDialog(rootPane, "Incidencia NO encontrada, inténtelo nuevamente");
        }
    }
    // 5. CONSULTAR TODOS
    private void consultarTodos() {
        contInc.consultarTodos();
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Se han listado todas las incidencias en la tabla.");
    }
    // Método auxiliar para limpiar las cajas
    private void limpiarCampos() {
        jTid.setText("0");
        jTCodigoError.setText("");
        jTDescripcionFalla.setText("");
        jTFecha.setText("");
        jTIdDispositivo.setText("0");
        jTIdIngeniero.setText("0");
        jCBSeveridad.setSelectedIndex(0);
        jCBEstado.setSelectedIndex(0);
    }

    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jFrame1 = new javax.swing.JFrame();
        jFrame2 = new javax.swing.JFrame();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();
        jTid = new javax.swing.JTextField();
        jLabelid = new javax.swing.JLabel();
        jLabelCodigoError = new javax.swing.JLabel();
        jTCodigoError = new javax.swing.JTextField();
        jLabel3descripcionFalla = new javax.swing.JLabel();
        jLabelnivelSeveridad = new javax.swing.JLabel();
        jLabelFecha = new javax.swing.JLabel();
        jLabelestado = new javax.swing.JLabel();
        jLabelidDispositivoAfectado = new javax.swing.JLabel();
        jLabelidIngenieroAtendio = new javax.swing.JLabel();
        jTDescripcionFalla = new javax.swing.JTextField();
        jTFecha = new javax.swing.JTextField();
        jTIdDispositivo = new javax.swing.JTextField();
        jTIdIngeniero = new javax.swing.JTextField();
        jCBSeveridad = new javax.swing.JComboBox<>();
        jCBEstado = new javax.swing.JComboBox<>();
        jBborrarButton = new javax.swing.JButton();
        jBConsultarTodosButton = new javax.swing.JButton();
        jBConsultariDButton = new javax.swing.JButton();
        jBActualizarButton = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButtonQuickSort = new javax.swing.JButton();

        javax.swing.GroupLayout jFrame1Layout = new javax.swing.GroupLayout(jFrame1.getContentPane());
        jFrame1.getContentPane().setLayout(jFrame1Layout);
        jFrame1Layout.setHorizontalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame1Layout.setVerticalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jFrame2Layout = new javax.swing.GroupLayout(jFrame2.getContentPane());
        jFrame2.getContentPane().setLayout(jFrame2Layout);
        jFrame2Layout.setHorizontalGroup(
            jFrame2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame2Layout.setVerticalGroup(
            jFrame2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        jTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Cod.Error", "Falla", "Severidad", "Fecha", "Estado", "ID Disp.", "ID Ing. "
            }
        ));
        jScrollPane1.setViewportView(jTable);

        jTid.setText("0");
        jTid.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTidFocusLost(evt);
            }
        });
        jTid.addActionListener(this::jTidActionPerformed);

        jLabelid.setText("ID");

        jLabelCodigoError.setText("Codigo Error");

        jTCodigoError.setText("0");
        jTCodigoError.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTCodigoErrorFocusLost(evt);
            }
        });

        jLabel3descripcionFalla.setText("Descripcion Falla");

        jLabelnivelSeveridad.setText("Nivel Severidad");

        jLabelFecha.setText("Fecha");

        jLabelestado.setText("Estado");

        jLabelidDispositivoAfectado.setText("id-DispositivoAfectado");

        jLabelidIngenieroAtendio.setText("id-IngenieroAtendio");

        jTDescripcionFalla.addActionListener(this::jTDescripcionFallaActionPerformed);

        jTFecha.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTFechaFocusLost(evt);
            }
        });

        jTIdDispositivo.setText("0");
        jTIdDispositivo.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTIdDispositivoFocusLost(evt);
            }
        });

        jTIdIngeniero.setText("0");
        jTIdIngeniero.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTIdIngenieroFocusLost(evt);
            }
        });
        jTIdIngeniero.addActionListener(this::jTIdIngenieroActionPerformed);

        jCBSeveridad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Bajo", "Medio", "Critico" }));

        jCBEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Abierta", "En_Proceso", "Resuelta" }));

        jBborrarButton.setText("Borrar");
        jBborrarButton.addActionListener(this::jBborrarButtonActionPerformed);

        jBConsultarTodosButton.setText("Consultar todos");
        jBConsultarTodosButton.addActionListener(this::jBConsultarTodosButtonActionPerformed);

        jBConsultariDButton.setText("Consultar iD");
        jBConsultariDButton.addActionListener(this::jBConsultariDButtonActionPerformed);

        jBActualizarButton.setText("Actualizar");
        jBActualizarButton.addActionListener(this::jBActualizarButtonActionPerformed);

        jButton1.setText("Insertar");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButtonQuickSort.setText("QuickSort");
        jButtonQuickSort.addActionListener(this::jButtonQuickSortActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabelnivelSeveridad, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabelCodigoError, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3descripcionFalla, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 107, Short.MAX_VALUE))
                            .addComponent(jLabelFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelestado, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTDescripcionFalla, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTCodigoError, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(272, 272, 272)
                                        .addComponent(jBConsultariDButton)
                                        .addGap(45, 45, 45))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jBConsultarTodosButton)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jBborrarButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jButton1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addGap(70, 70, 70))
                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                    .addComponent(jBActualizarButton, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGap(21, 21, 21)))
                                            .addComponent(jButtonQuickSort, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jCBSeveridad, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jCBEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap())))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabelid, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(76, 76, 76)
                                .addComponent(jTid, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 617, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabelidIngenieroAtendio, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabelidDispositivoAfectado, javax.swing.GroupLayout.Alignment.LEADING))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTIdDispositivo, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTIdIngeniero, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelid)
                            .addComponent(jTid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton1)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelCodigoError)
                            .addComponent(jTCodigoError, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(jBborrarButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBConsultariDButton)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3descripcionFalla)
                        .addComponent(jTDescripcionFalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jBConsultarTodosButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelnivelSeveridad)
                    .addComponent(jCBSeveridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBActualizarButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelFecha)
                    .addComponent(jTFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonQuickSort))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelestado)
                    .addComponent(jCBEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelidDispositivoAfectado)
                    .addComponent(jTIdDispositivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelidIngenieroAtendio)
                    .addComponent(jTIdIngeniero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTidActionPerformed

    private void jTDescripcionFallaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTDescripcionFallaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTDescripcionFallaActionPerformed

    private void jTIdIngenieroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTIdIngenieroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTIdIngenieroActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        insertarDatos();
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jBActualizarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBActualizarButtonActionPerformed
        // TODO add your handling code here:
        try {
        int idAActualizar = Integer.parseInt(jTid.getText().trim());
        actualizarDatos(idAActualizar);
        } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(rootPane, "Por favor, ingrese un número de ID válido para poder actualizar.");
          }
      
    }//GEN-LAST:event_jBActualizarButtonActionPerformed

    private void jBborrarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBborrarButtonActionPerformed
        // TODO add your handling code here:
        try {
        int idABuscar = Integer.parseInt(jTid.getText().trim());
        borrarDatos(idABuscar);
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

    private void jButtonQuickSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuickSortActionPerformed
        // TODO add your handling code here:
        if (contInc.arregloIncidencias.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "No hay incidencias registradas para ordenar.");
            return;
        }
        contInc.quickSort(0, contInc.arregloIncidencias.size() - 1, true);
        insertarJTable();
        JOptionPane.showMessageDialog(rootPane, "Incidencias ordenadas exitosamente usando QuickSort.");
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

    private void jTIdDispositivoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTIdDispositivoFocusLost
        // TODO add your handling code here:
        String texto = jTIdDispositivo.getText().trim();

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
            jTIdDispositivo.setText("0");
            
            // Devuelve el cursor obligatoriamente al campo del ID
            jTIdDispositivo.requestFocus();
        }
    }//GEN-LAST:event_jTIdDispositivoFocusLost

    private void jTIdIngenieroFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTIdIngenieroFocusLost
        // TODO add your handling code here:
        String texto = jTIdIngeniero.getText().trim();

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
            jTIdIngeniero.setText("0");
            
            // Devuelve el cursor obligatoriamente al campo del ID
            jTIdIngeniero.requestFocus();
        }
    }//GEN-LAST:event_jTIdIngenieroFocusLost

    private void jTCodigoErrorFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTCodigoErrorFocusLost
        // TODO add your handling code here:
        String texto = jTCodigoError.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarNumero(texto, "Salario", true);
        } catch (Excepciones.DatoNumericoInvalidoException e) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Salario inválido", javax.swing.JOptionPane.ERROR_MESSAGE);
            jTCodigoError.setText("0.0");
            jTCodigoError.requestFocus();
        }
    }//GEN-LAST:event_jTCodigoErrorFocusLost

    private void jTFechaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTFechaFocusLost
        // TODO add your handling code here:
        String texto = jTFecha.getText().trim();
        if (texto.isEmpty()) return;
        try {
            Excepciones.validarFecha(texto);
        } catch (Excepciones.FechaInvalidaException e) {
            JOptionPane.showMessageDialog(rootPane, e.getMessage(), "Fecha inválida", JOptionPane.ERROR_MESSAGE);
            jTFecha.setText("");
            jTFecha.requestFocus();
        }
    }//GEN-LAST:event_jTFechaFocusLost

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

    public JButton getjButton1() {
        return jButton1;
    }

    public void setjButton1(JButton jButton1) {
        this.jButton1 = jButton1;
    }

    public JButton getjButtonQuickSort() {
        return jButtonQuickSort;
    }

    public void setjButtonQuickSort(JButton jButtonQuickSort) {
        this.jButtonQuickSort = jButtonQuickSort;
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
        java.awt.EventQueue.invokeLater(() -> new IncidenciaGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBActualizarButton;
    private javax.swing.JButton jBConsultarTodosButton;
    private javax.swing.JButton jBConsultariDButton;
    private javax.swing.JButton jBborrarButton;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButtonQuickSort;
    private javax.swing.JComboBox<String> jCBEstado;
    private javax.swing.JComboBox<String> jCBSeveridad;
    private javax.swing.JFrame jFrame1;
    private javax.swing.JFrame jFrame2;
    private javax.swing.JLabel jLabel3descripcionFalla;
    private javax.swing.JLabel jLabelCodigoError;
    private javax.swing.JLabel jLabelFecha;
    private javax.swing.JLabel jLabelestado;
    private javax.swing.JLabel jLabelid;
    private javax.swing.JLabel jLabelidDispositivoAfectado;
    private javax.swing.JLabel jLabelidIngenieroAtendio;
    private javax.swing.JLabel jLabelnivelSeveridad;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTCodigoError;
    private javax.swing.JTextField jTDescripcionFalla;
    private javax.swing.JTextField jTFecha;
    private javax.swing.JTextField jTIdDispositivo;
    private javax.swing.JTextField jTIdIngeniero;
    private javax.swing.JTable jTable;
    private javax.swing.JTextField jTid;
    // End of variables declaration//GEN-END:variables
}
