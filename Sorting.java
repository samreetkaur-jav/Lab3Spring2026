import java.util.Scanner;

/**
 * Sorting reads three non negative integers from the keyboard
 * and displays them in increasing order using nested if statements.
 *
 * The program performs the following steps:
 * 1. Prompts the user to enter three integers
 * 2. Determines which number is smallest
 * 3. Uses nested if statements to determine middle and largest values
 * 4. Displays the numbers in increasing order
 *
 * @author Samreet Kaur
 * @version v1.0
 * @since 03/01/2026
 */

public class Sorting
{
   public static void main(String[] args)
   {
      // Variables
      int n1, n2, n3;
      int low, med, max;

      // Create Scanner object for keyboard input
      Scanner keyboard = new Scanner(System.in);

      // Prompt user and read input values
      System.out.print("Enter first non negative integer: ");
      n1 = keyboard.nextInt();

      System.out.print("Enter second non negative integer: ");
      n2 = keyboard.nextInt();

      System.out.print("Enter third non negative integer: ");
      n3 = keyboard.nextInt();

      // Determine smallest number
      if ((n1 <= n2) && (n1 <= n3))
      {
         low = n1;

         if (n2 <= n3)
         {
            med = n2;
            max = n3;
         }
         else
         {
            med = n3;
            max = n2;
         }
      }
      else if (n2 <= n3)
      {
         low = n2;

         if (n1 <= n3)
         {
            med = n1;
            max = n3;
         }
         else
         {
            med = n3;
            max = n1;
         }
      }
      else
      {
         low = n3;

         if (n1 <= n2)
         {
            med = n1;
            max = n2;
         }
         else
         {
            med = n2;
            max = n1;
         }
      }

      // Output
      System.out.println("The inputs sorted smallest to largest are: "
                         + low + " " + med + " " + max);

      keyboard.close();
   }
}