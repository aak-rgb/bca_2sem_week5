public class sumof_digit {
    public static void main(String[] args){
        int n= 678;
        int num=n;
        int sum=0;
        while(n>0){
            int r= n%10;
            sum= sum+ r;
            n=n/10;
        }
        System.out.println("The sum of the individual digit of the number "+ num + " is "+ sum);
    }
}
