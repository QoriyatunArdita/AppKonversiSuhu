import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.event.*;

public class FormSuhu extends javax.swing.JFrame {

    /**
     * Creates new form FormSuhu
     */
    public FormSuhu() {
        initComponents();
        setLocationRelativeTo(null);
        
        bgMode.clearSelection();
        btnKonversi.setEnabled(false);

        comboFrom.removeAllItems();
        comboTo.removeAllItems();
        String[] scales = {"Celsius", "Fahrenheit", "Reamur", "Kelvin"};
        for (String s : scales) {
            comboFrom.addItem(s);
            comboTo.addItem(s);
        }
        comboFrom.setSelectedIndex(0);
        comboTo.setSelectedIndex(1);

        txtNilai.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                String text = txtNilai.getText();
                // allow digits, dot, minus (minus only at start)
                if (!(Character.isDigit(c) || c == '.' || c == '-' || c == KeyEvent.VK_BACK_SPACE || c == KeyEvent.VK_DELETE)) {
                    e.consume();
                }
                // prevent multiple '.' or multiple '-' or '-' not at start
                if (c == '.' && text.contains(".")) e.consume();
                if (c == '-' && (text.length() != 0)) e.consume();
            }
        });

        // ====== DocumentListener: untuk konversi otomatis saat isi berubah (jika mode Auto aktif) ======
        txtNilai.getDocument().addDocumentListener(new DocumentListener() {
            private void handle() {
                if (rbAuto.isSelected()) {
                    lakukanKonversi(false); // false = jangan memunculkan JOptionPane
                }
            }
            public void insertUpdate(DocumentEvent e) { handle(); }
            public void removeUpdate(DocumentEvent e) { handle(); }
            public void changedUpdate(DocumentEvent e) { handle(); }
        });

        // ====== ItemListener pada radio button mode (otomatis/manual) ======
        rbAuto.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (rbAuto.isSelected()) btnKonversi.setEnabled(false);
                    // lakukan satu kali konversi jika ada nilai
                    lakukanKonversi(false);
                }
        });

        rbManual.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (rbManual.isSelected()) btnKonversi.setEnabled(true);
                }
        });
    }
    
        private void lakukanKonversi(boolean showDialog) {
        String input = txtNilai.getText().trim();
        if (input.isEmpty()) {
            lblHasil.setText("");
            if (showDialog) JOptionPane.showMessageDialog(this, "Masukkan nilai suhu terlebih dahulu.");
            return;
        }

        try {
            double nilai = Double.parseDouble(input);
            String from = (String) comboFrom.getSelectedItem();
            String to = (String) comboTo.getSelectedItem();

            double hasil = convert(nilai, from, to);
            String teksHasil = String.format("%.4f %s = %.4f %s", nilai, unitAbbrev(from), hasil, unitAbbrev(to));

            lblHasil.setText("<html><b>" + teksHasil + "</b></html>");
            if (showDialog) JOptionPane.showMessageDialog(this, teksHasil);
        } catch (NumberFormatException ex) {
            lblHasil.setText("");
            if (showDialog) JOptionPane.showMessageDialog(this, "Input tidak valid: masukkan angka yang benar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ====================== CONVERSION LOGIC ======================
    // Konversi via intermediate Celsius: toCelsius -> fromCelsius
    private double convert(double value, String from, String to) {
        if (from.equals(to)) return value;
        double c = toCelsius(value, from);
        return fromCelsius(c, to);
    }

    private double toCelsius(double v, String from) {
        switch (from) {
            case "Celsius": return v;
            case "Fahrenheit": return (v - 32) * 5.0 / 9.0;
            case "Reamur": return v * 5.0 / 4.0;
            case "Kelvin": return v - 273.15;
            default: return v;
        }
    }

    private double fromCelsius(double c, String to) {
        switch (to) {
            case "Celsius": return c;
            case "Fahrenheit": return (c * 9.0 / 5.0) + 32;
            case "Reamur": return c * 4.0 / 5.0;
            case "Kelvin": return c + 273.15;
            default: return c;
        }
    }

    private String unitAbbrev(String s) {
        switch (s) {
            case "Celsius": return "°C";
            case "Fahrenheit": return "°F";
            case "Reamur": return "°R";
            case "Kelvin": return "K";
            default: return s;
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

        bgMode = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        lblInput = new javax.swing.JLabel();
        txtNilai = new javax.swing.JTextField();
        lblFrom = new javax.swing.JLabel();
        comboFrom = new javax.swing.JComboBox<>();
        lblTo = new javax.swing.JLabel();
        comboTo = new javax.swing.JComboBox<>();
        btnKonversi = new javax.swing.JButton();
        lblHasil = new javax.swing.JLabel();
        rbAuto = new javax.swing.JRadioButton();
        rbManual = new javax.swing.JRadioButton();
        btnClear = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Aplikasi Konversi Suhu");

        lblInput.setText("Nilai");

        lblFrom.setText("Dari");

        comboFrom.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Celsius", "Fahrenheit", "Reamur", "Kelvin" }));

        lblTo.setText("ke");

        comboTo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Celsius", "Fahrenheit", "Reamur", "Kelvin" }));

        btnKonversi.setText("Konversi");
        btnKonversi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKonversiActionPerformed(evt);
            }
        });

        lblHasil.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        bgMode.add(rbAuto);
        rbAuto.setText("Otomatis");

        bgMode.add(rbManual);
        rbManual.setText("Manual");

        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        btnKeluar.setText("Keluar");
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblHasil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblInput)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNilai))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblFrom)
                                .addGap(8, 8, 8)
                                .addComponent(comboFrom, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblTo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(comboTo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(141, 141, 141)
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnKeluar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(95, 95, 95)
                .addComponent(rbAuto, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(rbManual, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(119, 119, 119))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnKonversi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblInput)
                    .addComponent(txtNilai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboFrom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFrom)
                    .addComponent(lblTo)
                    .addComponent(comboTo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbAuto)
                    .addComponent(rbManual))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnKonversi)
                .addGap(16, 16, 16)
                .addComponent(lblHasil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnClear)
                    .addComponent(btnKeluar))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKonversiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKonversiActionPerformed
        // TODO add your handling code here:
        lakukanKonversi(true);
    }//GEN-LAST:event_btnKonversiActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
    txtNilai.setText("");
    lblHasil.setText("");

    comboFrom.setSelectedIndex(0);
    comboTo.setSelectedIndex(1);

    bgMode.clearSelection();
    btnKonversi.setEnabled(false);

    txtNilai.requestFocus();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_btnKeluarActionPerformed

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
            java.util.logging.Logger.getLogger(FormSuhu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormSuhu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormSuhu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormSuhu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormSuhu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgMode;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnKonversi;
    private javax.swing.JComboBox<String> comboFrom;
    private javax.swing.JComboBox<String> comboTo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblFrom;
    private javax.swing.JLabel lblHasil;
    private javax.swing.JLabel lblInput;
    private javax.swing.JLabel lblTo;
    private javax.swing.JRadioButton rbAuto;
    private javax.swing.JRadioButton rbManual;
    private javax.swing.JTextField txtNilai;
    // End of variables declaration//GEN-END:variables
}
