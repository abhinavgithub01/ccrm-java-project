package edu.ccrm.io;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.service.DataService;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileService {
    private static final String EXPORT_DIR = "exported_data";

    public void importData(DataService dataService, String studentFile, String courseFile) {
        System.out.println("Importing data...");
        // This is a simplified import. A real app would have more robust error handling.
        try (Stream<String> lines = Files.lines(Paths.get(studentFile))) {
            lines.map(line -> line.split(","))
                 .forEach(p -> dataService.addStudent(new Student(Integer.parseInt(p[0]), p[1], p[2], p[3])));
            System.out.println("Students imported successfully.");
        } catch (IOException e) {
            System.err.println("Error importing students: " + e.getMessage());
        }
        // Similar logic for courses, instructors etc. would be here
    }

    public void exportData(DataService dataService) {
        System.out.println("Exporting data...");
        try {
            Path exportPath = Paths.get(EXPORT_DIR);
            if (!Files.exists(exportPath)) Files.createDirectories(exportPath);

            // Export Students
            List<String> studentLines = dataService.getAllStudents().stream()
                .map(s -> String.join(",", String.valueOf(s.getId()), s.getFullName(), s.getEmail(), s.getRegNo()))
                .collect(Collectors.toList());
            Files.write(exportPath.resolve("students.csv"), studentLines);

            // Export Courses
            List<String> courseLines = dataService.getAllCourses().stream()
                .map(c -> String.join(",", c.getCode(), c.getTitle(), c.getDepartment()))
                .collect(Collectors.toList());
            Files.write(exportPath.resolve("courses.csv"), courseLines);

            System.out.println("Data exported successfully to '" + EXPORT_DIR + "' folder.");
        } catch (IOException e) {
            System.err.println("Error exporting data: " + e.getMessage());
        }
    }

    public void backupData() {
        String baseDir = AppConfig.getInstance().getBackupDirectory();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        Path backupPath = Paths.get(baseDir, "backup-" + timestamp);
        Path sourcePath = Paths.get(EXPORT_DIR);

        if (!Files.exists(sourcePath)) {
            System.out.println("No data to back up. Please export data first.");
            return;
        }

        try (Stream<Path> stream = Files.walk(sourcePath)) {
            Files.createDirectories(backupPath);
            stream.forEach(source -> {
                try {
                    Files.copy(source, backupPath.resolve(sourcePath.relativize(source)), StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    System.err.println("Could not copy file: " + source);
                }
            });
            System.out.println("Backup created successfully at: " + backupPath);
        } catch (IOException e) {
            System.err.println("An error occurred during backup: " + e.getMessage());
        }
    }
}