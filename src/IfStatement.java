import java.util.Scanner;

public class IfStatement {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String name;
        int age;

        System.out.println("Enter your name: ");
        name = scanner.nextLine();

        System.out.println("Enter your age: ");
        age = scanner.nextInt();

        if(name.isEmpty()){

            System.out.println("You did not enter your name!");
        }
        else {
            System.out.println("Your name is " + name);
        }

        if(age >= 50){
            System.out.println("You are a senior.");
        }
        else if (age >= 18) {
            System.out.println("You are an adult.");

        }
        else if (age < 0) {
            System.out.println("You have not been born yet!");

        }
        else if (age == 0) {
            System.out.println("You are a baby.");

        }
        else {
            System.out.println("You are a child.");
        }


    }
}
