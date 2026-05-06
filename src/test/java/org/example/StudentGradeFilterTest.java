package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.nio.file.*;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentGradeFilterTest {

    private Path inputFile;
    private Path outputFile;

    private static final List<String> STUDENT_DATA = Arrays.asList(
            "Anna Kowalska 5",
            "Piotr Nowak 4",
            "Maria Wisniewska 5",
            "Tomasz Zajac 3",
            "Katarzyna Lewandowska 5",
            "Michal Wojcik 2",
            "Agnieszka Kaminska 4",
            "Bartosz Kowalczyk 5"
    );

    private static final List<String> EXPECTED_GRADE_5 = Arrays.asList(
            "Anna Kowalska 5",
            "Maria Wisniewska 5",
            "Katarzyna Lewandowska 5",
            "Bartosz Kowalczyk 5"
    );

    @BeforeEach
    void prepareTemporaryFiles() throws IOException {
        inputFile = Files.createTempFile("students_input_", ".txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(inputFile.toFile()))) {
            for (String line : STUDENT_DATA) {
                writer.write(line);
                writer.newLine();
            }
        }
        outputFile = Files.createTempFile("students_output_", ".txt");
    }

    @Test
    void testFilterStudentsWithGrade5() throws IOException {
        StudentGradeFilter.filterStudentsWithGrade5(
                inputFile.toString(),
                outputFile.toString());

        List<String> actualLines = Files.readAllLines(outputFile);

        assertEquals(EXPECTED_GRADE_5, actualLines,
                "Output file should contain only students with grade 5");
    }

    @Test
    void testNoStudentsWithGrade5() throws IOException {
        List<String> noFives = Arrays.asList(
                "Abbas Asanov 3",
                "Ewa Kowalska 4",
                "Adam Zielinski 2"
        );
        Files.write(inputFile, noFives);

        StudentGradeFilter.filterStudentsWithGrade5(
                inputFile.toString(),
                outputFile.toString());

        List<String> actualLines = Files.readAllLines(outputFile);
        assertEquals(0, actualLines.size(),
                "Output file should be empty when no student has grade 5");
    }

    @Test
    void testRegexDoesNotMatchGradesContaining5AsSubstring() throws IOException {
        List<String> mixedData = Arrays.asList(
                "Student One 15",
                "Student Two 5",
                "Student Three 50",
                "Student Four 4"
        );
        Files.write(inputFile, mixedData);

        List<String> expected = List.of("Student Two 5");

        StudentGradeFilter.filterStudentsWithGrade5(
                inputFile.toString(),
                outputFile.toString());

        List<String> actualLines = Files.readAllLines(outputFile);
        assertEquals(expected, actualLines,
                "Regex must use word boundaries so 15 and 50 are not matched");
    }
}