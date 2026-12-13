import java.util.Scanner;

public class RectangleInfo
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String trash = "";
        boolean done;

        // Width
        double width = 0;
        done = false;
        do
        {
            System.out.print("Enter the width of the rectangle: ");
            if (in.hasNextDouble())
            {
                width = in.nextDouble();
                in.nextLine();
                if (width > 0)
                {
                    done = true;
                }
                else
                {
                    System.out.println("The width must be greater than 0!\n");
                }
            }
            else
            {
                trash = in.nextLine();
                System.out.println("\nYou said the width was: " + trash);
                System.out.println("You have to enter a valid number!\n");
            }
        } while (!done);

        // Height
        double height = 0;
        done = false;
        do
        {
            System.out.print("Enter the height of the rectangle: ");
            if (in.hasNextDouble())
            {
                height = in.nextDouble();
                in.nextLine();
                if (height > 0)
                {
                    done = true;
                }
                else
                {
                    System.out.println("The height must be greater than 0!\n");
                }
            }
            else
            {
                trash = in.nextLine();
                System.out.println("\nYou said the height was: " + trash);
                System.out.println("You have to enter a valid number!\n");
            }
        } while (!done);

        double area = width * height;
        double perimeter = 2 * (width + height);
        double diagonal = Math.sqrt(width * width + height * height);

        System.out.println("\nArea: " + area);
        System.out.println("Perimeter: " + perimeter);
        System.out.println("Diagonal: " + diagonal);
    }
}
