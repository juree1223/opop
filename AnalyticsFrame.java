package test;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.border.LineBorder;

public class ForgotPassword extends JFrame {
    public ForgotPassword() {
        
        setTitle("Forgot Password - E-Parking System");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout()); 

       
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new LineBorder(Color.GRAY));
        mainPanel.setPreferredSize(new Dimension(400,500));

       
        JPanel header = new JPanel(new GridLayout(2,1));
        header.setBackground(new Color(245,73,0));
        header.setPreferredSize(new Dimension(400,70));
        JLabel title = new JLabel("E-Parking System", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif",Font.BOLD,30));
        JLabel subtitle = new JLabel("Reset Your Password", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif",Font.BOLD,15));
        header.add(title);
        header.add(subtitle);

       
        JPanel body = new JPanel();
        body.setBackground(Color.WHITE);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBorder(BorderFactory.createEmptyBorder(50,30,50,30));

      
        JPanel emailPanel = new JPanel();
        emailPanel.setBackground(Color.WHITE);
        emailPanel.setLayout(new BoxLayout(emailPanel, BoxLayout.Y_AXIS));
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField emailField = new JTextField();
        emailField.setMaximumSize(new Dimension(250,30));
        emailField.setAlignmentX(Component.CENTER_ALIGNMENT);
        emailPanel.add(emailLabel);
        emailPanel.add(Box.createVerticalStrut(5));
        emailPanel.add(emailField);

        
        JPanel passPanel = new JPanel();
        passPanel.setBackground(Color.WHITE);
        passPanel.setLayout(new BoxLayout(passPanel, BoxLayout.Y_AXIS));
        JLabel passLabel = new JLabel("New Password:");
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPasswordField passField = new JPasswordField();
        passField.setMaximumSize(new Dimension(250,30));
        passField.setAlignmentX(Component.CENTER_ALIGNMENT);
        passPanel.add(passLabel);
        passPanel.add(Box.createVerticalStrut(5));
        passPanel.add(passField);

      
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        JButton resetBtn = new JButton("Reset Password");
        resetBtn.setBackground(new Color(245,73,0));
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setMaximumSize(new Dimension(250,40));
        resetBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.add(resetBtn);

       
        JLabel backLabel = new JLabel("Back to Login");
        backLabel.setForeground(Color.BLUE);
        backLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

       
        body.add(emailPanel);
        body.add(Box.createVerticalStrut(20));
        body.add(passPanel);
        body.add(Box.createVerticalStrut(30));
        body.add(buttonPanel);
        body.add(Box.createVerticalStrut(15));
        body.add(backLabel);

       
        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(body, BorderLayout.CENTER);
        add(mainPanel);

       
        resetBtn.addActionListener(e -> {
            String email = emailField.getText();
            String newPassword = new String(passField.getPassword());

            if(email.isEmpty() || newPassword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill both fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (Connection conn = DBConnection.getConnection()) {
                String checkSql = "SELECT * FROM users WHERE email=?";
                PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                checkStmt.setString(1, email);
                ResultSet rs = checkStmt.executeQuery();

                if(rs.next()) {
                    String updateSql = "UPDATE users SET password=? WHERE email=?";
                    PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                    updateStmt.setString(1, newPassword);
                    updateStmt.setString(2, email);
                    int rows = updateStmt.executeUpdate();

                    if(rows > 0) {
                        JOptionPane.showMessageDialog(this, "Password reset successfully!");
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to reset password", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Email not found", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException | ClassNotFoundException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

       
        backLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                
                dispose();
            }
        });

        setVisible(true);
    }
}