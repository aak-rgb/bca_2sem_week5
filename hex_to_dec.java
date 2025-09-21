import java.util.Scanner;

public class hex_to_dec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.next().toUpperCase();
        int j = 0;
        int sum=0;
        for (int i = hex.length() - 1; i >= 0; i--) {
            char ch = hex.charAt(i);

            if (ch >= '0' && ch <= '9') {
                int value = ch - '0';
                sum += value * Math.pow(16, j);
            } else if (ch >= 'A' && ch <= 'F') {
                switch(ch){
                    case 'A':
                        sum= (int) (sum+10*Math.pow(16,j));
                        break;
                    case 'B':
                        sum= (int) (sum+11*Math.pow(16,j));
                        break;
                    case 'C':
                        sum= (int) (sum+12*Math.pow(16,j));
                        break;
                    case 'D':
                        sum= (int) (sum+13*Math.pow(16,j));
                        break;
                    case 'E':
                        sum= (int) (sum+14*Math.pow(16,j));
                        break;
                    case 'F':
                        sum= (int) (sum+15*Math.pow(16,j));
                        break;
                }
            }
            j++;

        }

        System.out.println("Decimal equivalent: " + sum);

        sc.close();
    }
}
