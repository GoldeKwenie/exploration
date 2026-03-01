/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package forms;

import javax.swing.JOptionPane;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import static Connector.jdbcConnection.getConnection;
import javax.swing.table.DefaultTableModel;
public class AdminDashboard extends javax.swing.JFrame {
    
    DefaultTableModel model;
    
    public AdminDashboard() {
        initComponents();
        setupTable();
    }
    
    private void setupTable() {
    model = new DefaultTableModel();

    admintable.setModel(model);

    admintable.setRowHeight(25);
    admintable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);

    // prevent user from editing cells
    admintable.setDefaultEditor(Object.class, null);
}
    
    private void loadPatients() {
    try {
        model.setRowCount(0);
        model.setColumnCount(0);

        model.addColumn("Patient ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Status");

        Connection con = getConnection();
        String sql = "SELECT * FROM patients ORDER BY patient_id ASC";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("patient_id"),
                rs.getString("full_name"),
                rs.getInt("age"),
                rs.getString("status")
            });
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Failed to load patients.");
    }
}
    private void loadUsers() {
    try {
        model.setRowCount(0);
        model.setColumnCount(0);

        model.addColumn("User ID");
        model.addColumn("Username");
        model.addColumn("Role");

        Connection con = getConnection();
        String sql = "SELECT * FROM users";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("user_id"),
                rs.getString("username"),
                rs.getString("role")
            });
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Failed to load users.");
    }
}
    private void loadAppointments() {
    try {
        model.setRowCount(0);
        model.setColumnCount(0);

        model.addColumn("App ID");
        model.addColumn("Patient ID");
        model.addColumn("Date");
        model.addColumn("Status");

        Connection con = getConnection();
        String sql = "SELECT * FROM appointments";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("app_id"),
                rs.getInt("patient_id"),
                rs.getDate("Appointment_Date"),
                rs.getString("status")
            });
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Failed to load appointments.");
    }
}
    private void loadFeedbacks() {
    try {
        model.setRowCount(0);
        model.setColumnCount(0);

        model.addColumn("Feedback ID");
        model.addColumn("User ID");
        model.addColumn("Message");
        model.addColumn("Rating");

        Connection con = getConnection();
        String sql = "SELECT * FROM feedbacks";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("feedback_id"),
                rs.getInt("user_id"),
                rs.getString("message"),
                rs.getString("rating")
            });
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Failed to load feedbacks.");
    }
}
    
  private void loadQueue() {
    try {
        model.setRowCount(0);
        model.setColumnCount(0);

        model.addColumn("Patient ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Status");

        Connection con = getConnection();
        String sql = "SELECT * FROM patients WHERE status='WAITING' ORDER BY patient_id ASC";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("patient_id"),
                rs.getString("full_name"),
                rs.getInt("age"),
                rs.getString("status")
            });
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Failed to load queue.");
    }
}  
  private int getSelectedId() {
    int row = admintable.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row.");
        return -1;
    }

    return (int) model.getValueAt(row, 0);
}
  private void approveAppointment() {
    int row = admintable.getSelectedRow();
    if (row == -1) return;

    int appId = (int) model.getValueAt(row, 0);

    try {
        Connection con = getConnection();
        String sql = "UPDATE appointments SET status='APPROVED' WHERE app_id=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, appId);
        pst.executeUpdate();

        loadAppointments();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

private void rejectAppointment() {
    int row = admintable.getSelectedRow();
    if (row == -1) return;

    int appId = (int) model.getValueAt(row, 0);

    try {
        Connection con = getConnection();
        String sql = "UPDATE appointments SET status='REJECTED' WHERE app_id=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, appId);
        pst.executeUpdate();

        loadAppointments();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

private void markPatientDone() {
    int row = admintable.getSelectedRow();
    if (row == -1) return;

    int patientId = (int) model.getValueAt(row, 0);

    try {
        Connection con = getConnection();
        String sql = "UPDATE patients SET status='DONE' WHERE patient_id=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, patientId);
        pst.executeUpdate();

        loadPatients(); // refresh queue
    } catch (Exception e) {
        e.printStackTrace();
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

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        admintable = new javax.swing.JTable();
        reject = new javax.swing.JButton();
        done = new javax.swing.JButton();
        approve = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        mngapp = new javax.swing.JButton();
        mngpts = new javax.swing.JButton();
        mnguser = new javax.swing.JButton();
        mngfeed = new javax.swing.JButton();
        viewqueue = new javax.swing.JButton();
        out = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        admintable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(admintable);

        reject.setBackground(new java.awt.Color(204, 0, 0));
        reject.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        reject.setForeground(new java.awt.Color(255, 255, 255));
        reject.setText("Reject");
        reject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rejectActionPerformed(evt);
            }
        });

        done.setBackground(new java.awt.Color(204, 204, 0));
        done.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        done.setForeground(new java.awt.Color(255, 255, 255));
        done.setText("Mark Done");
        done.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                doneActionPerformed(evt);
            }
        });

        approve.setBackground(new java.awt.Color(0, 153, 0));
        approve.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        approve.setForeground(new java.awt.Color(255, 255, 255));
        approve.setText("Approve");
        approve.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                approveActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(0, 0, 204));

        mngapp.setBackground(new java.awt.Color(51, 255, 255));
        mngapp.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mngapp.setForeground(new java.awt.Color(0, 0, 204));
        mngapp.setText("Manage Appointment");
        mngapp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mngappActionPerformed(evt);
            }
        });

        mngpts.setBackground(new java.awt.Color(51, 255, 255));
        mngpts.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mngpts.setForeground(new java.awt.Color(0, 0, 204));
        mngpts.setText("Manage Patients");
        mngpts.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mngptsActionPerformed(evt);
            }
        });

        mnguser.setBackground(new java.awt.Color(51, 255, 255));
        mnguser.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mnguser.setForeground(new java.awt.Color(0, 0, 204));
        mnguser.setText("Manage User");
        mnguser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnguserActionPerformed(evt);
            }
        });

        mngfeed.setBackground(new java.awt.Color(51, 255, 255));
        mngfeed.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mngfeed.setForeground(new java.awt.Color(0, 0, 204));
        mngfeed.setText("Feedbacks");
        mngfeed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mngfeedActionPerformed(evt);
            }
        });

        viewqueue.setBackground(new java.awt.Color(51, 255, 255));
        viewqueue.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        viewqueue.setForeground(new java.awt.Color(0, 0, 204));
        viewqueue.setText("View Queue");
        viewqueue.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewqueueActionPerformed(evt);
            }
        });

        out.setText("Logout");
        out.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                outActionPerformed(evt);
            }
        });

        jLabel1.setBackground(new java.awt.Color(51, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Clinic Tech Assistant");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(out))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(mngpts, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mngapp)
                            .addComponent(mnguser, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(viewqueue, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mngfeed, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(62, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(jLabel1)
                .addGap(117, 117, 117)
                .addComponent(mngapp)
                .addGap(40, 40, 40)
                .addComponent(mngpts)
                .addGap(49, 49, 49)
                .addComponent(mnguser)
                .addGap(46, 46, 46)
                .addComponent(viewqueue)
                .addGap(49, 49, 49)
                .addComponent(mngfeed)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 169, Short.MAX_VALUE)
                .addComponent(out)
                .addContainerGap())
        );

        jLabel2.setBackground(new java.awt.Color(0, 0, 204));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 204));
        jLabel2.setText("Clinic Tech Assistant");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(167, 167, 167))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(27, 27, 27)
                                .addComponent(approve)
                                .addGap(74, 74, 74)
                                .addComponent(reject)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(done))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(28, 28, 28))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jLabel2)
                        .addGap(49, 49, 49)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(approve)
                            .addComponent(reject)
                            .addComponent(done)))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(19, 19, 19))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(19, 19, 19))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mngptsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mngptsActionPerformed
         loadPatients();
    }//GEN-LAST:event_mngptsActionPerformed

    private void mngappActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mngappActionPerformed
      
         loadAppointments();

    }//GEN-LAST:event_mngappActionPerformed

    private void mnguserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnguserActionPerformed
         loadUsers();
    }//GEN-LAST:event_mnguserActionPerformed

    private void mngfeedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mngfeedActionPerformed
      loadFeedbacks();
    }//GEN-LAST:event_mngfeedActionPerformed

    private void viewqueueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewqueueActionPerformed
        loadQueue();
    }//GEN-LAST:event_viewqueueActionPerformed

    private void approveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_approveActionPerformed
        approveAppointment();
    }//GEN-LAST:event_approveActionPerformed

    private void rejectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rejectActionPerformed
       rejectAppointment();
    }//GEN-LAST:event_rejectActionPerformed

    private void doneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_doneActionPerformed
       markPatientDone();
    }//GEN-LAST:event_doneActionPerformed

    private void outActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_outActionPerformed
      

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Logout Confirmation",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        // open login dashboard
        new LogIn().setVisible(true);

        // close admin dashboard
        this.dispose();
    }

    }//GEN-LAST:event_outActionPerformed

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
            java.util.logging.Logger.getLogger(AdminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable admintable;
    private javax.swing.JButton approve;
    private javax.swing.JButton done;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton mngapp;
    private javax.swing.JButton mngfeed;
    private javax.swing.JButton mngpts;
    private javax.swing.JButton mnguser;
    private javax.swing.JButton out;
    private javax.swing.JButton reject;
    private javax.swing.JButton viewqueue;
    // End of variables declaration//GEN-END:variables
}
