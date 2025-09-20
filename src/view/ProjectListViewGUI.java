package src.view;

import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import src.controller.ProjectController;
import src.controller.PledgeController;
import src.controller.RewardController;
import src.model.Project;
import src.model.RewardTier;

public class ProjectListViewGUI extends JFrame {
    private ProjectController projectController;
    private RewardController rewardController;
    private PledgeController pledgeController;

    private JTable table;
    private DefaultTableModel tableModel;

    public ProjectListViewGUI(ProjectController pc, RewardController rc, PledgeController plc) {
        this.projectController = pc;
        this.rewardController = rc;
        this.pledgeController = plc;

        setTitle("Project List");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Table columns
        String[] columns = {"ID", "Name", "Category", "Goal", "Current", "Deadline"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // table ไม่ editable
            }
        };
        table = new JTable(tableModel);
        refreshTable(projectController.getAllProjects());

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Panel สำหรับปุ่ม - จัด layout ให้ปุ่มซ้าย/ขวา
        JPanel panel = new JPanel(new BorderLayout());

        // Sub-panel ซ้าย - ปุ่ม refresh และ search
        JPanel leftPanel = new JPanel();
        JButton btnRefresh = new JButton("Refresh");
        JButton btnSearch = new JButton("Search by Name");
        leftPanel.add(btnRefresh);
        leftPanel.add(btnSearch);
        panel.add(leftPanel, BorderLayout.WEST);

        // Sub-panel ขวา - ปุ่ม view details และ view statistics
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnViewDetails = new JButton("View Project Details");
        JButton btnViewStatistics = new JButton("View Statistics");
        rightPanel.add(btnViewDetails);
        rightPanel.add(btnViewStatistics);
        panel.add(rightPanel, BorderLayout.EAST);

        add(panel, BorderLayout.SOUTH);

        // Action listeners
        btnRefresh.addActionListener(e -> refreshTable(projectController.getAllProjects()));

        btnSearch.addActionListener(e -> {
            String keyword = JOptionPane.showInputDialog(this, "Enter keyword:");
            if (keyword != null) {
                List<Project> result = projectController.searchByName(keyword);
                refreshTable(result);
            }
        });

        btnViewDetails.addActionListener(e -> openSelectedProject());

        btnViewStatistics.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                StatisticView statsView = new StatisticView(pledgeController);
                statsView.setVisible(true);
            });
        });
    }

    private void refreshTable(List<Project> projects) {
        tableModel.setRowCount(0);
        for (Project p : projects) {
            tableModel.addRow(new Object[]{
                    p.getProjectId(),
                    p.getName(),
                    p.getCategory(),
                    p.getGoalAmount(),
                    p.getCurrentAmount(),
                    p.getDeadline()
            });
        }
    }

    private void openSelectedProject() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a project!");
            return;
        }

        String projectId = (String) tableModel.getValueAt(selectedRow, 0);
        Project project = projectController.getProjectById(projectId);

        List<RewardTier> rewards = rewardController.getRewardsByProject(projectId);

        SwingUtilities.invokeLater(() -> {
            ProjectDetailViewGUI detailView = new ProjectDetailViewGUI(projectController, pledgeController, rewards, project);
            detailView.setVisible(true);
        });
    }
}
