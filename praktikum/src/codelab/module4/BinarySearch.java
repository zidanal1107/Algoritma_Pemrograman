package codelab.module4;

public class BinarySearch {
    static int binarySearch(int[] data, int target) {
        int low = 0;
        int high = data.length-1;

        while (low <= high) {
            int middle = (low + high) / 2;
            if (data[middle] == target) {
                return middle;
            } else if (data[middle] < target) {
                low = middle+1;
            } else {
                high = middle-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] data = {5,12,17,24,36,48,55,63,78,91};
        int target = 48;

        int result = binarySearch(data,target);

        if (result != -1) {
            System.out.println("Element found at index: "+result);
        } else {
            System.out.println("Element not found");
        }
    }
}
