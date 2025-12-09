/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package MVCIniciarPartida;

import javax.swing.JOptionPane;

/**
 *
 * @author pedro
 */
public class VistaConfigurarPartida extends javax.swing.JFrame implements ISuscriptor {

    private ControladorConfigurarPartida controlador;

    public VistaConfigurarPartida(ControladorConfigurarPartida controlador) {
        initComponents();
        this.controlador = controlador;
        spinnerFichas.setModel(new javax.swing.SpinnerNumberModel(13, 5, 20, 1));
        spinnerComodines.setModel(new javax.swing.SpinnerNumberModel(2, 0, 4, 1));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlPrincipal = new javax.swing.JPanel();
        pnlSecundario = new javax.swing.JPanel();
        labelRangoFichas = new javax.swing.JLabel();
        spinnerFichas = new javax.swing.JSpinner();
        lblMin = new javax.swing.JLabel();
        lblA = new javax.swing.JLabel();
        lblComodines = new javax.swing.JLabel();
        spinnerComodines = new javax.swing.JSpinner();
        btnCancelar = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        lblLogo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlPrincipal.setBackground(new java.awt.Color(30, 152, 198));

        pnlSecundario.setBackground(new java.awt.Color(255, 232, 151));

        labelRangoFichas.setBackground(new java.awt.Color(0, 0, 0));
        labelRangoFichas.setFont(new java.awt.Font("Lucida Fax", 0, 24)); // NOI18N
        labelRangoFichas.setText("Elija el rango de número de las fichas:");

        lblMin.setBackground(new java.awt.Color(0, 0, 0));
        lblMin.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblMin.setText("1");

        lblA.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblA.setText("a");

        lblComodines.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblComodines.setText("Elija el número de comodines");

        btnCancelar.setBackground(new java.awt.Color(219, 81, 81));
        btnCancelar.setText("Cancelar");

        btnConfirmar.setBackground(new java.awt.Color(91, 155, 214));
        btnConfirmar.setText("Confirmar");
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlSecundarioLayout = new javax.swing.GroupLayout(pnlSecundario);
        pnlSecundario.setLayout(pnlSecundarioLayout);
        pnlSecundarioLayout.setHorizontalGroup(
            pnlSecundarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSecundarioLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlSecundarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblComodines)
                    .addGroup(pnlSecundarioLayout.createSequentialGroup()
                        .addComponent(lblMin)
                        .addGap(74, 74, 74)
                        .addComponent(lblA)
                        .addGap(55, 55, 55)
                        .addComponent(spinnerFichas, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(215, 215, 215))
            .addGroup(pnlSecundarioLayout.createSequentialGroup()
                .addGroup(pnlSecundarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSecundarioLayout.createSequentialGroup()
                        .addGap(259, 259, 259)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(56, 56, 56)
                        .addComponent(btnConfirmar))
                    .addGroup(pnlSecundarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSecundarioLayout.createSequentialGroup()
                            .addGap(309, 309, 309)
                            .addComponent(spinnerComodines, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(pnlSecundarioLayout.createSequentialGroup()
                            .addGap(128, 128, 128)
                            .addComponent(labelRangoFichas))))
                .addContainerGap(133, Short.MAX_VALUE))
        );
        pnlSecundarioLayout.setVerticalGroup(
            pnlSecundarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSecundarioLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(labelRangoFichas)
                .addGap(35, 35, 35)
                .addGroup(pnlSecundarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSecundarioLayout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(lblMin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnlSecundarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(spinnerFichas, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblA, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(48, 48, 48)
                .addComponent(lblComodines)
                .addGap(40, 40, 40)
                .addComponent(spinnerComodines, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addGroup(pnlSecundarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Storyboard Rummy V1 - Equipo 01.png"))); // NOI18N

        javax.swing.GroupLayout pnlPrincipalLayout = new javax.swing.GroupLayout(pnlPrincipal);
        pnlPrincipal.setLayout(pnlPrincipalLayout);
        pnlPrincipalLayout.setHorizontalGroup(
            pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPrincipalLayout.createSequentialGroup()
                .addGroup(pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlPrincipalLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblLogo))
                    .addGroup(pnlPrincipalLayout.createSequentialGroup()
                        .addGap(131, 131, 131)
                        .addComponent(pnlSecundario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(139, Short.MAX_VALUE))
        );
        pnlPrincipalLayout.setVerticalGroup(
            pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pnlSecundario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(85, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        this.enviarDatos();
    }//GEN-LAST:event_btnConfirmarActionPerformed

    public void enviarDatos() {
        int MAXIMO_NUMERO_FICHAS = (Integer) spinnerFichas.getValue();
        int NUMERO_COMODINES = (Integer) spinnerComodines.getValue();

        controlador.enviarDatos(MAXIMO_NUMERO_FICHAS, NUMERO_COMODINES);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JLabel labelRangoFichas;
    private javax.swing.JLabel lblA;
    private javax.swing.JLabel lblComodines;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblMin;
    private javax.swing.JPanel pnlPrincipal;
    private javax.swing.JPanel pnlSecundario;
    private javax.swing.JSpinner spinnerComodines;
    private javax.swing.JSpinner spinnerFichas;
    // End of variables declaration//GEN-END:variables

    @Override
    public void actualizar(IModelo modelo) {
        EstadoPartida estado = modelo.obtenerEstadoPartida();
        if (estado == EstadoPartida.CONFIGURADA) {
            this.dispose();
            System.out.println("Transición a Registrar Jugador exitosa");
            return;
        }

        // 2. Only show messages for errors or intermediate states
        String mensaje = modelo.obtenerMensaje();
        if (mensaje != null && !mensaje.isEmpty()) {
            mostrarMensaje(mensaje);
        }

    }

}
