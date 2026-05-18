import java.util.Scanner;

public class MaxNumber {    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        // check maximum
        if (a > b) {
            System.out.println("Maximum number is: " + a);
        } else {
            System.out.println("Maximum number is: " + b);
        }

        sc.close();
    }
}
  