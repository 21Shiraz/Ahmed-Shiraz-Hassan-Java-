import java.util.Scanner;
public class perecentagecalculator{
    public static void main(String[]args){
    Scanner input = new Scanner(System.in);

    System.out.println("Enter Obtained Marks:");
    double obtainedmarks = input.nextDouble();

    System.out.println("Enter Maximum Marks: ");
    double maximummarks = input.nextDouble();

    double percentage =(obtainedmarks/maximummarks) * 100;
    System.out.println("Percentage is: "+ percentage + "%");

    input.close();
    }
}