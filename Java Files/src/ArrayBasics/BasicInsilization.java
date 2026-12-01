package ArrayBasics;
import java.util.Scanner;
public class BasicInsilization {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the arrays size");
        int[] y = new int[5];
        for(int i =0;i <  y.length; i++){
            y[i] = sc.nextInt();
        }
        for(int i =0; i<y.length; i++){
            System.out.println(y[i]);
        }

    }
}
