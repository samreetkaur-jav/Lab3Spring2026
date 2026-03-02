import java.util.Scanner;
/**
 * ProbChall1 converts a number between 1 and 3 into its
 * Roman numeral equivalent using a switch statement.
 * 
 *The program performs the following steps:
 * 1 Prompts the user to enter a number between 1 and 3
 * 2 Reads the number using a Scanner
 * 3 Uses a switch statement to determine the Roman numeral
 * 4 Displays the result or an error message if invalid
 *
 * @author Samreet Kaur
 * @version 0.1
 * @since 2/28/2026
 */
public class ProbChall1
{  
   
   public static void main (String[] args)
   {

    int number;
    
     Scanner keyboard = new Scanner(System.in);
     System.out.println("Enter a number between 1 and 3: ");
     number = keyboard.nextInt();
      
       switch (number)
      {
         case 1:
            System.out.println(number + " converted to Roman Numeral is I");
            break;

         case 2:
            System.out.println(number + " converted to Roman Numeral is II");
            break;

         case 3:
            System.out.println(number + " converted to Roman Numeral is III");
            break;
         

         default:
            System.out.println(number + "  The number must be between 1 and 3.");
            break;
      }

      keyboard.close();
   }
}
      
      
      
