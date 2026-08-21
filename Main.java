import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int sum = a + b;

        System.out.println("\n===== RESULT =====");
        System.out.println("First Number  : " + a);
        System.out.println("Second Number : " + b);
        System.out.println("Sum           : " + sum);
        System.out.println("==================");

        sc.close();
    }
}
