public class decimaltobinary {
    public static int dtb(int dn){
        int pow=0;
        int bn=0;
        while(dn>0){
            int rem=dn%2;
            bn=bn+rem*(int)Math.pow(10,pow);
            pow++;
            dn/=2;
        }
        return bn;
    }

    public static void main(String args[]){
        System.out.println(dtb(7));
    }
}
