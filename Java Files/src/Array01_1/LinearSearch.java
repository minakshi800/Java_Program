package Arraayy;
import java.util.Scanner;
public class LinearSearch {
    static void main(String[] args) {
        int[] arr= {5,6,22,8,7,9,4};
        int target = 0;
        boolean flag= false;
        for(int i =0; i<arr.length; i++){
            if(arr[i] == target ) {
                flag = true;
                break;
            }
        }
        if(flag==true) System.out.println("target is found");
        else System.out.println("not found");
    }
}
