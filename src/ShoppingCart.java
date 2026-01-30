import java.util.Scanner;

public class ShoppingCart {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';

        System.out.print("What item would you like to buy?: ");
        item = scanner.nextLine();

        System.out.print("What is the price for each?: ");
        price = scanner.nextDouble();

        System.out.print("What is the quantity of the item?: ");
        quantity = scanner.nextInt();

        double total = price * quantity;


        System.out.println("\nYou have bought " + quantity + " " + item + "/s.");
        System.out.println("The total price of " + item + " is: " + currency + total);

        scanner.close();


    }

}
