/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package UI;

import Code.DottedBorder;
import Code.Employee;
import Code.Session;
import DBA.Database;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import java.awt.dnd.*;
import java.awt.datatransfer.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import javax.swing.JFileChooser;

/**
 *
 * @author afker
 */
public class AdminDashboard extends javax.swing.JFrame {

    /**
     * Creates new form Dashboard
     */
    public AdminDashboard() {

        initComponents();
        showAllEmployess();
        showAllSales();
        wrapperFileUpload.setBorder(new DottedBorder(Color.LIGHT_GRAY));
        wrapperAddNewEmployee.setBorder(new DottedBorder(Color.LIGHT_GRAY));

        new DropTarget(wrapperFileUpload, new DropTargetListener() {
            @Override
            public void dragEnter(DropTargetDragEvent dtde) {
                // Optional: change border color or show "Drop here"
                wrapperFileUpload.setBackground(new Color(232, 240, 245));
                wrapperFileUpload.setBorder(new DottedBorder(new Color(114, 160, 193)));
            }

            @Override
            public void dragOver(DropTargetDragEvent dtde) {
                // Optional: live feedback while dragging
            }

            @Override
            public void dropActionChanged(DropTargetDragEvent dtde) {
            }

            @Override
            public void dragExit(DropTargetEvent dte) {
                // Optional: reset border or feedback
                wrapperFileUpload.setBackground(new Color(242, 242, 242));
                wrapperFileUpload.setBorder(new DottedBorder(Color.LIGHT_GRAY));
            }

            @Override
            public void drop(DropTargetDropEvent dtde) {
                wrapperFileUpload.setBorder(new DottedBorder(Color.LIGHT_GRAY));
                try {
                    dtde.acceptDrop(DnDConstants.ACTION_COPY);
                    Transferable transferable = dtde.getTransferable();
                    List<File> droppedFiles = (List<File>) transferable.getTransferData(DataFlavor.javaFileListFlavor);

                    for (File file : droppedFiles) {
                        if (file.getName().toLowerCase().endsWith(".csv")) {
                            // Trigger your upload logic here

                            System.out.println("Dropped file: " + file.getAbsolutePath());
                            // my work starts here
                            String filePath = file.getAbsolutePath();
                            int totalRows = 0;
                            try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
                                String line;

                                boolean firstRow = true;
                                while ((line = br.readLine()) != null) {
                                    if (firstRow) {
                                        firstRow = false;
                                        continue;
                                    }
                                    totalRows++;

                                    String[] values = line.split(",");
                                    for (int i = 0; i < values.length; i++) {
                                        System.out.print(values[i] + " \t");
                                    }
                                    System.out.println("");
                                    try {
                                        Connection con = Database.getConnection();
                                        PreparedStatement pst;
                                        String query = "Insert Into Sales (customer_id, product_id, product_name, quantity, price_per_unit, date, total_price, region) Values (?,?,?,?,?,?,?,?)";

                                        //String, String, String, Int, Double, String, Double, String
                                        pst = con.prepareStatement(query);

                                        pst.setString(1, values[1]);
                                        pst.setString(2, values[2]);
                                        pst.setString(3, values[3]);
                                        pst.setInt(4, Integer.parseInt(values[4]));
                                        pst.setDouble(5, Double.parseDouble(values[5]));
                                        pst.setString(6, values[6]);
                                        pst.setDouble(7, Double.parseDouble(values[7]));
                                        pst.setString(8, values[8]);

                                        pst.executeUpdate();
                                        //JOptionPane.showMessageDialog(null, "Added");

                                    } catch (Exception e) {
                                        JOptionPane.showMessageDialog(null, e);
                                    }
                                }

                                JOptionPane.showMessageDialog(null, (totalRows + " rows of sales data Added"));
                            } catch (IOException e) {
                                JOptionPane.showMessageDialog(null, e);
                            }

                            // TODO: Call your method to read/process/upload the file
                        } else {
                            System.out.println("Not a CSV file: " + file.getName());
                        }
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }

    public void showAllEmployess() {
        String url = "Select * from Employees";
        try {
            Connection con = DBA.Database.getConnection();
            PreparedStatement pst = con.prepareStatement(url);
            ResultSet rs = pst.executeQuery();
            DefaultTableModel model = (DefaultTableModel) tblEmployees.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new String[]{rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(6)});
            }
        } catch (Exception e) {
            System.out.println("Error");
        }
    }

    public void showAllSales() {
        String url = "Select * from Sales";
        int totalRows = 0;
        try {
            Connection con = DBA.Database.getConnection();
            PreparedStatement pst = con.prepareStatement(url);
            ResultSet rs = pst.executeQuery();
            DefaultTableModel model = (DefaultTableModel) tblSales.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                totalRows++;
                model.addRow(new String[]{rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9)});
            }
            lblTotalRows.setText("Total Rows: " + totalRows);
        } catch (Exception e) {
            System.out.println("Error");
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

        pnlContainer = new javax.swing.JTabbedPane();
        pnlSalesData = new javax.swing.JPanel();
        wrapper = new javax.swing.JTabbedPane();
        pnlAddData = new javax.swing.JPanel();
        wrapperFileUpload = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubTitle = new javax.swing.JLabel();
        btnUpload = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        pnlViewData = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblSales = new javax.swing.JTable();
        lblTotalRows = new javax.swing.JLabel();
        pnlEmployees = new javax.swing.JPanel();
        wrapperB = new javax.swing.JTabbedPane();
        pnlAllEmployees = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEmployees = new javax.swing.JTable();
        btnViewMoreInfo = new javax.swing.JButton();
        btnDeleteEmployee = new javax.swing.JButton();
        btnRefreshTable = new javax.swing.JButton();
        pnlAddNewEmployee = new javax.swing.JPanel();
        wrapperAddNewEmployee = new javax.swing.JPanel();
        lblPanelTitle = new javax.swing.JLabel();
        lblFirstName = new javax.swing.JLabel();
        txtFirstName = new javax.swing.JTextField();
        lblLastName = new javax.swing.JLabel();
        txtLastName = new javax.swing.JTextField();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JTextField();
        lblPassword1 = new javax.swing.JLabel();
        txtAccountType = new javax.swing.JComboBox<>();
        txtSubmit = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        pnlNavigation = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        userIcon = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        btnProfileSettings = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Admin Dashboard");

        pnlContainer.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        pnlContainer.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        pnlContainer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlContainer.setFont(new java.awt.Font("Inter", 0, 13)); // NOI18N

        wrapper.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        lblTitle.setFont(new java.awt.Font("Inter", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(153, 153, 153));
        lblTitle.setText("Drop your file (.csv) here");

        lblSubTitle.setFont(new java.awt.Font("Inter", 0, 13)); // NOI18N
        lblSubTitle.setForeground(new java.awt.Color(153, 153, 153));
        lblSubTitle.setText("or upload your file here.");

        btnUpload.setBackground(new java.awt.Color(153, 153, 255));
        btnUpload.setFont(new java.awt.Font("Inter", 0, 13)); // NOI18N
        btnUpload.setForeground(new java.awt.Color(255, 255, 255));
        btnUpload.setText("Upload");
        btnUpload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUploadActionPerformed(evt);
            }
        });

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/upload-icon.png"))); // NOI18N

