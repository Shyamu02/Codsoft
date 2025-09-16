import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many subjects did you take? ");
        int numSubjects = input.nextInt();

        int sum = 0;
        int count = 0;

        while (count < numSubjects) {
            System.out.print("Score for subject #" + (count + 1) + " (0-100): ");
            int score = input.nextInt();

            if (score < 0 || score > 100) {
                System.out.println("Marks must be within 0 to 100. Try again.");
                continue;
            }

            sum += score;
            count++;
        }

        double percent = numSubjects == 0 ? 0 : ((double) sum / numSubjects);

        String result;
        if (percent >= 90) {
            result = "A+";
        } else if (percent >= 80) {
            result = "A";
        } else if (percent >= 70) {
            result = "B";
        } else if (percent >= 60) {
            result = "C";
        } else if (percent >= 50) {
            result = "D";
        } else {
            result = "F";
        }

        System.out.println("\n-- Summary --");
        System.out.println("Total: " + sum + " out of " + (numSubjects * 100));
        System.out.printf("Percentage: %.2f%%\n", percent);
        System.out.println("Final Grade: " + result);

        input.close();
    }
}

