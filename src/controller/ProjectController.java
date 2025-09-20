package src.controller;

import java.util.*;
import java.util.stream.Collectors;

import src.model.Project;
import src.util.CSVHandler;

public class ProjectController {
    private List<Project> projects;
    private final String FILE_PATH = "data/projects.csv";

    public ProjectController() {
        loadProjects();
    }

    // โหลด project จาก CSV
    private void loadProjects() {
        projects = new ArrayList<>();
        List<String[]> rows = CSVHandler.readCSV(FILE_PATH);
        for (String[] row : rows) {
            if (row.length >= 6) {
                projects.add(Project.fromCSV(row));
            }
        }
    }

    // บันทึก project กลับ CSV
    private void saveProjects() {
        List<String[]> data = new ArrayList<>();
        for (Project p : projects) {
            data.add(p.toCSV());
        }
        CSVHandler.writeCSV(FILE_PATH, data, "project_id,name,category,goal_amount,deadline,current_amount");
    }

    // ดึง project ทั้งหมด
    public List<Project> getAllProjects() {
        return projects;
    }

    // ค้นหา project ตามชื่อ
    public List<Project> searchByName(String keyword) {
        return projects.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // กรองตามหมวดหมู่
    public List<Project> filterByCategory(String category) {
        return projects.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // เรียง project
    public List<Project> sortProjects(String sortBy) {
        List<Project> sorted = new ArrayList<>(projects);
        switch (sortBy.toLowerCase()) {
            case "newest":
                sorted.sort((a, b) -> b.getDeadline().compareTo(a.getDeadline())); // สมมติ deadline ใหม่ = ล่าสุด
                break;
            case "ending":
                sorted.sort(Comparator.comparing(Project::getDeadline));
                break;
            case "mostfunded":
                sorted.sort((a, b) -> Double.compare(b.getCurrentAmount(), a.getCurrentAmount()));
                break;
            default:
                break;
        }
        return sorted;
    }

    // อัปเดตยอดเงิน project
    public void updateCurrentAmount(String projectId, double amount) {
        for (Project p : projects) {
            if (p.getProjectId().equals(projectId)) {
                p.setCurrentAmount(p.getCurrentAmount() + amount);
                saveProjects();
                break;
            }
        }
    }

    // ดึง project ตาม ID
    public Project getProjectById(String projectId) {
        for (Project p : projects) {
            if (p.getProjectId().equals(projectId)) {
                return p;
            }
        }
        return null;
    }
}
