package org.example;

import java.io.*;
import java.nio.file.*;
import java.util.regex.*;

public class StudentGradeFilter {

    private static final Pattern GRADE_5_PATTERN =
            Pattern.compile(".*\\b5\\b.*", Pattern.DOTALL);

    public static void filterStudentsWithGrade5(String inputFilePath,
                                                String outputFilePath) throws IOException {
        try (
                BufferedReader reader = new BufferedReader(new FileReader(inputFilePath));
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = GRADE_5_PATTERN.matcher(line);
                if (matcher.matches()) {
                    writer.write(line);
                    writer.newLine();
                }
            }
        }
    }
}