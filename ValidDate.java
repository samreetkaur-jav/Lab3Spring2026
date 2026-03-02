import java.util.Scanner;

/**
 * ValidDate reads a date in mm/dd/yyyy format and determines
 * whether the date is valid. If invalid, it explains why.
 *
  The program performs the following steps:
 * 1. Reads the date as a String
 * 2. Splits month, day, and year using the slash delimiter
 * 3. Validates that the day is within a valid range
 * 4. Uses a switch statement to validate the month
 * 5. Applies leap year rules for February
 * 6. Displays whether the date is valid or invalid
 *
 * @author Samreet Kaur
 * @version v1.0
 * @since 03/01/2026
 */

public class ValidDate
{
   public static void main(String[] args)
   {
      int month, day, year;
      boolean isValid = false;
      String output = "";

      Scanner keyboard = new Scanner(System.in);

      System.out.print("Enter a date in mm/dd/yyyy format: ");
      String input = keyboard.nextLine();

      String[] parts = input.split("/");

      String temp;

      temp = parts[0];
      month = Integer.parseInt(temp);

      temp = parts[1];
      day = Integer.parseInt(temp);

      temp = parts[2];
      year = Integer.parseInt(temp);

      // Check for invalid day values below 1
      if (day < 1)
      {
         output = "Cannot have less than 1 day in a month.";
      }

     // Check for day values greater than 31
      else if (day > 31)
      {
         output = "Cannot have more than 31 days in a month.";
      }

      // Validate month-specific day limits using switch
      else
      {
         switch (month)
         {
            // 31-day months
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
               isValid = true;
               break;

            // 30-day months
            case 4:
            case 6:
            case 9:
            case 11:
               if (day <= 30)
                  isValid = true;
               else
                  output = "Cannot have 31 days for this month.";
               break;

            // February
            case 2:
               boolean isLeapYear = false;

               if (year % 400 == 0 || (year % 4 == 0 && !(year % 100 == 0)))
                  isLeapYear = true;

               if (isLeapYear)
               {
                  if (day <= 29)
                     isValid = true;
                  else
                     output = "Cannot have 30 or more days in a leap year.";
               }
               else
               {
                  if (day <= 28)
                     isValid = true;
                  else
                     output = "Cannot have 29 or more days in a non-leap year.";
               }
               break;

            // Invalid month
            default:
               output = "Months must be between 1 and 12.";
         }
      }

      // Output 
      if (isValid)
         System.out.println(month + "/" + day + "/" + year + " is a valid date.");
      else
         System.out.println(month + "/" + day + "/" + year + " is not a valid date. " + output);

      keyboard.close();
   }
}