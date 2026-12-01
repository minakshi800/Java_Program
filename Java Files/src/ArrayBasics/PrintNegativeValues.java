package ArrayBasics;

public class PrintNegativeValues {
    static void main(String[] args) {
        int[] arr= { 4,5,-8,2,89,-9,-1};
        for(int i =0; i<arr.length; i++){
            if(arr[i]<0) System.out.println(arr[i]);
        }
    }
}
