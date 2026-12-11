/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Window_Class;
//Color and Graphics
import java.awt.Color;
//File Handling
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
//Data Structures
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
//Audio Handling
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
//Swing Components
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Receipt extends javax.swing.JFrame {

    boolean checkOK = false;
    private Menu menu;
    List<Object[]> dataList = readDataFromFile("src/All_File/Receipt.txt");
    double[] totalPrice = {calculateTotalPrice(dataList)}; 
    DefaultTableModel table;

    public Receipt() {
        table = (DefaultTableModel)model.getModel();
        table = new DefaultTableModel(dataList.toArray(new Object[0][0]),0);
        initComponents();
        loadDataIntoTable("src/All_File/Receipt.txt"); 
    }
    
    public Receipt(Menu menu) {
        this.menu = menu;
        initComponents();
        loadDataIntoTable("src/All_File/Receipt.txt");
        table = (DefaultTableModel) model.getModel();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        model = new javax.swing.JTable();
        back = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        paymentField = new javax.swing.JTextField();
        totalLabel = new javax.swing.JLabel();
        plasticBagButton = new javax.swing.JButton();
        calculateChangeButton = new javax.swing.JButton();
        changeLabel = new javax.swing.JLabel();

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setMinimumSize(new java.awt.Dimension(910, 460));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Receipt");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 10, 220, 60));

        model.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "Amount", "Price"
            }
        ));
        model.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jScrollPane1.setViewportView(model);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 70, 490, 300));

        back.setBackground(new java.awt.Color(102, 102, 255));
        back.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        back.setForeground(new java.awt.Color(255, 255, 255));
        back.setText("back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        jPanel1.add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 400, 110, 50));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("Cash");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 170, -1));

        paymentField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paymentFieldActionPerformed(evt);
            }
        });
        jPanel1.add(paymentField, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 90, 170, 40));

        totalLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        totalLabel.setText("Total : 0");
        jPanel1.add(totalLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 190, 150, 30));
        totalLabel.setText("Total Price: " + totalPrice[0]);

        plasticBagButton.setBackground(new java.awt.Color(102, 102, 255));
        plasticBagButton.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        plasticBagButton.setForeground(new java.awt.Color(255, 255, 255));
        plasticBagButton.setText("Plastic Bag + 1 Baht");
        plasticBagButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                plasticBagButtonActionPerformed(evt);
            }
        });
        jPanel1.add(plasticBagButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 380, 180, 30));

        calculateChangeButton.setBackground(new java.awt.Color(153, 255, 153));
        calculateChangeButton.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        calculateChangeButton.setText("OK");
        calculateChangeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calculateChangeButtonActionPerformed(evt);
            }
        });
        jPanel1.add(calculateChangeButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, 90, 40));

        changeLabel.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        changeLabel.setText("Change: 0.0");
        jPanel1.add(changeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 230, 290, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 946, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 493, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
        dispose(); 
        table.setRowCount(0);
        menu.setVisible(true);
    }//GEN-LAST:event_backActionPerformed

    private void paymentFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paymentFieldActionPerformed
       
    }//GEN-LAST:event_paymentFieldActionPerformed

    private void plasticBagButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_plasticBagButtonActionPerformed
        if(!checkOK){   
            String plasticBagName = "Plastic Bag";
            double plasticBagPrice = 1.0;
            boolean found = false;

    
            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0).equals(plasticBagName)) {  
                    int amount = (int) model.getValueAt(i, 1) + 1; 
                    double total = amount * plasticBagPrice; 
                    model.setValueAt(amount, i, 1); 
                    model.setValueAt(total, i, 2); 
                    totalPrice[0] += plasticBagPrice; 
                    found = true; 
                    break; 
                }
            }

    
        if (!found) {
            ((DefaultTableModel) model.getModel()).addRow(new Object[]{plasticBagName, 1, plasticBagPrice});
            totalPrice[0] += plasticBagPrice;
        }
        totalLabel.setText("Total : " + totalPrice[0]); 
        updateChange(paymentField, totalPrice[0], changeLabel);
        }
    }//GEN-LAST:event_plasticBagButtonActionPerformed

    private void calculateChangeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calculateChangeButtonActionPerformed
        checkOK = true;
        updateChange(paymentField, totalPrice[0], changeLabel);
    }//GEN-LAST:event_calculateChangeButtonActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Receipt().setVisible(true);
            }
        });
    }
    
    public static List<Object[]> readDataFromFile(String fileName) {
        Map<String, Object[]> productMap = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                
                String[] data = line.split(",");
                String code = data[0];
                String name = data[1];
                double unitPrice = Double.parseDouble(data[2]);

                if (productMap.containsKey(name)) {
                    Object[] existingData = productMap.get(name);
                    int amount = (int) existingData[1] + 1; 
                    existingData[1] = amount;
                    existingData[2] = amount * unitPrice; 
                } else {
                    productMap.put(name, new Object[]{name, 1, unitPrice});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new ArrayList<>(productMap.values());
    }

    
    public static double calculateTotalPrice(List<Object[]> dataList) {
        double total = 0.0;
        for (Object[] row : dataList) {
            double totalPrice = (double) row[2]; 
            total += totalPrice;
        }
        return total;
    }
    private static void playSound(String soundFile) {
    try {
        File file = new File(soundFile);
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
        Clip clip = AudioSystem.getClip();
        clip.open(audioStream);
        clip.start();
    } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
        e.printStackTrace();
    }
}

   
    public static void updateChange(JTextField paymentField, double totalPrice, JLabel changeLabel) {
        try {
                double payment = Double.parseDouble(paymentField.getText());
                double change = payment - totalPrice; 
            if(change>=0){
                  playSound("src/All_File/CheckBill.WAV");
                changeLabel.setText("Change: " +change+" baht");
                changeLabel.setForeground(Color.GRAY);
                
            }else{
                playSound("src/All_File/Cancel.WAV");
                changeLabel.setText("Need another "+change*-1+" baht"); 
                changeLabel.setForeground(Color.RED);
                
            }
            
        } catch (NumberFormatException e) {
            changeLabel.setText("Change: Invalid input"); 
        }
    }
   
    private void loadDataIntoTable(String filePath) {
        DefaultTableModel tableModel = (DefaultTableModel) model.getModel();
        tableModel.setRowCount(0);
        List<Object[]> dataList = readDataFromFile(filePath);
    
        for (Object[] row : dataList) {
            tableModel.addRow(row);
        }

        double totalPrice = calculateTotalPrice(dataList);
        totalLabel.setText("Total : " + totalPrice);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back;
    private javax.swing.JButton calculateChangeButton;
    private javax.swing.JLabel changeLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTable model;
    private javax.swing.JTextField paymentField;
    private javax.swing.JButton plasticBagButton;
    private javax.swing.JLabel totalLabel;
    // End of variables declaration//GEN-END:variables
}
