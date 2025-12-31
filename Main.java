package Abstract;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();

        Area rectangle = new Area();
        Area square = new Area();
        Area circle = new Area();

        shapes.add(rectangle);
        shapes.add(square);
        shapes.add(circle);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the value of x : ");
        int x =scanner.nextInt();
        while ((true)) {
            if(x==1){

                 System.out.println("Enter length : ");
                double length = scanner.nextDouble();
                System.out.println("Enter breadth  : ");
                double breadth = scanner.nextDouble();
                rectangle.rectangleArea(length, breadth);
                System.out.println("Area of Rectangle : " + rectangle.getArea());
            }
            else if(x==2){
                 System.out.println("Enter  length for square :");
                double length = scanner.nextDouble();
                square.squareArea(length);
                System.out.println("Area of Square: " + square.getArea());
            }
            else if(x==3){
                System.out.println("Enter radius for circle :");
                double radius = scanner.nextDouble();
                circle.circleArea(radius);
                System.out.println("Area of Circle: " + circle.getArea());

            }
            else{
                System.out.println("work is done ");
            }
        }
       
    }
}
