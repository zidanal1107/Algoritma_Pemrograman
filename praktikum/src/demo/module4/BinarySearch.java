package demo.module4;

public class BinarySearch {
    public static int searchString(String[] data, String target) {
        int low = 0;
        int high = data.length - 1;

        int i = 0;
        while (low <= high) {
            int middle = (low + high) / 2;
            int cmp = data[middle].compareTo(target);

            i++;
            System.out.printf("Iteration: %d, Data mid: %-10s | Middle: %d, Low: %d, High: %d\n",
                    i,data[middle],middle,low,high);

            if (cmp == 0) {
                System.out.printf("\nTotal iteration: %d",i);
                return middle;
            } else if (cmp < 0) {
                System.out.println("-> "+data[middle] +" < "+target+" find right");
                low = middle + 1;
            } else {
                System.out.println("-> "+data[middle] +" > "+target+" find left");
                high = middle - 1;
            }
        }
        return -1;
    }
    public static int searchInt(int[] data, int target) {
        int low = 0;
        int high = data.length - 1;

        int i = 0;
        while (low <= high) {
            int middle = (low + high) / 2;

            i++;
            System.out.printf("Iteration: %d, Data mid: %-5s | Middle: %d, Low: %d, High: %d\n",
                    i,data[middle],middle,low,high);

            if (data[middle] == target) {
                System.out.printf("\nTotal iteration: %d",i);
                return middle;
            } else if (data[middle] < target) {
                System.out.println("-> "+data[middle] +" < "+target+" find right");
                low = middle + 1;
            } else {
                System.out.println("-> "+data[middle] +" > "+target+" find left");
                high = middle - 1;
            }
        }
        return -1;
    }
}
