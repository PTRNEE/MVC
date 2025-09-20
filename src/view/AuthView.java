package src.view;

import javax.swing.*;
import java.awt.*;

import src.controller.AuthController;
import src.controller.PledgeController;
import src.controller.ProjectController;
import src.controller.RewardController;

public class AuthView extends JFrame {
    private AuthController authController;

    public AuthView(AuthController authController) {
        this.authController = authController;

        setTitle("Login");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel lblUsername = new JLabel("Username:");
        JTextField txtUsername = new JTextField();
        JLabel lblPassword = new JLabel("Password:");
        JPasswordField txtPassword = new JPasswordField();

        JButton btnLogin = new JButton("Login");

        add(lblUsername);
        add(txtUsername);
        add(lblPassword);
        add(txtPassword);
        add(new JLabel()); // empty cell
        add(btnLogin);

        btnLogin.addActionListener(e -> {
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword()).trim();

            if (authController.login(username, password)) {
                JOptionPane.showMessageDialog(this, "Login Successful!");

                // สร้าง controller อื่น ๆ
                ProjectController pc = new ProjectController();
                RewardController rc = new RewardController();
                PledgeController plc = new PledgeController(pc, rc.getAllRewards());

                // เปิด ProjectListView
                ProjectListViewGUI projectListView = new ProjectListViewGUI(pc, rc, plc);
                projectListView.setVisible(true);

                // ปิด login
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!");
            }
        });
    }
}