        javax.swing.GroupLayout wrapperFileUploadLayout = new javax.swing.GroupLayout(wrapperFileUpload);
        wrapperFileUpload.setLayout(wrapperFileUploadLayout);
        wrapperFileUploadLayout.setHorizontalGroup(
            wrapperFileUploadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(wrapperFileUploadLayout.createSequentialGroup()
                .addContainerGap(231, Short.MAX_VALUE)
                .addGroup(wrapperFileUploadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, wrapperFileUploadLayout.createSequentialGroup()
                        .addGroup(wrapperFileUploadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(lblSubTitle)
                            .addComponent(btnUpload, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(287, 287, 287))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, wrapperFileUploadLayout.createSequentialGroup()
                        .addComponent(lblTitle)
                        .addGap(204, 204, 204))))
        );
        wrapperFileUploadLayout.setVerticalGroup(
            wrapperFileUploadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, wrapperFileUploadLayout.createSequentialGroup()
                .addGap(81, 81, 81)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 49, Short.MAX_VALUE)
                .addComponent(lblTitle)
                .addGap(18, 18, 18)
                .addComponent(lblSubTitle)
                .addGap(18, 18, 18)
                .addComponent(btnUpload, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(116, 116, 116))
        );

        javax.swing.GroupLayout pnlAddDataLayout = new javax.swing.GroupLayout(pnlAddData);
        pnlAddData.setLayout(pnlAddDataLayout);
        pnlAddDataLayout.setHorizontalGroup(
            pnlAddDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAddDataLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(wrapperFileUpload, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(33, Short.MAX_VALUE))
        );
        pnlAddDataLayout.setVerticalGroup(
            pnlAddDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAddDataLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(wrapperFileUpload, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        wrapper.addTab("     Add Data     ", pnlAddData);

        tblSales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Transaction ID", "Customer ID", "Product ID", "Product Name", "Quantity", "Price per Unit", "Date", "Total Price", "Region"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblSales);
        if (tblSales.getColumnModel().getColumnCount() > 0) {
            tblSales.getColumnModel().getColumn(1).setResizable(false);
            tblSales.getColumnModel().getColumn(2).setResizable(false);
            tblSales.getColumnModel().getColumn(3).setResizable(false);
            tblSales.getColumnModel().getColumn(4).setResizable(false);
            tblSales.getColumnModel().getColumn(5).setResizable(false);
            tblSales.getColumnModel().getColumn(6).setResizable(false);
            tblSales.getColumnModel().getColumn(7).setResizable(false);
            tblSales.getColumnModel().getColumn(8).setResizable(false);
        }

        lblTotalRows.setFont(new java.awt.Font("Inter", 0, 13)); // NOI18N
        lblTotalRows.setText("Total Rows:");
        lblTotalRows.setToolTipText("");

        javax.swing.GroupLayout pnlViewDataLayout = new javax.swing.GroupLayout(pnlViewData);
        pnlViewData.setLayout(pnlViewDataLayout);
        pnlViewDataLayout.setHorizontalGroup(
            pnlViewDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlViewDataLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(pnlViewDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblTotalRows)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        pnlViewDataLayout.setVerticalGroup(
            pnlViewDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlViewDataLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 508, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTotalRows)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        wrapper.addTab("     View Data     ", pnlViewData);

        javax.swing.GroupLayout pnlSalesDataLayout = new javax.swing.GroupLayout(pnlSalesData);
        pnlSalesData.setLayout(pnlSalesDataLayout);
        pnlSalesDataLayout.setHorizontalGroup(
            pnlSalesDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSalesDataLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(wrapper, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlSalesDataLayout.setVerticalGroup(
            pnlSalesDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSalesDataLayout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addComponent(wrapper, javax.swing.GroupLayout.PREFERRED_SIZE, 615, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        pnlContainer.addTab("Sale Data          ", pnlSalesData);

        pnlEmployees.setForeground(new java.awt.Color(255, 255, 255));

        wrapperB.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));

        tblEmployees.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Employee ID", "First Name", "Last Name", "Account"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblEmployees);
        if (tblEmployees.getColumnModel().getColumnCount() > 0) {
            tblEmployees.getColumnModel().getColumn(0).setResizable(false);
            tblEmployees.getColumnModel().getColumn(1).setResizable(false);
            tblEmployees.getColumnModel().getColumn(2).setResizable(false);
            tblEmployees.getColumnModel().getColumn(3).setResizable(false);
        }

        btnViewMoreInfo.setText("View more info");
        btnViewMoreInfo.setMargin(new java.awt.Insets(4, 14, 4, 14));
        btnViewMoreInfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewMoreInfoActionPerformed(evt);
            }
        });

        btnDeleteEmployee.setBackground(new java.awt.Color(102, 102, 255));
        btnDeleteEmployee.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteEmployee.setText("Delete Employee");
        btnDeleteEmployee.setMargin(new java.awt.Insets(4, 14, 4, 14));
        btnDeleteEmployee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteEmployeeActionPerformed(evt);
            }
        });

        btnRefreshTable.setText("Refresh Table");
        btnRefreshTable.setMargin(new java.awt.Insets(4, 14, 4, 14));
        btnRefreshTable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshTableActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlAllEmployeesLayout = new javax.swing.GroupLayout(pnlAllEmployees);
        pnlAllEmployees.setLayout(pnlAllEmployeesLayout);
        pnlAllEmployeesLayout.setHorizontalGroup(
            pnlAllEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAllEmployeesLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlAllEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlAllEmployeesLayout.createSequentialGroup()
                        .addComponent(btnRefreshTable)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnViewMoreInfo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnDeleteEmployee))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 751, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        pnlAllEmployeesLayout.setVerticalGroup(
            pnlAllEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAllEmployeesLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 523, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlAllEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnViewMoreInfo)
                    .addComponent(btnRefreshTable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDeleteEmployee, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        wrapperB.addTab("     All Employees     ", pnlAllEmployees);

        wrapperAddNewEmployee.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblPanelTitle.setFont(new java.awt.Font("Inter", 1, 24)); // NOI18N
        lblPanelTitle.setForeground(new java.awt.Color(30, 30, 30));
        lblPanelTitle.setText("Add New Employee");
        wrapperAddNewEmployee.add(lblPanelTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 29, -1, -1));

        lblFirstName.setText("First Name");
        wrapperAddNewEmployee.add(lblFirstName, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 100, -1, -1));

        txtFirstName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFirstNameActionPerformed(evt);
            }
        });
        wrapperAddNewEmployee.add(txtFirstName, new org.netbeans.lib.awtextra.AbsoluteConstraints(159, 97, 340, -1));

        lblLastName.setText("Last Name");
        wrapperAddNewEmployee.add(lblLastName, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 135, -1, -1));

        txtLastName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtLastNameActionPerformed(evt);
            }
        });
        wrapperAddNewEmployee.add(txtLastName, new org.netbeans.lib.awtextra.AbsoluteConstraints(159, 132, 340, -1));

        lblUsername.setText("Username");
        wrapperAddNewEmployee.add(lblUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 289, -1, -1));

        txtUsername.setText("{Last Name}-{Account Role}");
        txtUsername.setEnabled(false);
        txtUsername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUsernameActionPerformed(evt);
            }
        });
        wrapperAddNewEmployee.add(txtUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(159, 286, 340, -1));

        lblPassword.setText("Password");
        wrapperAddNewEmployee.add(lblPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 324, -1, -1));

        txtPassword.setText("{Last Name}@1234");
        txtPassword.setEnabled(false);
        txtPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPasswordActionPerformed(evt);
            }
        });
        wrapperAddNewEmployee.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(159, 321, 340, -1));

        lblPassword1.setText("Account Type");
        wrapperAddNewEmployee.add(lblPassword1, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 170, -1, -1));

        txtAccountType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "Sales Rep" }));
        wrapperAddNewEmployee.add(txtAccountType, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 167, 340, -1));

        txtSubmit.setBackground(new java.awt.Color(153, 153, 255));
        txtSubmit.setFont(new java.awt.Font("Inter", 1, 13)); // NOI18N
        txtSubmit.setText("Create Account");
        txtSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSubmitActionPerformed(evt);
            }
        });
        wrapperAddNewEmployee.add(txtSubmit, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 420, 132, 34));
        wrapperAddNewEmployee.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 243, 560, 10));

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(153, 153, 153));
        jLabel2.setText("*Username and Password will be Auto Generated and the Employee can change that on their end.");
        wrapperAddNewEmployee.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 370, -1, -1));

        jLabel3.setForeground(new java.awt.Color(153, 153, 153));
        jLabel3.setText("Example:");
        wrapperAddNewEmployee.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 390, -1, -1));

        jLabel4.setForeground(new java.awt.Color(153, 153, 153));
        jLabel4.setText("Last Name: Kamal, Account Type: Admin");
        wrapperAddNewEmployee.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 410, -1, -1));

        jLabel5.setForeground(new java.awt.Color(153, 153, 153));
        jLabel5.setText("Username: Kamal-admin |  Password: Kamal@1234");
        wrapperAddNewEmployee.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 430, -1, -1));

        javax.swing.GroupLayout pnlAddNewEmployeeLayout = new javax.swing.GroupLayout(pnlAddNewEmployee);
        pnlAddNewEmployee.setLayout(pnlAddNewEmployeeLayout);
        pnlAddNewEmployeeLayout.setHorizontalGroup(
            pnlAddNewEmployeeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAddNewEmployeeLayout.createSequentialGroup()
                .addComponent(wrapperAddNewEmployee, javax.swing.GroupLayout.PREFERRED_SIZE, 658, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 132, Short.MAX_VALUE))
        );
        pnlAddNewEmployeeLayout.setVerticalGroup(
            pnlAddNewEmployeeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAddNewEmployeeLayout.createSequentialGroup()
                .addComponent(wrapperAddNewEmployee, javax.swing.GroupLayout.PREFERRED_SIZE, 474, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 114, Short.MAX_VALUE))
        );

        wrapperB.addTab("     Add New Employee     ", pnlAddNewEmployee);

        javax.swing.GroupLayout pnlEmployeesLayout = new javax.swing.GroupLayout(pnlEmployees);
        pnlEmployees.setLayout(pnlEmployeesLayout);
        pnlEmployeesLayout.setHorizontalGroup(
            pnlEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEmployeesLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(wrapperB, javax.swing.GroupLayout.PREFERRED_SIZE, 792, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );
        pnlEmployeesLayout.setVerticalGroup(
            pnlEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEmployeesLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(wrapperB)
                .addContainerGap())
        );

        pnlContainer.addTab("Employees          ", pnlEmployees);

        pnlNavigation.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        lblWelcome.setFont(new java.awt.Font("Inter", 1, 15)); // NOI18N
        lblWelcome.setForeground(new java.awt.Color(30, 30, 30));
        lblWelcome.setText("Welcome");

        userIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/user.png"))); // NOI18N
        userIcon.setMaximumSize(new java.awt.Dimension(27, 27));
        userIcon.setMinimumSize(new java.awt.Dimension(26, 26));
        userIcon.setPreferredSize(new java.awt.Dimension(26, 26));
        userIcon.setRequestFocusEnabled(false);

        jButton1.setBackground(new java.awt.Color(102, 102, 255));
        jButton1.setFont(new java.awt.Font("Inter", 1, 13)); // NOI18N
        jButton1.setText("Log out");
        jButton1.setBorderPainted(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        btnProfileSettings.setText("Profile Settings");
        btnProfileSettings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfileSettingsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlNavigationLayout = new javax.swing.GroupLayout(pnlNavigation);
        pnlNavigation.setLayout(pnlNavigationLayout);
        pnlNavigationLayout.setHorizontalGroup(
            pnlNavigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNavigationLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(userIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblWelcome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnProfileSettings)
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addGap(80, 80, 80))
        );
        pnlNavigationLayout.setVerticalGroup(
            pnlNavigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNavigationLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlNavigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(userIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblWelcome)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
                    .addComponent(btnProfileSettings, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlContainer)
            .addComponent(pnlNavigation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(pnlNavigation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 649, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Login login = new Login();
        login.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnUploadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUploadActionPerformed
        // TODO add your handling code here:
        JFileChooser fileChoose = new JFileChooser();
        fileChoose.setDialogTitle("Select CSV File");
        int totalRows = 0;
        int selectFile = fileChoose.showOpenDialog(null);
        if (selectFile == fileChoose.APPROVE_OPTION) {
            File selectedFile = fileChoose.getSelectedFile();
            String filePath = selectedFile.getAbsolutePath();

            try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
                String line;

                boolean firstRow = true;
                while ((line = br.readLine()) != null) {
                    if (firstRow) {
                        firstRow = false;
                        continue;
                    }
                    totalRows++;

                    String[] values = line.split(",");
                    for (int i = 0; i < values.length; i++) {
                        System.out.print(values[i] + " \t");
                    }
                    System.out.println("");
                    try {
                        Connection con = Database.getConnection();
                        PreparedStatement pst;
                        String query = "Insert Into Sales (customer_id, product_id, product_name, quantity, price_per_unit, date, total_price, region) Values (?,?,?,?,?,?,?,?)";

                        //String, String, String, Int, Double, String, Double, String
                        pst = con.prepareStatement(query);

                        pst.setString(1, values[1]);
                        pst.setString(2, values[2]);
                        pst.setString(3, values[3]);
                        pst.setInt(4, Integer.parseInt(values[4]));
                        pst.setDouble(5, Double.parseDouble(values[5]));
                        pst.setString(6, values[6]);
                        pst.setDouble(7, Double.parseDouble(values[7]));
                        pst.setString(8, values[8]);

                        pst.executeUpdate();
                        //JOptionPane.showMessageDialog(null, "Added");

                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e);
                    }
                }

                JOptionPane.showMessageDialog(null, (totalRows + " rows of sales data Added"));
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, e);
            }

        }

    }//GEN-LAST:event_btnUploadActionPerformed

    private void txtPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPasswordActionPerformed

    private void txtSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSubmitActionPerformed
        // TODO add your handling code here:
        String account;
        String usernameAddOn;
        int accountType = txtAccountType.getSelectedIndex();
        if (accountType == 0) {
            account = "Admin";
            usernameAddOn = "admin";
        } else if (accountType == 1) {
            account = "Sales Rep";
            usernameAddOn = "sales-rep";
        } else {
            account = "";
            usernameAddOn = "";
        }
        String username = txtLastName.getText() + "-" + usernameAddOn;
        String password = txtLastName.getText() + "@1234";

        try {
            Connection con = Database.getConnection();
            PreparedStatement pst;
            String query = "Insert Into Employees (first_name, last_name, username, password, account_type) Values (?,?,?,?,?)";
            pst = con.prepareStatement(query);
            pst.setString(1, txtFirstName.getText());
            pst.setString(2, txtLastName.getText());
            pst.setString(3, username);
            pst.setString(4, password);
            pst.setString(5, account);

            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Account Created Successfully! \nUsername: " + username + "\nPassword: " + password);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_txtSubmitActionPerformed

    private void txtUsernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUsernameActionPerformed

    private void txtFirstNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFirstNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFirstNameActionPerformed

    private void txtLastNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLastNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLastNameActionPerformed

    private void btnViewMoreInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewMoreInfoActionPerformed
        // TODO add your handling code here:
        DefaultTableModel tblModel = (DefaultTableModel) tblEmployees.getModel();

        // delete row
        if (tblEmployees.getSelectedRowCount() == 1) {
            int employeeId = Integer.parseInt(tblEmployees.getValueAt(tblEmployees.getSelectedRow(), 0).toString());
            Employee employee = getEmployeeFromDatabase(employeeId);
            ViewMoreInfo vmi = new ViewMoreInfo(employee);
            vmi.setVisible(true);

        } else {
            if (tblEmployees.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Table is empty");
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row");
            }
        }
    }//GEN-LAST:event_btnViewMoreInfoActionPerformed

    private void btnRefreshTableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshTableActionPerformed
        // TODO add your handling code here:
        showAllEmployess();
    }//GEN-LAST:event_btnRefreshTableActionPerformed

    private void btnDeleteEmployeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteEmployeeActionPerformed
        // TODO add your handling code here:
        DefaultTableModel tblModel = (DefaultTableModel) tblEmployees.getModel();

        // Check if one row is selected
        if (tblEmployees.getSelectedRowCount() == 1) {
            int selectedRow = tblEmployees.getSelectedRow();

            // Get Employee ID from the selected row (assuming ID is in first column, index 0)
            int employeeId = Integer.parseInt(tblEmployees.getValueAt(selectedRow, 0).toString());

            // Confirm before delete
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this employee?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    Connection con = DBA.Database.getConnection();
                    String sql = "DELETE FROM Employees WHERE e_id = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setInt(1, employeeId);

                    int rowsAffected = pst.executeUpdate();

                    if (rowsAffected > 0) {
                        // Successfully deleted from database, now remove from table
                        tblModel.removeRow(selectedRow);
                        JOptionPane.showMessageDialog(this, "Employee deleted successfully!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to delete employee.");
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error deleting employee.");
                }
            }
        } else {
            if (tblEmployees.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Table is empty.");
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            }
        }
    }//GEN-LAST:event_btnDeleteEmployeeActionPerformed

    private void btnProfileSettingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfileSettingsActionPerformed
        // TODO add your handling code here:
        Employee employee = getEmployeeById(Session.currentEmployeeId);

        ProfileSettings profileSettingsForm = new ProfileSettings();
        profileSettingsForm.setProfileData(employee);
        profileSettingsForm.setVisible(true);
    }//GEN-LAST:event_btnProfileSettingsActionPerformed

    public Employee getEmployeeById(int id) {
        Employee employee = null;
        try {
            Connection con = DBA.Database.getConnection();
            String query = "SELECT * FROM Employees WHERE e_id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                employee = new Employee(
                        rs.getInt("e_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("account_type"),
                        rs.getString("username"),
                        rs.getString("password")
                );
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return employee;
    }

    private Employee getEmployeeFromDatabase(int id) {
        Employee employee = null;

        try {
            // Assume you have a JDBC connection already established
            //Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/your_database", "username", "password");
            Connection con = DBA.Database.getConnection();
            String query = "SELECT * FROM Employees WHERE e_id = ?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String accountType = rs.getString("account_type");
                String username = rs.getString("username");
                String password = rs.getString("password");

                employee = new Employee(id, firstName, lastName, accountType, username, password);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error retrieving employee information.");
        }

        return employee;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        FlatLightLaf.setup();

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDeleteEmployee;
    private javax.swing.JButton btnProfileSettings;
    private javax.swing.JButton btnRefreshTable;
    private javax.swing.JButton btnUpload;
    private javax.swing.JButton btnViewMoreInfo;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblFirstName;
    private javax.swing.JLabel lblLastName;
    private javax.swing.JLabel lblPanelTitle;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPassword1;
    private javax.swing.JLabel lblSubTitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTotalRows;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel pnlAddData;
    private javax.swing.JPanel pnlAddNewEmployee;
    private javax.swing.JPanel pnlAllEmployees;
    private javax.swing.JTabbedPane pnlContainer;
    private javax.swing.JPanel pnlEmployees;
    private javax.swing.JPanel pnlNavigation;
    private javax.swing.JPanel pnlSalesData;
    private javax.swing.JPanel pnlViewData;
    private javax.swing.JTable tblEmployees;
    private javax.swing.JTable tblSales;
    private javax.swing.JComboBox<String> txtAccountType;
    private javax.swing.JTextField txtFirstName;
    private javax.swing.JTextField txtLastName;
    private javax.swing.JTextField txtPassword;
    private javax.swing.JButton txtSubmit;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JLabel userIcon;
    private javax.swing.JTabbedPane wrapper;
    private javax.swing.JPanel wrapperAddNewEmployee;
    private javax.swing.JTabbedPane wrapperB;
    private javax.swing.JPanel wrapperFileUpload;
    // End of variables declaration//GEN-END:variables
}
