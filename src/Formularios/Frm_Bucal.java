package Formularios;

import Logica.Cls_Interrogatorio;
import java.util.Calendar;

/**
 *
 * @author 2RJ27LA_RS6
 */
public class Frm_Bucal extends javax.swing.JFrame {
    
    private final Cls_Interrogatorio CI;

    public Frm_Bucal() {
        initComponents();
        CI = new Cls_Interrogatorio();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelSuperior = new javax.swing.JPanel();
        jLabelInt_Bucal = new javax.swing.JLabel();
        jLabelLogo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        Preg1 = new javax.swing.JLabel();
        s1 = new javax.swing.JRadioButton();
        n1 = new javax.swing.JRadioButton();
        Preg2 = new javax.swing.JLabel();
        s2 = new javax.swing.JRadioButton();
        n2 = new javax.swing.JRadioButton();
        Preg4 = new javax.swing.JLabel();
        s4 = new javax.swing.JRadioButton();
        n4 = new javax.swing.JRadioButton();
        Preg5 = new javax.swing.JLabel();
        s5 = new javax.swing.JRadioButton();
        n5 = new javax.swing.JRadioButton();
        Fecha_ult = new javax.swing.JLabel();
        Preg6 = new javax.swing.JLabel();
        Preg7 = new javax.swing.JLabel();
        s6 = new javax.swing.JRadioButton();
        n6 = new javax.swing.JRadioButton();
        Preg8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtf_cuales = new javax.swing.JTextArea();
        Preg9 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtf_motivo = new javax.swing.JTextArea();
        jButtonGuardar = new javax.swing.JButton();
        jtf_veces = new javax.swing.JTextField();
        Preg3 = new javax.swing.JLabel();
        s3 = new javax.swing.JRadioButton();
        n3 = new javax.swing.JRadioButton();
        jdFecha = new com.toedter.calendar.JDateChooser();
        jButtonRegresar = new javax.swing.JButton();
        jLabelFondoGral = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanelSuperior.setBackground(new java.awt.Color(255, 255, 255));
        jPanelSuperior.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabelInt_Bucal.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 30)); // NOI18N
        jLabelInt_Bucal.setForeground(new java.awt.Color(25, 134, 174));
        jLabelInt_Bucal.setText("Interrogatorio Bucal");
        jPanelSuperior.add(jLabelInt_Bucal, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, -1, -1));

        jLabelLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LogoForm2.png"))); // NOI18N
        jPanelSuperior.add(jLabelLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 0, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/PanelSuperior.jpg"))); // NOI18N
        jPanelSuperior.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 590, 130));

        getContentPane().add(jPanelSuperior, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 590, 130));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        Preg1.setText("¿Molestia o dolor en boca?");

        s1.setBackground(new java.awt.Color(255, 255, 255));
        s1.setText("SI");
        s1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s1ActionPerformed(evt);
            }
        });

        n1.setBackground(new java.awt.Color(255, 255, 255));
        n1.setText("NO");
        n1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                n1ActionPerformed(evt);
            }
        });

        Preg2.setText("¿Mal olor o mal sabor de boca?");

        s2.setBackground(new java.awt.Color(255, 255, 255));
        s2.setText("SI");
        s2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s2ActionPerformed(evt);
            }
        });

        n2.setBackground(new java.awt.Color(255, 255, 255));
        n2.setText("NO");
        n2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                n2ActionPerformed(evt);
            }
        });

        Preg4.setText("¿Siente sus dientes móviles, aprieta o rechinan sus dientes?");

        s4.setBackground(new java.awt.Color(255, 255, 255));
        s4.setText("SI");
        s4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s4ActionPerformed(evt);
            }
        });

        n4.setBackground(new java.awt.Color(255, 255, 255));
        n4.setText("NO");
        n4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                n4ActionPerformed(evt);
            }
        });

        Preg5.setText("¿Malos hábitos orofaciales (morder uñas, chupar dedos)");

        s5.setBackground(new java.awt.Color(255, 255, 255));
        s5.setText("SI");
        s5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s5ActionPerformed(evt);
            }
        });

        n5.setBackground(new java.awt.Color(255, 255, 255));
        n5.setText("NO");
        n5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                n5ActionPerformed(evt);
            }
        });

        Fecha_ult.setText("Fecha de última visita dental:");

        Preg6.setText("¿Cuántas veces al día cepilla sus dientes?");

        Preg7.setText("Aparte del cepillo ¿utiliza aditamentos para limpiar sus dientes?");

        s6.setBackground(new java.awt.Color(255, 255, 255));
        s6.setText("SI");
        s6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s6ActionPerformed(evt);
            }
        });

        n6.setBackground(new java.awt.Color(255, 255, 255));
        n6.setText("NO");
        n6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                n6ActionPerformed(evt);
            }
        });

        Preg8.setText("¿Cuáles?");

        jtf_cuales.setColumns(20);
        jtf_cuales.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        jtf_cuales.setRows(5);
        jScrollPane1.setViewportView(jtf_cuales);

        Preg9.setText("Motivo de consulta:");

        jtf_motivo.setColumns(20);
        jtf_motivo.setFont(new java.awt.Font("Tahoma", 0, 13)); // NOI18N
        jtf_motivo.setRows(5);
        jScrollPane2.setViewportView(jtf_motivo);

        jButtonGuardar.setText("Guardar ");
        jButtonGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonGuardarActionPerformed(evt);
            }
        });

        jtf_veces.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtf_vecesActionPerformed(evt);
            }
        });

        Preg3.setText("¿Le sangran las encias?");

        s3.setBackground(new java.awt.Color(255, 255, 255));
        s3.setText("SI");
        s3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s3ActionPerformed(evt);
            }
        });

        n3.setBackground(new java.awt.Color(255, 255, 255));
        n3.setText("NO");
        n3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                n3ActionPerformed(evt);
            }
        });

        jdFecha.setDateFormatString("yyyy/MM/dd");

        jButtonRegresar.setText("Regresar");
        jButtonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRegresarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Preg8)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Preg9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Preg5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(s5)
                        .addGap(18, 18, 18)
                        .addComponent(n5))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Preg1)
                            .addComponent(Preg2)
                            .addComponent(Preg3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(s1)
                                .addGap(18, 18, 18)
                                .addComponent(n1))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(s2)
                                .addGap(18, 18, 18)
                                .addComponent(n2))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(s4)
                                .addGap(18, 18, 18)
                                .addComponent(n4))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(s3)
                                .addGap(18, 18, 18)
                                .addComponent(n3))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(Preg7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(s6)
                                .addGap(18, 18, 18)
                                .addComponent(n6))
                            .addComponent(Preg4)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(Fecha_ult)
                                    .addGap(18, 18, 18)
                                    .addComponent(jdFecha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(Preg6)
                                    .addGap(18, 18, 18)
                                    .addComponent(jtf_veces, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 19, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButtonGuardar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonRegresar)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Preg1)
                            .addComponent(s1)
                            .addComponent(n1))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(Preg2)
                                    .addComponent(n2))
                                .addGap(11, 11, 11))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(s2)
                                .addGap(18, 18, 18)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Preg3, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(s3)
                            .addComponent(n3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(s4)
                            .addComponent(n4)))
                    .addComponent(Preg4))
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Preg5)
                    .addComponent(s5)
                    .addComponent(n5))
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Fecha_ult)
                    .addComponent(jdFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Preg6)
                    .addComponent(jtf_veces, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Preg7)
                    .addComponent(s6)
                    .addComponent(n6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Preg8))
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Preg9)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jButtonGuardar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jButtonRegresar)))
                .addGap(31, 31, 31))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 520, 560));

        jLabelFondoGral.setBackground(new java.awt.Color(255, 255, 255));
        jLabelFondoGral.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/PanelGeneral2.jpg"))); // NOI18N
        getContentPane().add(jLabelFondoGral, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 590, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonGuardarActionPerformed
        int res1=0;
        int res2=0;
        int res3=0;
        int res4=0;
        int res5=0;
        int res6=0;
        
        if(s1.isSelected()){
            res1=1;
        }
        
        if(s2.isSelected()){
            res2=1;
        }
        
        if(s3.isSelected()){
            res3=1;
        }
        
        if(s4.isSelected()){
            res4=1;
        }
        
        if(s5.isSelected()){
            res5=1;
        }
        
        if(s6.isSelected()){
            res6=1;
        }
        
        int anio= jdFecha.getCalendar().get(Calendar.YEAR);
        int mes= jdFecha.getCalendar().get(Calendar.MONTH);
        int dia= jdFecha.getCalendar().get(Calendar.DAY_OF_MONTH);
        String fecha= anio + "/" + mes + "/" + dia;
        String cuales = jtf_cuales.getText();
        String motivo = jtf_motivo.getText();
        String veces = jtf_veces.getText();
        CI.insertDatos(res1, res2, res3, res4, res5, fecha, veces, res6, cuales, motivo);
    }//GEN-LAST:event_jButtonGuardarActionPerformed

    private void s6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s6ActionPerformed

    private void jtf_vecesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtf_vecesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtf_vecesActionPerformed

    private void n5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_n5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_n5ActionPerformed

    private void s4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s4ActionPerformed

    private void n2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_n2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_n2ActionPerformed

    private void s1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s1ActionPerformed

    private void n1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_n1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_n1ActionPerformed

    private void s2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s2ActionPerformed

    private void s3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s3ActionPerformed

    private void n3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_n3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_n3ActionPerformed

    private void n4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_n4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_n4ActionPerformed

    private void s5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s5ActionPerformed

    private void n6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_n6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_n6ActionPerformed

    private void jButtonRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRegresarActionPerformed
        this.setVisible(false);
        Frm_Menu FM= new Frm_Menu();
        FM.setVisible(true);
    }//GEN-LAST:event_jButtonRegresarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Fecha_ult;
    private javax.swing.JLabel Preg1;
    private javax.swing.JLabel Preg2;
    private javax.swing.JLabel Preg3;
    private javax.swing.JLabel Preg4;
    private javax.swing.JLabel Preg5;
    private javax.swing.JLabel Preg6;
    private javax.swing.JLabel Preg7;
    private javax.swing.JLabel Preg8;
    private javax.swing.JLabel Preg9;
    private javax.swing.JButton jButtonGuardar;
    private javax.swing.JButton jButtonRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelFondoGral;
    private javax.swing.JLabel jLabelInt_Bucal;
    private javax.swing.JLabel jLabelLogo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanelSuperior;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private com.toedter.calendar.JDateChooser jdFecha;
    private javax.swing.JTextArea jtf_cuales;
    private javax.swing.JTextArea jtf_motivo;
    private javax.swing.JTextField jtf_veces;
    private javax.swing.JRadioButton n1;
    private javax.swing.JRadioButton n2;
    private javax.swing.JRadioButton n3;
    private javax.swing.JRadioButton n4;
    private javax.swing.JRadioButton n5;
    private javax.swing.JRadioButton n6;
    private javax.swing.JRadioButton s1;
    private javax.swing.JRadioButton s2;
    private javax.swing.JRadioButton s3;
    private javax.swing.JRadioButton s4;
    private javax.swing.JRadioButton s5;
    private javax.swing.JRadioButton s6;
    // End of variables declaration//GEN-END:variables
}
