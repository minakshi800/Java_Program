package IF_Else;
import java.util.Scanner;
public class GreatestOfThree {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number a:");
        int a = sc.nextInt();
        System.out.print("enter the number b:");
        int b = sc.nextInt();
        System.out.print("enter the number c:");
        int c = sc.nextInt();
        if(a>b && a>c) System.out.print("a is greatest"+ a);
        else if (b>c && b>a) System.out.println("b is greatest"+" "+b);
        else System.out.println("c is greatest"+c);
    }
}
