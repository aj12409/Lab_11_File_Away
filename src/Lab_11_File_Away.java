import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;

public class Lab_11_File_Away {
    public static void main(String[] args) {
        // Run the file chooser on the Swing Event Dispatch Thread
        SwingUtilities.invokeLater(() -> runFileSummary());
    }

    private static void runFileSummary() {
        JFileChooser chooser = new JFileChooser(new File(System.getProperty("user.dir")));
        chooser.setDialogTitle("Select a Text File");
        chooser.setFileFilter(new FileNameExtensionFilter("Text Files (*.txt, *.csv, *.log, *.md)", "txt", "csv", "log", "md"));

        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting program.");
            return;
        }

        File selectedFile = chooser.getSelectedFile();
        Path filePath = selectedFile.toPath();

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineCount++;
                charCount += line.length();

                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    String[] words = trimmed.split("\\s+");
                    wordCount += words.length;
                }
            }

            printSummaryReport(selectedFile.getName(), lineCount, wordCount, charCount);

        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found -> " + selectedFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error reading file -> " + e.getMessage());
        }
    }

    private static void printSummaryReport(String fileName, int lines, int words, int characters) {
        System.out.println("=== File Summary Report ===");
        System.out.println("File Name:  " + fileName);
        System.out.println("Lines:      " + lines);
        System.out.println("Words:      " + words);
        System.out.println("Characters: " + characters);
    }
}
