import java.util.*;

public class pattern11 {
    public static void printPattern(int n) {
        int i, j;
       for (i = 1; i <= n; i++) {
            for (j = 0; j < n-i+1; j++) {
                System.out.print(" *");
            }
            System.out.println();
        }
    }


    public static void main(String args[]) {
        int n = 5;
        printPattern(n);
    }
}
