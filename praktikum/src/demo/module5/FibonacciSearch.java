package demo.module5;

public class FibonacciSearch {
    public static int fibonacciSearch(String[] arr, String x, int n) {
        int fibMMm2 = 0, fibMMm1 = 1, fibM = fibMMm1 + fibMMm2;

        while (fibM < n) {
            fibMMm2 = fibMMm1;
            fibMMm1 = fibM;
            fibM = fibMMm1 + fibMMm2;
        }

        int offset = -1;

        int iter = 1;
        while (fibM > 1) {
            int i = Math.min(offset + fibMMm2, n - 1);
            int xArr = arr[i].compareTo(x);

            System.out.printf("Iteration: %d | fibM: %d, fibMMm1: %d, fibMMm2: %d, Offset: %d\n", iter++, fibM, fibMMm1, fibMMm2, offset);

            if (xArr < 0) {
                fibM = fibMMm1;
                fibMMm1 = fibMMm2;
                fibMMm2 = fibM - fibMMm1;
                offset = i;
            } else if (xArr > 0) {
                fibM = fibMMm2;
                fibMMm1 = fibMMm1 - fibMMm2;
                fibMMm2 = fibM - fibMMm1;
            } else {
                System.out.printf("\nTotal iteration: %d", iter - 1);
                return i;
            }
        }

        if (fibMMm1 == 1 && offset + 1 < n && arr[offset + 1].equals(x)) {
            System.out.printf("\nTotal iteration: %d", iter - 1);
            return offset + 1;
        }

        return -1;
    }
}
