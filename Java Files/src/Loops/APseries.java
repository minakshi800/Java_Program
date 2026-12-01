package Loops;
import java.util.Scanner;
public class APseries {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number:");
        int n = sc.nextInt();
        for(int i =2; i<=3*n-1; i+=3){
            System.out.print(i+" ");
        }
        //or second way
        // /int a = 2, d= 3;
        // for(int i = 1; i<n; i++) sout(a+" ");
         // a +=d;

    }
}
