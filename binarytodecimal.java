//Binary to Decimal

public class binarytodecimal {
    public static int btd(int n){
        int pow=0;
        int dec=0;
        while(n>0){
            int rem=n%10;
            dec=dec+(rem*(int)Math.pow(2,pow));
            n/=10;
            pow++;
        }
        return dec;
    }
    public static void main(String args[]){
        System.out.println(btd(111));
    }
}
