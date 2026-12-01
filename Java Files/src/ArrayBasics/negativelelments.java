package ArrayBasics;

import java.util.Scanner;

public class negativelelments {
    static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("enter the arrays size:"+" ");
       int n = sc.nextInt();

       int[] arr = new int[n];
        System.out.print("enter the elements: "+" ");
       for(int i =0; i<n; i++){
           arr[i] = sc.nextInt();
           System.out.println(arr[i]);
       }
    }
}
