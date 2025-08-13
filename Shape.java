//area of different shapes using method overloading 

import java.util.Scanner;;

public class Shape{
    
    public double area(double length, double breadth){
        return length*breadth;
    }

    public double area(double radius){
        return Math.PI * radius * radius;
    }

    public double area(float side){
        return side*side;
    }

    public double area(double base, double height, boolean isTriangle){
        if(isTriangle){
            return 0.5 * base * height;
        }else {
            return base * height;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Shape s = new Shape();

        System.out.println("Choose the shape: 1.Circle 2.Rectangle 3.Triangle 4.Square ");
        int Choose = sc.nextInt();

        switch (Choose) {
            case 1:
                System.out.println("Enter the radius of the circle: ");
                double r= sc.nextDouble();
                System.out.println("The area of the circle is: " + s.area(r));
                break;
            
            case 2 :
                System.out.println("Enter the length of the rectangle: ");
                double length = sc.nextDouble();
                System.out.println("Enter the breadth of the rectangle: ");
                double breadth = sc.nextDouble();
                System.out.println("The area of the rectangle: " + s.area(length, breadth));
                break;
            
            case 3:
                System.out.println("Enter the base of the triangle: ");
                double b = sc.nextDouble();
                System.out.println("Enter the height of the triangle: ");
                double h = sc.nextDouble();
                System.out.println("The area of the triangle is: " + s.area(b, h, true));
                break;

            case 4:
                System.out.println("Enter the length of the square: ");
                float side = sc.nextFloat();
                System.out.println("The area of the square is: " + s.area(side));
                break;

            default:
                break;
        }
        sc.close();
    }
}
