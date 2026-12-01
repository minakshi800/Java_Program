package ArrayBasics;
import java.util.Scanner;
public class PrintNegativeValuesbyUSer {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter size of array:");
        int n= sc.nextInt();
        int[] arr= new int[n];
        System.out.print("enter element of array:");
        for(int i =0;i<n; i++)
            arr[i] = sc.nextInt();
        for(int i =0;i<n; i++)
            System.out.println(arr[i]+" ");

    }
}
