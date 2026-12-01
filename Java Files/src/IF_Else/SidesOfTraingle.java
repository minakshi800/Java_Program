package IF_Else;
import java.util.Scanner;
public class SidesOfTraingle {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value of a :");
        int a = sc.nextInt();
        System.out.print("enter the value of b:");
        int b= sc.nextInt();
        System.out.print("enter the value of number c :");
        int c = sc.nextInt();
        if(a+b>c && b+c>a && c+a>b) System.out.println("Sides of traingle");
        else System.out.print("not a traingle:");
    }
}
