package src;

import javax.swing.SwingUtilities;

import src.controller.AuthController;
import src.view.AuthView;

public class Main{
    public static void main(String[] args) {
        // โหลด AuthController
        AuthController authController = new AuthController();

        SwingUtilities.invokeLater(() -> {
            // เปิดหน้า login
            AuthView loginView = new AuthView(authController);
            loginView.setVisible(true);

        });
    }
}