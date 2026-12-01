package BasicPrograms;
import java.util.Scanner;
public class SquareOfNumber {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number:");
        int a = sc.nextInt();
        System.out.print("Square of a number:"+a*a);
    }
}
