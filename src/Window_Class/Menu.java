package Window_Class;
//Camera Handling
import java.util.concurrent.Executors;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import com.github.sarxos.webcam.WebcamResolution;
import java.awt.Dimension;// size video
import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;

//Barcode Scanning
import java.awt.image.BufferedImage;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.Result;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;

//Sound Handling
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

//Action & Buffered
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;


public class Menu extends javax.swing.JFrame implements Runnable, ThreadFactory{
    String filePath = "src/All_File/Receipt.txt";
    DefaultTableModel model;
    private WebcamPanel panel = null;
    private Webcam webcam = null;
    
    private static final long serialVersionUID = 6441489157408381878L;
    private Executor executor = Executors.newSingleThreadExecutor(this);

    public Menu() {
        initComponents();
        iniWebcam();
        Logout.addActionListener(new LogoutListener());
    }
    public Menu(String n) {
        initComponents();
        iniWebcam();
        Emp_name.setText(n);
        //name_emp.setText(n);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        Code_ID = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        GoAdd = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Emp_name = new javax.swing.JLabel();
        OK = new javax.swing.JButton();
        Logout = new javax.swing.JButton();
        AddRe = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        ReceiptTable = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        resetButton = new javax.swing.JButton();
        ConfirmB = new javax.swing.JButton();
        DeleteButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 0));

        Code_ID.setEditable(false);
        Code_ID.setFont(new java.awt.Font("Leelawadee UI", 0, 14)); // NOI18N
        Code_ID.setBorder(null);
        Code_ID.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Code_ID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Code_IDActionPerformed(evt);
            }
        });
        jPanel1.add(Code_ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 560, 350, 30));

        jSeparator1.setForeground(new java.awt.Color(102, 102, 255));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 710, 450, 10));

        jPanel4.setBackground(new java.awt.Color(102, 102, 255));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Leelawadee UI", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Cam");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 8, Short.MAX_VALUE)
                .addComponent(jLabel2))
        );

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 50, 200, 40));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Leelawadee UI", 0, 24)); // NOI18N
        jLabel1.setText("Results :");
        jLabel1.setAlignmentX(1.0F);
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 560, -1, 30));

        jPanel5.setBackground(new java.awt.Color(102, 102, 255));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 90, 470, 420));

        GoAdd.setBackground(new java.awt.Color(102, 153, 255));
        GoAdd.setFont(new java.awt.Font("Leelawadee UI", 0, 24)); // NOI18N
        GoAdd.setForeground(new java.awt.Color(255, 255, 255));
        GoAdd.setText("Add Products");
        GoAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GoAddActionPerformed(evt);
            }
        });
        jPanel1.add(GoAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 700, 180, 50));

        jPanel6.setBackground(new java.awt.Color(102, 102, 255));
        jPanel6.setForeground(new java.awt.Color(255, 255, 255));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Leelawadee UI", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Receipt");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 40, 190, 50));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Leelawadee UI", 0, 24)); // NOI18N
        jLabel4.setText("Username :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 520, 140, 40));

        Emp_name.setBackground(new java.awt.Color(255, 255, 255));
        Emp_name.setFont(new java.awt.Font("Leelawadee UI", 0, 24)); // NOI18N
        jPanel1.add(Emp_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 520, 340, 40));

        OK.setBackground(new java.awt.Color(102, 102, 255));
        OK.setFont(new java.awt.Font("Leelawadee UI", 0, 18)); // NOI18N
        OK.setForeground(new java.awt.Color(255, 255, 255));
        OK.setText("OK");
        OK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OKActionPerformed(evt);
            }
        });
        jPanel1.add(OK, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 640, 110, 40));

        Logout.setBackground(new java.awt.Color(255, 51, 51));
        Logout.setFont(new java.awt.Font("Leelawadee UI", 0, 24)); // NOI18N
        Logout.setForeground(new java.awt.Color(255, 255, 255));
        Logout.setText("Logout");
        Logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutActionPerformed(evt);
            }
        });
        jPanel1.add(Logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(1380, 650, 130, 60));

        AddRe.setFont(new java.awt.Font("Leelawadee UI", 0, 14)); // NOI18N
        AddRe.setBorder(null);
        AddRe.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        AddRe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddReActionPerformed(evt);
            }
        });
        jPanel1.add(AddRe, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 600, 350, 30));

        ReceiptTable.setFont(new java.awt.Font("Leelawadee UI", 0, 14)); // NOI18N
        ReceiptTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Code Id", "Name", "Price"
            }
        ));
        jScrollPane2.setViewportView(ReceiptTable);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 90, 450, 620));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Leelawadee UI", 0, 24)); // NOI18N
        jLabel6.setText("Product ID :");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 600, 130, -1));

        resetButton.setBackground(new java.awt.Color(102, 102, 255));
        resetButton.setFont(new java.awt.Font("Leelawadee UI", 0, 24)); // NOI18N
        resetButton.setForeground(new java.awt.Color(255, 255, 255));
        resetButton.setText("Reset");
        resetButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                resetButtonActionPerformed(evt);
            }
        });
        jPanel1.add(resetButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 700, 150, 50));

        ConfirmB.setBackground(new java.awt.Color(153, 255, 153));
        ConfirmB.setFont(new java.awt.Font("Leelawadee UI", 0, 24)); // NOI18N
        ConfirmB.setText("Confirm");
        ConfirmB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConfirmBActionPerformed(evt);
            }
        });
        jPanel1.add(ConfirmB, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 700, 120, 50));

        DeleteButton.setBackground(new java.awt.Color(255, 51, 51));
        DeleteButton.setFont(new java.awt.Font("Leelawadee UI", 0, 18)); // NOI18N
        DeleteButton.setForeground(new java.awt.Color(255, 255, 255));
        DeleteButton.setText("Delete");
        DeleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteButtonActionPerformed(evt);
            }
        });
        jPanel1.add(DeleteButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 730, 90, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1545, 830));

        pack();
    }// </editor-fold>//GEN-END:initComponents

   //gettext to ...
    private void Code_IDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Code_IDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Code_IDActionPerformed
