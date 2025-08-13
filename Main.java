import java.util.Scanner;

public class Main {
    public static double calculateAverage(int[] scores) {
        if (scores == null) {
            throw new IllegalArgumentException("Error: Scores array cannot be null.");
        }
        if (scores.length == 0) {
            throw new IllegalArgumentException("Error: Scores array cannot be empty.");
        }

        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            int s = scores[i];
            if (s < 0) {
                throw new IllegalArgumentException("Error: Score cannot be negative.");
            }
            if (s > 100) {
                throw new IllegalArgumentException("Error: Score cannot be greater than 100.");
            }
            sum += s;
        }

        double average = sum * 1.0 / scores.length;

        if (average < 40.0) {
            throw new FailedSignificantlyException(
                    "Student average is " + average + ", which is a significant failure."
            );
        }

        return average;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter scores (comma-separated): ");
            String line = scanner.nextLine();

            int[] scores;
            if (line == null || line.trim().isEmpty()) {
                scores = new int[0];
            } else {
                String[] parts = line.split(",");
                scores = new int[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    scores[i] = Integer.parseInt(parts[i].trim());
                }
            }

            double avg = calculateAverage(scores);
            System.out.println("Average score: " + avg);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Please enter a valid number for scores. " + e.getMessage());
        } catch (FailedSignificantlyException e) {
            System.out.println("Significant Failure: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Grade calculation process concluded.");
        }
    }
}
