package codelab.module5;

import java.util.Scanner;

public class FibonacciSearch {
    static int fibonacciSearch(int[] arr, int x, int n) {
        int fibMMm2 = 0;
        int fibMMm1 = 1;
        int fibM = fibMMm1 + fibMMm2;

        while (fibM < n) {
            fibMMm2 = fibMMm1;
            fibMMm1 = fibM;
            fibM = fibMMm1 + fibMMm2;
        }

        int offset = -1;

        while (fibM > 1) {
            int i = Math.min(offset + fibMMm2, n - 1);

            if (arr[i] < x) {
                fibM = fibMMm1;
                fibMMm1 = fibMMm2;
                fibMMm2 = fibM - fibMMm1;
                offset = i;
            } else if (arr[i] > x) {
                fibM = fibMMm2;
                fibMMm1 = fibMMm1 - fibMMm2;
                fibMMm2 = fibM - fibMMm1;
            } else {
                return i;
            }
        }

        if (fibMMm1 == 1 && offset + 1 < n && arr[offset + 1] == x) {
            return offset + 1;
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[] arr = {10, 22, 35, 40, 45, 50, 80, 82, 85, 90, 100};
        int n = arr.length;

        System.out.print("Masukkan nilai yang dicari: ");
        int x = in.nextInt();

        int hasil = fibonacciSearch(arr, x, n);

        if (hasil != -1)
            System.out.println("Ditemukan pada indeks " + hasil);
        else
            System.out.println("Tidak ditemukan");

        in.close();
    }
}