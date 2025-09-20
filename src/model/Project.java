package src.model;

public class Project {
    private String projectId;
    private String name;
    private String category;
    private double goalAmount;
    private String deadline;       // เก็บเป็น String (yyyy-MM-dd) เพื่อให้ง่ายตอนอ่านจาก CSV
    private double currentAmount;

    // Constructor
    public Project(String projectId, String name, String category, double goalAmount, String deadline, double currentAmount) {
        this.projectId = projectId;
        this.name = name;
        this.category = category;
        this.goalAmount = goalAmount;
        this.deadline = deadline;
        this.currentAmount = currentAmount;
    }

    // Factory method: แปลงจาก String[] (อ่านมาจาก CSV)
    public static Project fromCSV(String[] row) {
        String projectId = row[0];
        String name = row[1];
        String category = row[2];
        double goalAmount = Double.parseDouble(row[3]);
        String deadline = row[4];
        double currentAmount = Double.parseDouble(row[5]);
        return new Project(projectId, name, category, goalAmount, deadline, currentAmount);
    }

    // แปลงกลับเป็น String[] (สำหรับเขียนลง CSV)
    public String[] toCSV() {
        return new String[]{
            projectId, 
            name, 
            category, 
            String.valueOf(goalAmount), 
            deadline, 
            String.valueOf(currentAmount)
        };
    }

    // Getter & Setter
    public String getProjectId() { return projectId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getGoalAmount() { return goalAmount; }
    public String getDeadline() { return deadline; }
    public double getCurrentAmount() { return currentAmount; }

    public void setCurrentAmount(double currentAmount) {
        this.currentAmount = currentAmount;
    }

    @Override
    public String toString() {
        return String.format("Project[id=%s, name=%s, category=%s, goal=%.2f, deadline=%s, current=%.2f]",
                projectId, name, category, goalAmount, deadline, currentAmount);
    }
}
