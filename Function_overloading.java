// Function overloading

public class Function_overloading {
    public static int demo(int a,int b){
        return (a+b);
    }

    public static double demo(double a , double b){
        return (a+b);
    }

    public static void main(String args[]){
        System.out.println(demo(2,6));
        System.out.println(demo(6.7,7.5));
    }
}
