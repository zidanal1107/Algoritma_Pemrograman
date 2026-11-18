package codelab.module4;

public class LinearSearch {
    static int linearSearch(int[] data, int target) {
        for (int i=0;i< data.length;i++) {
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] data = {34,7,92,41,58,13,76,25,63,49};
        int targer = 41;

        int result = linearSearch(data,targer);
        if (result != -1) {
            System.out.println("Element found at index: "+result);
        } else {
            System.out.println("Element not found");
        }
    }
}
