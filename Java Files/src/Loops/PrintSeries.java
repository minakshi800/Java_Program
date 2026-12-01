package Loops;

import java.util.Scanner;

public class PrintSeries {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("take num by user"+" ");
        int n =sc.nextInt();
        int a =99, d= 4;
        for( int i =a; i>0; i = i-d){
            System.out.println(i);

        }
    }
}
