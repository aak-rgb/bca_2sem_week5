public class palin_num {
    public static void main(String[] args){
        int n=12321;
        int num=n;
        int rev=0;
        while (n>0){
            int r= n%10;
            rev= rev*10 + r;
            n=n/10;
        }
        if(num==rev){
            System.out.println("The given number "+ num + " is panlindrome");
        }
        else{
            System.out.println("The given number "+ num + " is not a palindrome");
        }
    }
}
