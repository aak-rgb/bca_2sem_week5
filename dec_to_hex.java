public class dec_to_hex {
    public static void main(String[] args){
        int n=93864;
        String s="";
        while(n>0){
            int r=n%16;
            n=n/16;
            if(0 <= r && r<=9){
                s= r + s;
            }
            else if(r>=10){
                switch(r){
                    case 10: s='A'+s;
                        break;
                    case 11: s='B'+s;
                        break;
                    case 12: s='C'+s;
                        break;
                    case 13: s='D'+s;
                        break;
                    case 14: s='E'+s;
                        break;
                    case 15: s='F'+s;
                        break;
                }
            }
        }
        System.out.println(s);
    }
}
