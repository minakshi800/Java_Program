package Arraayy;

public class SumOfArray {
    static void main(String[] args) {
        int[] arr= { 4,7,2,11,-8,6};
        int sum =0;
        for(int i =0; i<arr.length; i++){
            sum += arr[i];
        }
        System.out.println(sum);
    }
}
