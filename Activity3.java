import java.util.Scanner;

public class Activity3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];

        int sum = 0;

        int highest, lowest;

        // Input marks

        for (int i = 0; i < marks.length; i++) {

            System.out.print("Enter marks of student " + (i + 1) + ": ");

            marks[i] = sc.nextInt();

            sum += marks[i];

        }

        highest = marks[0];

        lowest = marks[0];

        // Find highest and lowest

        for (int i = 1; i < marks.length; i++) {

            if (marks[i] > highest) {

                highest = marks[i];

            }

            if (marks[i] < lowest) {

                lowest = marks[i];

            }

        }

        double average = (double) sum / marks.length;

        // Display results

        System.out.println("\n--- Results ---");

        System.out.println("Average Marks: " + average);

        System.out.println("Highest Marks: " + highest);

        System.out.println("Lowest Marks: " + lowest);

        // Pass / Fail

        System.out.println("\n--- Pass / Fail Status ---");

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] >= 40) {

                System.out.println("Student " + (i + 1) + ": Pass");

            } else {

                System.out.println("Student " + (i + 1) + ": Fail");

            }

        }

        sc.close();

    }

}
