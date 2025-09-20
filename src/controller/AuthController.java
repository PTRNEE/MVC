package src.controller;

import java.util.ArrayList;
import java.util.List;

import src.model.User;
import src.util.CSVHandler;

public class AuthController {
    private List<User> users;
    private final String FILE_PATH = "data/users.csv";

    public AuthController() {
        loadUsers();
    }

    private void loadUsers() {
        users = new ArrayList<>();
        List<String[]> rows = CSVHandler.readCSV(FILE_PATH);
        for (String[] row : rows) {
            if (row.length >= 3) {
                users.add(User.fromCSV(row));
            }
        }
    }

    // ตรวจสอบ login
    public boolean login(String username, String password) {
        return users.stream().anyMatch(u -> 
                u.getUsername().equals(username) && u.getPassword().equals(password));
    }
}
