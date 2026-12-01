package Arraayy;

public class SecondMaxElement {
    static void main(String[] args) {
        int[] arr= {5,32,1,6,57,8};
        int max = 0;//Integer.MIN_VALUE;
        int smax= 0;//Integer.MIN_VALUE;
        for(int i =0; i<arr.length; i++){
            if(arr[i]>max) max= arr[i];

        }
        for(int i= 0; i<arr.length; i++){
            if(arr[i]>smax && arr[i] != max) smax = arr[i];
        }
        System.out.println(max);
        System.out.println(smax);
    }
}
