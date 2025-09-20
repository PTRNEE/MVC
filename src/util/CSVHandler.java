package src.util;

import java.io.*;
import java.util.*;

public class CSVHandler {
    // อ่านไฟล์ CSV แล้ว return เป็น List<String[]>
    public static List<String[]> readCSV(String filePath) {
        List<String[]> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) { // ข้าม header
                    isHeader = false;
                    continue;
                }
                String[] values = line.split(",");
                data.add(values);
            }
        } catch (IOException e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }
        return data;
    }

    // เขียน List<String[]> กลับไปเป็นไฟล์ CSV
    public static void writeCSV(String filePath, List<String[]> data, String header) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            if (header != null && !header.isEmpty()) {
                bw.write(header);
                bw.newLine();
            }
            for (String[] row : data) {
                bw.write(String.join(",", row));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing CSV: " + e.getMessage());
        }
    }
}
