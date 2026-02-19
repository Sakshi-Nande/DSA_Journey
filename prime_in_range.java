// Print all the prime numbers in the range 1 to n

public class prime_in_range {
    public static boolean primee(int n){
        boolean isPrime=true;
        if(n==2){
            return isPrime;
        }
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                isPrime=false;
                break;
            }  
        }
        return isPrime;
    }

    public static void prime(int n){
        for(int i=2;i<=n;i++){
            if(primee(i)){
                System.out.println(i+"  ");
            }          
        }
    }

    public static void main(String args[]){
        prime(100);
    }
}
