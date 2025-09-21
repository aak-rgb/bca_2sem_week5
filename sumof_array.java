public class sumof_array {
    public static void main(String[] args){
        int a[]={10, 20, 30, 40, 50};
        int len= a.length;
        int sum=0;
        for(int i=0; i<len; i++){
            sum+=a[i];
        }
        System.out.print("The sum of the array elements: ");
        for(int i=0; i<len; i++){
            System.out.print(a[i]+ " ");
        }
        System.out.println("is: "+ sum);
    }
}
