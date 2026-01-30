import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name: ");

        String name = scanner.nextLine();
        System.out.println("Hello, my name is " + name);

        System.out.println("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("I am " + age + " years old.");

        System.out.println("What is your GPA?");
        double gpa = scanner.nextDouble();
        System.out.println("My GPA is " + gpa);

        System.out.println("Are you a student?(true/false) ");
        boolean isStudent = scanner.nextBoolean();
        if (isStudent){
            System.out.println("You are enrolled as a student!");
        }
        else{
            System.out.println("You are ineligible to enroll.");
        }

        scanner.close();

    }
}
