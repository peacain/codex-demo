package peacain;

import java.util.Scanner;

public class peacain {
    static  int L, n;
    static  int[] N;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        L = in.nextInt();
        n = in.nextInt();
        N = new int[n];
        int[] M = new int[n];
        for (int i = 0; i < n; i++) {
            N[i] = in.nextInt();
            M[i] = max(N[i], L+1 - N[i]);
            N[i] = min(N[i], L+1 - N[i]);
        }
        System.out.println(maxv(N, n) + " "+maxv(M, n));
        in.close();
    }

    public static int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static int min(int a, int b) {
        if (a < b) {
            return a;
        } else {
            return b;
        }
    }

    public static int maxv(int[] a, int b) {
        int temp = 0;
        for (int i = 0; i < b; i++) {
            if (a[i] > temp) {
                temp = a[i];
            }
        }
        return temp;
    }
}