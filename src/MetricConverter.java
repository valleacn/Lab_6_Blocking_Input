import java.util.Scanner;

public class MetricConverter
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        double miles = 0;
        String trash = "";
        boolean done = false;

        do
        {
            System.out.print("Enter a distance in miles: ");
            if (in.hasNextDouble())
            {
                miles = in.nextDouble();
                in.nextLine();
                if (miles >= 0)
                {
                    done = true;
                }
                else
                {
                    System.out.println("The distance can't be negative!\n");
                }
            }
            else
            {
                trash = in.nextLine();
                System.out.println("\nYou said the distance was: " + trash);
                System.out.println("You have to enter a valid number!\n");
            }
        } while (!done);

        double yards = miles * 1760;
        double feet = miles * 5280;
        double inches = miles * 63360;

        System.out.println("\n" + miles + " miles is:");
        System.out.println(yards + " yards");
        System.out.println(feet + " feet");
        System.out.println(inches + " inches");
    }
}
