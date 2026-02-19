public class reverse {
    public static int reversee(int num){
        int n=0;
        while(num>0){
        int rem=num%10;
        n=n*10+rem;
        num/=10;
        }
        return n;

    }
    public static void main(String args[]){
        System.out.println(reversee(2457));
    }
}
