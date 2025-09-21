import java.util.Scanner;
public class prime {
    public static void main (String[] args) {
        int start = 1;
        int end = 10;
        int c = 0;
        System.out.println("enter a character:");
        Scanner sc= new Scanner(System.in);
        String ch= sc.nextLine();
        System.out.println(ch);
        for (int num = start; num <= end; num++) {
            c=0;
            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    c++;
                }
            }
            if (c == 2) {
                System.out.println(num);
            }
        }
    }
}
