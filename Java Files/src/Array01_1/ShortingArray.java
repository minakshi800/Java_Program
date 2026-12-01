package Arraayy;

import java.util.Arrays;

public class ShortingArray {
    static void main(String[] args) {
        int[] arr= {3,7,4,89,9};
        //print(arr);
        Arrays.sort(arr);
        print(arr);
    }
    public static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) arr[i] *= 2;
            else arr[i] += 10;

            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
