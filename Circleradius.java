import java.util.Scanner;

public class Circleradius {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter The Radius Of The Circle:");
        double radius = input.nextDouble();
        double circumference = 2*3.14*radius;
        double area = 3.14*radius*radius;

        System.out.println("Circumference="+ circumference);
        System.out.println("Area"+ area);

        input.close();
    }
    
}
