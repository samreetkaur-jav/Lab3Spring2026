import java.util.Scanner;

/**
 * ProbChall4 asks the user to input three exam scores,
 * calculates the average, and determines the letter grade.
 *
 * The program performs the following steps:
 * 1 Prompts the user to enter three exam scores
 * 2 Calculates the average as a double value using type casting
 * 3 Determines the letter grade using a multi-branch if else statement
 * 4 Displays the average to one decimal place and the letter grade
 *
 * @author Samreet Kaur
 * @version v1.0
 * @since 03/01/2026
 */

public class ProbChall4 {
   public static final int NUMBER_OF_EXAMS = 3;

   public static void main(String[] args)
   {
      // Variables
      int exam1, exam2, exam3;
      double average;
      char grade;

      // Scanner
      Scanner keyboard = new Scanner(System.in);

      // Input
      System.out.print("Enter first exam score: ");
      exam1 = keyboard.nextInt();

      System.out.print("Enter second exam score: ");
      exam2 = keyboard.nextInt();

      System.out.print("Enter third exam score: ");
      exam3 = keyboard.nextInt();

      // Operations
      average = (double)(exam1 + exam2 + exam3) / NUMBER_OF_EXAMS;

      if (average >= 90)
         grade = 'A';
      else if (average >= 80)
         grade = 'B';
      else if (average >= 70)
         grade = 'C';
      else if (average >= 60)
         grade = 'D';
      else
         grade = 'F';

      // Output
      System.out.printf("Average = %.1f\n", average);
      System.out.printf("Letter Grade = %c\n", grade);

      keyboard.close();
   }
}