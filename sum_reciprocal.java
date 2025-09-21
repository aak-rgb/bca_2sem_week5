import java.util.Scanner;
public class sum_reciprocal {
    public static void main(String [] args){
        float sum=0;
        Scanner sc= new Scanner(System.in);
        System.out.println("enter length of series:");
        int n= sc.nextInt();
        System.out.println("the series formed:");
        for(int i=1; i<=n; i++){
            System.out.print("1/"+i+ "+ ");
            sum= (float) (sum+ 1.0/i);
        }
        System.out.println(" ");
        System.out.println("the sum of the series formed: "+ sum);
    }
}