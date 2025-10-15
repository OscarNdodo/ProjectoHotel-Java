/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Admin
 */
public class Dashboard extends javax.swing.JFrame {

    /**
     * Creates new form Dashboard
     */
    public Dashboard() {
        initComponents();
        iniciarVerificacaoAutomatica();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        Remover = new javax.swing.JMenuItem();
        Editar = new javax.swing.JMenuItem();
        Ocupar = new javax.swing.JMenuItem();
        Finalizar = new javax.swing.JMenuItem();
        jDesktopPane1 = new javax.swing.JDesktopPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCliente = new javax.swing.JTextField();
        txtContacto = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtPreco = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        txtQuarto = new javax.swing.JComboBox<>();
        txtTipo = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        clientes = new javax.swing.JTable();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem3 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem4 = new javax.swing.JMenuItem();
        jMenuItem5 = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();

        Remover.setText("Remover");
        Remover.setOpaque(true);
        Remover.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RemoverActionPerformed(evt);
            }
        });
        jPopupMenu1.add(Remover);

        Editar.setText("Ediar");
        Editar.setSelected(true);
        Editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EditarActionPerformed(evt);
            }
        });
        jPopupMenu1.add(Editar);

        Ocupar.setText("Ocupar");
        Ocupar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OcuparActionPerformed(evt);
            }
        });
        jPopupMenu1.add(Ocupar);

        Finalizar.setText("Finalizar");
        Finalizar.setEnabled(false);
        Finalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FinalizarActionPerformed(evt);
            }
        });
        jPopupMenu1.add(Finalizar);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dashboard");

        jDesktopPane1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("Nome do cliente");

        jLabel2.setText("Contacto do cliente");

        jLabel3.setText("Quarto & Preço");

        txtPreco.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        txtPreco.setEnabled(false);
        txtPreco.setFocusCycleRoot(true);

        jLabel4.setText("Preco");

        jButton1.setBackground(new java.awt.Color(0, 102, 255));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Adicionar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        txtQuarto.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        txtQuarto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "#01 - Solteiro", "#02 - Solteiro", "#03 - Solteiro", "#04 - Casal", "#05 - Casal", "#06 - Suite", "#07 - Suite", "#08 - Suite", "#09 - Presidencial" }));
        txtQuarto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtQuartoMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtQuartoMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                txtQuartoMouseReleased(evt);
            }
        });
        txtQuarto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtQuartoActionPerformed(evt);
            }
        });

        txtTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Reservar", "Cadastrar" }));

        jLabel5.setText("Tipo de entrada");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(txtCliente, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE))
                .addGap(47, 47, 47)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(txtContacto, javax.swing.GroupLayout.DEFAULT_SIZE, 181, Short.MAX_VALUE))
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtQuarto, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(64, 64, 64)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel5))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel4)
                                .addComponent(jLabel5))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtTipo, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGap(6, 6, 6)
                                    .addComponent(txtPreco))))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel2))
                                .addComponent(jLabel3))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtQuarto, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                                .addComponent(txtContacto)
                                .addComponent(txtCliente)))))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        clientes.setAutoCreateRowSorter(true);
        clientes.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        clientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "#ID", "CLIENTE", "CONTACTO", "QUARTO", "PRECO", "DATA", "PAGAMENTO", "ESTADO"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        clientes.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        clientes.setName("clientes"); // NOI18N
        clientes.setSelectionBackground(new java.awt.Color(51, 153, 255));
        clientes.setSelectionForeground(new java.awt.Color(255, 255, 255));
        clientes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        clientes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        clientes.setShowHorizontalLines(true);
        clientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                clientesMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(clientes);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 411, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jDesktopPane1.setLayer(jPanel1, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jDesktopPane1.setLayer(jPanel2, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jDesktopPane1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jMenu1.setText("Menu");

        jMenuItem3.setText("Fechar");
        jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem3ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem3);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Sobre");
        jMenu2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu2ActionPerformed(evt);
            }
        });

        jMenuItem4.setText("Sistema");
        jMenuItem4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem4ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem4);

        jMenuItem5.setText("Desenvolvedores");
        jMenuItem5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem5ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem5);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Ajuda");
        jMenu3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu3ActionPerformed(evt);
            }
        });
        jMenuBar1.add(jMenu3);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jDesktopPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jDesktopPane1)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        DefaultTableModel tabelaClientes = (DefaultTableModel) clientes.getModel();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        String data = LocalDateTime.now().format(formatter);
        String estado = txtTipo.getSelectedItem().toString();
        
        if (estado.equals("Reservar")) {
            estado = "Reservado";
        } else {
            estado = "Ocupado";
        }
        
        int id = tabelaClientes.getRowCount() + 1;
        
        String pagamento = "Pendente";
        
        String quarto = txtQuarto.getSelectedItem().toString();
        Object[] linha = {tabelaClientes.getRowCount() + 1, txtCliente.getText(), txtContacto.getText(), quarto, txtPreco.getText(), data, pagamento, estado};
       
        if (txtCliente.getText().isEmpty() || txtCliente.getText().length() < 3) {
            JOptionPane.showMessageDialog(this, "Nome do cliente deve ter pelo menos 3 caracteres.");
        } else if (txtContacto.getText().isEmpty() || txtContacto.getText().length() < 9) {
            JOptionPane.showMessageDialog(this, "Contacto do cliente deve ter pelo menos 9 numeros.");
        } else if (txtPreco.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preço não deve ficar vazio.");
        } else {
            
            tabelaClientes.addRow(linha);
//            System.out.println(txtQuarto.getSelectedIndex());
            txtQuarto.removeItemAt(txtQuarto.getSelectedIndex());
            txtCliente.setText("");
            txtContacto.setText("");
            txtQuarto.setSelectedItem("");
            txtPreco.setText("");
        }
        
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void clientesMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientesMouseReleased
      
        DefaultTableModel tabelaClientes = (DefaultTableModel) clientes.getModel();  
        if (evt.isPopupTrigger()) {    
            if (tabelaClientes.getValueAt(clientes.getSelectedRow(), 7).equals("Ocupado")) {
                Ocupar.setVisible(false);
                Finalizar.setEnabled(true);
                Finalizar.setVisible(true);
            } else if (tabelaClientes.getValueAt(clientes.getSelectedRow(), 7).equals("Expirado")){
                Ocupar.setVisible(false);
                Finalizar.setVisible(false);
            }
            jPopupMenu1.show(clientes, evt.getX(), evt.getY());
        }
        
        
    }//GEN-LAST:event_clientesMouseReleased

    private void RemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RemoverActionPerformed
        DefaultTableModel tabelaClientes = (DefaultTableModel) clientes.getModel();
        String quarto = tabelaClientes.getValueAt(clientes.getSelectedRow(), 3).toString();
        txtQuarto.addItem(quarto);
        tabelaClientes.removeRow(clientes.getSelectedRow());
    }//GEN-LAST:event_RemoverActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
        dispose();
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void EditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EditarActionPerformed
        DefaultTableModel tabelaClientes = (DefaultTableModel) clientes.getModel();
        txtCliente.setText(clientes.getValueAt(clientes.getSelectedRow(), 1).toString());
        txtContacto.setText(clientes.getValueAt(clientes.getSelectedRow(), 2).toString());
        txtQuarto.addItem(clientes.getValueAt(clientes.getSelectedRow(), 3).toString());
        txtPreco.setText(clientes.getValueAt(clientes.getSelectedRow(), 4).toString());
        tabelaClientes.removeRow(clientes.getSelectedRow());
    }//GEN-LAST:event_EditarActionPerformed

    private void jMenu3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu3ActionPerformed
        
    }//GEN-LAST:event_jMenu3ActionPerformed

    private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem5ActionPerformed
        new Devs().setVisible(true);
    }//GEN-LAST:event_jMenuItem5ActionPerformed

    private void OcuparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OcuparActionPerformed
        DefaultTableModel tabelaClientes = (DefaultTableModel) clientes.getModel();      
        if (tabelaClientes.getValueAt(clientes.getSelectedRow(), 7).equals("Reservado")) {
           tabelaClientes.setValueAt("Ocupado", clientes.getSelectedRow(), 7);
           Ocupar.setVisible(false);
           Finalizar.setEnabled(true);
        }
    }//GEN-LAST:event_OcuparActionPerformed

    private void jMenu2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu2ActionPerformed
       
    }//GEN-LAST:event_jMenu2ActionPerformed

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed
         new Sistama().setVisible(true);
    }//GEN-LAST:event_jMenuItem4ActionPerformed

    private void txtQuartoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtQuartoMouseClicked
        // TODO add your handling code here:
       

    }//GEN-LAST:event_txtQuartoMouseClicked

    private void txtQuartoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtQuartoMouseReleased
       
    }//GEN-LAST:event_txtQuartoMouseReleased

    private void txtQuartoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtQuartoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtQuartoActionPerformed

    private void txtQuartoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtQuartoMousePressed
        String quarto = txtQuarto.getSelectedItem().toString();
        String preco;
        switch (quarto) {
            case "#01 - Solteiro", "#02 - Solteiro", "#03 - Solteiro" -> preco = "500";
            case "#04 - Casal", "#05 - Casal" -> preco = "1500";
            case "#06 - Suite", "#07 - Suite", "#08 - Suite" -> preco = "2500";
            case "#09 - Presidencial" -> preco= "5000";
            default -> throw new AssertionError();
        }
        
        txtPreco.setText(preco + " MT");
    }//GEN-LAST:event_txtQuartoMousePressed

    private void FinalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FinalizarActionPerformed
        int linhaSelecionada = clientes.getSelectedRow();
        Pagamento classPagamento = new Pagamento(this, linhaSelecionada);
        classPagamento.setVisible(true);
    }//GEN-LAST:event_FinalizarActionPerformed

    
     private void iniciarVerificacaoAutomatica() {
        Timer temporarzador = new Timer();
        temporarzador.schedule(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> verificarTabela());
            }
        }, 0, 60_000);
    }

   private void verificarTabela() {
    DefaultTableModel tabelaClientes = (DefaultTableModel) clientes.getModel();
    LocalTime horaAtual = LocalTime.now();  // hora atual
    LocalTime limite = LocalTime.of(14, 0); // 14h00

    for (int i = 0; i < tabelaClientes.getRowCount(); i++) {
        if (horaAtual.isAfter(limite) || horaAtual.equals(limite)) {
            if (tabelaClientes.getValueAt(i, 7).equals("Reservado")) {
                tabelaClientes.setValueAt("Expirado", i, 7);
                System.out.println("Linha " + i + ": Expirado (já são 14h ou mais)");
            }
        } else {
             System.out.println("Linha " + i + ": Visto (ainda não são 14h)");
        }
    }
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem Editar;
    private javax.swing.JMenuItem Finalizar;
    private javax.swing.JMenuItem Ocupar;
    private javax.swing.JMenuItem Remover;
    public javax.swing.JTable clientes;
    private javax.swing.JButton jButton1;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JMenuItem jMenuItem5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtCliente;
    private javax.swing.JTextField txtContacto;
    private javax.swing.JTextField txtPreco;
    public javax.swing.JComboBox<String> txtQuarto;
    private javax.swing.JComboBox<String> txtTipo;
    // End of variables declaration//GEN-END:variables
}
