// Program to write if number is prime or not

public class Prime_no {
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

    public static void main(String args[]){
        System.out.println(primee(7));
    }
}

