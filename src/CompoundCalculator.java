import java.util.Scanner;

public class CompoundCalculator {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.println("Enter the principle amount: ");
        principal = scanner.nextDouble();

        System.out.println("Enter the interest rate (in %): ");
        rate = scanner.nextDouble() / 100;

        System.out.println("Enter the # of times compounded per year: ");
        timesCompounded = scanner.nextInt();

        System.out.println("Enter the # of year: ");
        years = scanner.nextInt();

        amount = principal * Math.pow(1 + rate / timesCompounded, timesCompounded * years);

        System.out.println("The amount after " + years + " year/s is: $" + amount );

        System.out.printf("The amount after %d year/s is $%.2f",  years,  amount );

        scanner.close();

    }
}
