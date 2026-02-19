// Program to calculate factorial of any number

public class factorial {
    int fact=1;
    public static int facto(int num){
        
        if(num==0){
            return 1;
        }
        else {
            return num * (facto(num-1));
        }
        
    }

    public static void main(String args[]){
        System.out.println(facto(5));
    }
}
