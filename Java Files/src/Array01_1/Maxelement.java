package Arraayy;
public class Maxelement {
    static void main(String[] args) {
        int[] arr = {-6, 8, 14, -2, 47, 6, 2};
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if ( arr[i]>max) {
                max = arr[i];

                System.out.println(max);
            }

        }

    }
}
