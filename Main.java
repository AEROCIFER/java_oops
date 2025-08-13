import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose the shape: 1.Circle 2.Rectangle 3.Triangle 4.Square");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter the radius of the circle: ");
                double r = sc.nextDouble();
                new Area(r);  
                break;

            case 2:
                System.out.println("Enter the length of the rectangle: ");
                double length = sc.nextDouble();
                System.out.println("Enter the breadth of the rectangle: ");
                double breadth = sc.nextDouble();
                new Area(length, breadth);  
                break;

            case 3:
                System.out.println("Enter the base of the triangle: ");
                double base = sc.nextDouble();
                System.out.println("Enter the height of the triangle: ");
                double height = sc.nextDouble();
                new Area(base, height, true); 
                break;

            case 4:
                System.out.println("Enter the length of the square: ");
                float side = sc.nextFloat();
                new Area(side); 
                break;

            default:
                System.out.println("Invalid choice");
                break;
        }
        sc.close();
    }
}