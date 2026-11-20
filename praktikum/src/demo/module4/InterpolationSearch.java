package demo.module4;

public class InterpolationSearch {
    public static int searchString(String[] data, String target) {
        int low = 0;
        int high = data.length-1;
        int i = 0;

        while (low <= high && target.compareTo(data[low]) >= 0 && target.compareTo(data[high]) <= 0) {
            int l = data[low].charAt(0);
            int h = data[high].charAt(0);
            int t = target.charAt(0);

            int pos = low + ((t - l) * (high-low)) / (h - l);

            i++;
            System.out.printf("Iteration: %d, Data mid: %-10s | Pos: %d, Low: %d, High: %d\n",
                    i,data[pos],pos,low,high);

            if (data[pos].equals(target)) {
                System.out.printf("\nTotal iteration: %d",i);
                return pos;
            } else if (data[pos].charAt(0) < t) {
                low = pos +1;
            } else {
                high = pos -1;
            }
        }
        return -1;
    }
    public static int searchInt(int[] data, int target) {
        int low = 0;
        int high = data.length-1;
        int i = 0;

        while (low <= high && target >= data[low] && target <= data[high]) {
            int pos = low + ((target - data[low]) * (high-low)) / (data[high] - data[low]);

            i++;
            System.out.printf("Iteration: %d, Data mid: %-5s | Pos: %d, Low: %d, High: %d\n",
                    i,data[pos],pos,low,high);

            if (data[pos] == target) {
                System.out.printf("\nTotal iteration: %d",i);
                return pos;
            } else if (data[pos] < target) {
                System.out.println("-> "+data[pos] +" < "+target+" find right");
                low = pos +1;
            } else {
                System.out.println("-> "+data[pos] +" > "+target+" find left");
                high = pos -1;
            }
        }
        return -1;
    }
}
