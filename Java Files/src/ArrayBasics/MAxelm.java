package ArrayBasics;

public class MAxelm {
    static void main(String[] args) {
        int[] arr= { 3,4,1,5,77,811,97,90};
        int max = arr[0];
        //int max = Integer.MIN_VALUE;
        for(int i =0; i<arr.length; i++){
            if(max <= arr[i]) max = arr[i];
        }
        System.out.println(max);
    }
}
