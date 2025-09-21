public class factorial {
    public static void main(String[] args){
        int n=5;
        int fac=1;
        for(int i=1; i<=n; i++){
            fac=fac*i;
        }
        System.out.println("The factorial of the number "+ n +" is "+ fac);
    }
}
