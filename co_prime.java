import java.util.Scanner;

public class co_prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        boolean isCoprime = true;
        int min = Math.min(num1, num2);

        for (int i = 2; i <= min; i++) {
            if (num1 % i == 0 && num2 % i == 0) {
                isCoprime = false;
                break;
            }
        }

        if (isCoprime) {
            System.out.println(num1 + " and " + num2 + " are Co-Prime.");
        } else {
            System.out.println(num1 + " and " + num2 + " are NOT Co-Prime.");
        }

        sc.close();
    }
}
