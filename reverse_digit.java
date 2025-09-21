public class reverse_digit {
    public static void main(String[] args){
        int n=12345;
        int num=n;
        int rev=0;
        while (n>0){
            int r= n%10;
            rev= rev*10 + r;
            n=n/10;
        }
        System.out.println("The number "+ num + " after reversing becomes "+ rev);
    }
}
