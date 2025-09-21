public class greatest_array {
    public static void main(String[] args){
        int a[]= {10, 40, 30, 50, 70};
        int len=a.length;
        int max=a[0];
        for(int i=0; i<len; i++){
            if(a[i]>max){
                max=a[i];
            }
        }
        System.out.print("The greatest in the array: ");
        for(int i=0; i<len; i++){
            System.out.print(a[i]+" ");
        }
        System.out.println("is "+ max);
    }
}
