// Program to calculate binomial coefficient

public class binomial_coefficient{
    int fact=1;
    public static int factorial(int num){
        
        if(num==0){
            return 1;
        }
        else {
            return num * (factorial(num-1));
        }
        
    }
    public static int bino(int n,int r){
        int nf=factorial(n);
        int rf=factorial(r);
        int nr=factorial(n-r);
        int bc= nf/(rf*nr);
        return bc;
    }
    public static void main(String args[]){
        System.out.println(bino(5,2));
    }
}