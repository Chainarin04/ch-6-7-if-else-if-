import java.util.Scanner;

public class Rectangle {
    public static double length;
    public static double width;
    public static double area;

    public static void main(String[] args) {

        System.out.println("Rectangle Calculator (Decimal Version)");
        Rectangle.inputValues(); 
        Rectangle.area = Rectangle.calcArea(length, width);
        
        System.out.printf("The area of the rectangle is: %.2f%n", area);

    }

    public static double calcArea(double length, double width){
        double area = length * width;
        return area;
    }

    public static void inputValues(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter length: ");
        Rectangle.length = input.nextDouble(); 
        System.out.print("Enter width: ");
        Rectangle.width = input.nextDouble();  

        input.close();
    }
}