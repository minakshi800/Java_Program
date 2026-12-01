package IF_Else;
import java.util.Scanner;
public class SellingPrice {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the Cost price:");
        int CP = sc.nextInt();
        System.out.print("enter the selling price");
        int SP = sc.nextInt();
        if(SP>CP) System.out.print("Made a profit:"+ (SP-CP));
        else if(SP<CP) System.out.print("Made a loss:"+ (SP-CP));
        else System.out.println("no profit:");

    }
}
