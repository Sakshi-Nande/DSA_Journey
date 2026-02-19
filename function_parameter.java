// Create a function to calculate sum of two numbers

import java.util.*;
public class function_parameter {
    public static int calsum(int a,int b){
        return (a+b);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first no:");
        int a=sc.nextInt();
        System.out.println("Enter second no:");
        int b=sc.nextInt();
        System.out.println("Sum:"  +calsum(a,b));
    }
}
