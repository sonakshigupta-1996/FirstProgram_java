package com;
import java.util.*;
public class FirstProg {
    public static void main(String[] args) {
/*        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int n = sc.nextInt();
        System.out.println("the input received is: "+ n);

        for(int i= 1; i<11; i++){
            System.out.println(i);
        }*/

        sum(50,8);
    }


    static void sum(int a, int b){
        int sum = a + b;
        System.out.println("Sum of two variables is : " + sum);
    }

    static void multiply(int num1, int num2){
        int multiply = num1 * num2;
        System.out.println("Multiplication of two no is : " + multiply);
    }

    static void sub(int s1, int s2){
        int sub = s1 - s2;
        System.out.println("Subtraction of two no is: " + sub);
    }

    static void div(int d1, int d2){
         int div = d1/d2;
        System.out.println("Division of two no is: "+ div);
    }
}
