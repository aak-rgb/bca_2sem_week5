import java.util.Scanner;
public class array_display {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array:");
        int n= sc.nextInt();
        int a[]= new int[n];
        for(int i=0; i<n; i++){
            a[i]=10*(i+1);
        }
        System.out.println("the array:");
        for(int i=0; i<n; i++){
            System.out.print(a[i]+" ");
        }
    }
}