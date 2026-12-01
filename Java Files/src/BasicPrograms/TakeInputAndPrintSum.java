package BasicPrograms;
import java.util.Scanner;
public class TakeInputAndPrintSum {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number a:");
        int a = sc.nextInt();
        System.out.print("enter number b: ");
        int b= sc.nextInt();
        int c = a+b;
        System.out.print("sum of number:"+c);
//        Properties of Modulus Operator
//        1) a%b=a (if a<b)
//        2) a % (-b) = a%b
//        3) (-a)/% b = -(a%b)
//        5% (-2) = 5% 2 =1
//        (-39)%(-10)=(-39)%10 =- (39%10) =- 9
    }
}
