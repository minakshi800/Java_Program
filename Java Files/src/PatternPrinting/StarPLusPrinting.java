package PatternPrinting;

import java.util.Scanner;

public class StarPLusPrinting {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int midRow = m / 2;
        int midCol = n / 2;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (i == midRow || j == midCol) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
