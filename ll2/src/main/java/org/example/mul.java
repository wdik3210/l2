package org.example;

public class mul {
    public static int multy1(int a, int b) {
        int result = 0;
        for (int i = 0; i < b; i++) {
            result += a;
        }
        return result;
    }
    public static int multy2(int a, int b) {
        double result = Math.exp(Math.log(a) + Math.log(b));
        return (int)Math.round(result);
    }
    public static int multy3(int a, int b) {
        int[] arr = new int[b];
        int result = 0;
        for (int i = 0; i < b; i++) {
            arr[i] = a;
            result += arr[i];
        }
        return result;
    }
    public static int square(int x) {
        int result = 0;
        x = Math.abs(x);
        for (int i = 0; i < x; i++) {
            result += x;
        }
        return result;
    }
    public static int multy4(int a, int b) {
        int sumS = square(a + b);
        int AS = square(a);
        int BS = square(b);
        return (sumS - AS - BS) / 2;
    }
}
