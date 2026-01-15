import java.util.Scanner;

public class Discountedprice {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter Selling Price:");
        double sellingprice = input.nextDouble();

        System.out.println("Enter Discounted Percentage:");
        double discountpercentage = input.nextDouble();

        double discountamount = (sellingprice*discountpercentage)/100;
        double discountedprice = sellingprice-discountamount;

        System.out.println("Discounted Selling Price is:" + discountedprice);

        input.close();
    }

}