//go to recepit
    private void ConfirmBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfirmBActionPerformed
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
        for (int i = 0; i < model.getRowCount(); i++) {
        String code = (String) model.getValueAt(i, 0);//(item,column)
        String name = (String) model.getValueAt(i, 1);
        String price = (String) model.getValueAt(i, 2);
        bw.write(code + "," + name + "," + price);
        bw.newLine(); 
        }
        } catch (IOException e) {
            e.printStackTrace();
        }
       new Receipt(this).setVisible(true);
       this.setVisible(false); 
    }//GEN-LAST:event_ConfirmBActionPerformed
//go to tab additem
    private void GoAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GoAddActionPerformed

        new AddItem(this).setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_GoAddActionPerformed
//OK add
    private void OKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OKActionPerformed
        boolean productFound = false; 
            
            try {
                File f = new File("src/All_File/product.txt");
                FileReader fr = new FileReader(f);
                BufferedReader br = new BufferedReader(fr);
                String s;

                // item[0]=code, 1 = name, 2 = price
                while ((s = br.readLine()) != null) {
                    String[] item = s.split(",");

                    if (AddRe.getText().equals(item[0])) { 
                        productFound = true; 
                        model = (DefaultTableModel) ReceiptTable.getModel();
                        Vector<String> row = new Vector<>();
                        row.add(item[0]);
                        row.add(item[1]);
                        row.add(item[2]);//[ code, name, price ]
                        model.addRow(row);
                        AddRe.setText("");
                        Code_ID.setText("Complete !!! \n");
                        playSound("src/All_File/ScannerSound.WAV");
                        break; 
                    }
                }
                br.close();

                if (!productFound) {
                    Code_ID.setText("not found product\n");
                    playSound("src/All_File/Cancel.WAV");     
                }

            } catch (IOException e) {
                e.printStackTrace();
            }  
    }//GEN-LAST:event_OKActionPerformed
    public static void resetFile(String filePath){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void LogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutActionPerformed
        int response = JOptionPane.showConfirmDialog(
            null, 
            "Are you sure to Logout?", 
            "Logout", 
            JOptionPane.YES_NO_OPTION
        );
        if (response == JOptionPane.YES_OPTION) {
            if (webcam != null && webcam.isOpen()) {
                webcam.close();
            }
            JOptionPane.showMessageDialog(null, "Logout success!");
            dispose();
            new LoginFrame().setVisible(true);
        }
    }//GEN-LAST:event_LogoutActionPerformed

    private void AddReActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddReActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AddReActionPerformed

    private void resetButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_resetButtonActionPerformed
        model.setRowCount(0);
        resetFile("src/All_File/Receipt.txt");
    }//GEN-LAST:event_resetButtonActionPerformed

    private void DeleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteButtonActionPerformed
       int selectedRow = ReceiptTable.getSelectedRow();
            if (selectedRow != -1) { 
               ((DefaultTableModel) ReceiptTable.getModel()).removeRow(selectedRow); 
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to delete");
            }
    }//GEN-LAST:event_DeleteButtonActionPerformed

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
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Menu().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField AddRe;
    private javax.swing.JTextField Code_ID;
    private javax.swing.JButton ConfirmB;
    private javax.swing.JButton DeleteButton;
    private javax.swing.JLabel Emp_name;
    private javax.swing.JButton GoAdd;
    private javax.swing.JButton Logout;
    private javax.swing.JButton OK;
    private javax.swing.JTable ReceiptTable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JButton resetButton;
    // End of variables declaration//GEN-END:variables

    
    private void iniWebcam(){
    Dimension size = WebcamResolution.QVGA.getSize();
    webcam = Webcam.getWebcams().get(0); // 0 is Default webcam
    webcam.setViewSize(size);
    
    panel = new WebcamPanel(webcam);
    panel.setPreferredSize(size);
    panel.setFPSDisplayed(true);
    
    jPanel3.add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 460, 400));
    
    executor.execute(this);
    }
    
    //playsound
    private void playSound(String soundFile) {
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
    
    @Override
public void run() {
    do {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Result result = null;
        BufferedImage image = null;

        if (webcam.isOpen()) {
            if ((image = webcam.getImage()) == null) {
                continue;
            }
        }

        LuminanceSource source = new BufferedImageLuminanceSource(image);
        BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));

        try {
            result = new MultiFormatReader().decode(bitmap);
        } catch (NotFoundException e) {
            
        }

        if (result != null) { // if found barcode
            boolean productFound = false; 
            
            try {
                File f = new File("src/All_File/product.txt");
                FileReader fr = new FileReader(f);
                BufferedReader br = new BufferedReader(fr);
                String s;

                // item[0]=code, 1 = name, 2 = price
                while ((s = br.readLine()) != null) {
                    String[] item = s.split(",");

                    if (item[0].equals(result.getText())) { 
                        productFound = true; 
                        Code_ID.setText(result.getText());
                        model = (DefaultTableModel) ReceiptTable.getModel();
                        Vector<String> row = new Vector<>();
                        row.add(item[0]);
                        row.add(item[1]);
                        row.add(item[2]);
                        model.addRow(row);
                        playSound("src/All_File/ScannerSound.WAV");
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        break; 
                    }
                }
                br.close();

               
                if (!productFound) {
                    Code_ID.setText("not found product\n");
                    playSound("src/All_File/ScannerSound.WAV");
                    try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    } while (true);
}

    @Override
    public Thread newThread(Runnable r) {
    Thread t = new Thread(r, "My Thread");
    t.setDaemon(true);
    return t;
    }

    private static class LogoutListener implements ActionListener {
       
        public void actionPerformed(ActionEvent e) {
            throw new UnsupportedOperationException("Not supported yet."); 
            
        }
    }

    
}
