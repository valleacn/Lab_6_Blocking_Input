import java.util.Scanner;

public class FuelCosts
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String trash = "";
        boolean done;

        // Gallons of gas in the tank
        double gallons = 0;
        done = false;
        do
        {
            System.out.print("Enter the number of gallons of gas in the tank: ");
            if (in.hasNextDouble())
            {
                gallons = in.nextDouble();
                in.nextLine();
                if (gallons > 0)
                {
                    done = true;
                }
                else
                {
                    System.out.println("The number of gallons must be greater than 0!\n");
                }
            }
            else
            {
                trash = in.nextLine();
                System.out.println("\nYou said the gallons were: " + trash);
                System.out.println("You have to enter a valid number!\n");
            }
        } while (!done);

        // Fuel efficiency in miles per gallon
        double mpg = 0;
        done = false;
        do
        {
            System.out.print("Enter the fuel efficiency in miles per gallon: ");
            if (in.hasNextDouble())
            {
                mpg = in.nextDouble();
                in.nextLine();
                if (mpg > 0)
                {
                    done = true;
                }
                else
                {
                    System.out.println("The fuel efficiency must be greater than 0!\n");
                }
            }
            else
            {
                trash = in.nextLine();
                System.out.println("\nYou said the efficiency was: " + trash);
                System.out.println("You have to enter a valid number!\n");
            }
        } while (!done);

        // Price per gallon
        double price = 0;
        done = false;
        do
        {
            System.out.print("Enter the price of gas per gallon: ");
            if (in.hasNextDouble())
            {
                price = in.nextDouble();
                in.nextLine();
                if (price > 0)
                {
                    done = true;
                }
                else
                {
                    System.out.println("The price must be greater than 0!\n");
                }
            }
            else
            {
                trash = in.nextLine();
                System.out.println("\nYou said the price was: " + trash);
                System.out.println("You have to enter a valid amount!\n");
            }
        } while (!done);

        double costFor100Miles = 100.0 / mpg * price;
        double rangeOnFullTank = gallons * mpg;

        System.out.printf("%nThe cost to drive 100 miles is $%.2f%n", costFor100Miles);
        System.out.printf("The car can go %.1f miles on a full tank of gas%n", rangeOnFullTank);
    }
}
