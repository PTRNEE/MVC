package src.model;

public class User {
    private String userId;
    private String username;
    private String password;  // สำหรับ demo ง่าย ๆ เราเก็บเป็น plain text

    // Constructor
    public User(String userId, String username, String password) {
        this.userId = userId;
        this.username = username;
        this.password = password;
    }

    // Factory method: แปลงจาก CSV
    public static User fromCSV(String[] row) {
        String userId = row[0];
        String username = row[1];
        String password = row[2];
        return new User(userId, username, password);
    }

    // แปลงกลับเป็น CSV
    public String[] toCSV() {
        return new String[]{userId, username, password};
    }

    // Getter & Setter
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return String.format("User[id=%s, username=%s]", userId, username);
    }
}
