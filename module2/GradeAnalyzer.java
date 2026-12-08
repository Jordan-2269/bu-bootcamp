import java.io.*;
import java.util.ArrayList;

/**
 * GradeAnalyzer reads integer scores (0-100) from scores.txt, computes
 * statistics, counts grade bands, and writes a summary to report.txt
 * while also printing it to the terminal.
 */
public class GradeAnalyzer {

    // Counts lines that could not be used as scores (set by readScores)
    private static int invalidCount = 0;

    public static void main(String[] args) {
        String inputFile = "scores.txt";
        String outputFile = "report.txt";

        // Step 1: read scores from file
        ArrayList<Integer> scores = readScores(inputFile);

        if (scores.isEmpty()) {
            System.out.println("No valid scores found in " + inputFile + ". Nothing to analyze.");
            return;
        }

        // Step 2: calculate statistics
        double avg = calculateAverage(scores);

        int high = Integer.MIN_VALUE;
        int low = Integer.MAX_VALUE;
        for (int score : scores) {
            if (score > high) {
                high = score;
            }
            if (score < low) {
                low = score;
            }
        }

        // Step 3: write and print report
        writeReport(scores, avg, high, low, outputFile);
    }

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        ArrayList<Integer> scores = new ArrayList<>();
        invalidCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty()) {
                    continue; // skip blank lines
                }

                try {
                    int score = Integer.parseInt(line);
                    if (score < 0 || score > 100) {
                        System.out.println("Warning: line " + lineNumber + " out of range (0-100), skipping: \"" + line + "\"");
                        invalidCount++;
                    } else {
                        scores.add(score);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Warning: line " + lineNumber + " is not a valid number, skipping: \"" + line + "\"");
                    invalidCount++;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: could not find file " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file " + filename + ": " + e.getMessage());
        }

        return scores;
    }

    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        if (scores.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (int score : scores) {
            total += score;
        }
        return total / scores.size();
    }

    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;
        for (int score : scores) {
            if (score >= 90) {
                countA++;
            } else if (score >= 80) {
                countB++;
            } else if (score >= 70) {
                countC++;
            } else if (score >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        String[] lines = {
            "=== Grade Analysis Report ===",
            String.format("Total scores processed: %3d", scores.size()),
            String.format("Invalid lines skipped:  %3d", invalidCount),
            "",
            String.format("Average score: %7.2f", avg),
            String.format("Highest score: %4d", high),
            String.format("Lowest score:  %4d", low),
            "",
            "Grade distribution:",
            String.format("  A (90-100):   %3d", countA),
            String.format("  B (80-89):    %3d", countB),
            String.format("  C (70-79):    %3d", countC),
            String.format("  D (60-69):    %3d", countD),
            String.format("  F (below 60): %3d", countF)
        };

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing report to " + outputFile + ": " + e.getMessage());
        }

        System.out.println();
        for (String line : lines) {
            System.out.println(line);
        }
        System.out.println();
        System.out.println("Report written to " + outputFile);
    }
}
