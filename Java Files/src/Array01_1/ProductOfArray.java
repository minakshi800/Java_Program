package Arraayy;

public class ProductOfArray {
    static void main(String[] args) {
        int[] arr= {4,3,31,5,7,9};
        int Pro =1;
        for(int i =0; i<arr.length;i++){
            Pro *= arr[i];
        }
        System.out.println(Pro);
    }
}
