package IF_Else;
import java.util.Scanner;
public class EvenOdd {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter Input One:");
//        int x = sc.nextInt();
//        System.out.print("Enter Input Second:");
//        int p = sc.nextInt();
        System.out.println("enter the number");
        int n = sc.nextInt();
        if(n%2==0){
            System.out.println("number is odd");
        }
        else System.out.println("number is even");
    }
}
