package codelab.module4;

public class InterpolationSearch {
    static int interpolationSearch(int[] data, int target) {
        int low = 0;
        int high = data.length-1;

        int i = 0;
        while (low <= high && target >= data[low] && target <= data[high]) {
            int middle = low + ((target-data[low]) * (high - low)) / (data[high] - data[low]);
            i++;
            System.out.println(i);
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
        int[] data = {3,9,11,12,15,17,23,31,35};
        int target = 15;

        int result = interpolationSearch(data,target);

        if (result != -1) {
            System.out.println("Element found at index: "+result);
        } else {
            System.out.println("Element not found");
        }
    }
}
