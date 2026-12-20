package demo.module6;

public class BST {
    private static final int MAX_SIZE = 1024;
    private static final String[] tree = new String[MAX_SIZE];
    private static int count = 0;
    private static int lastIndex = 0;   // highest occupied index, used for display

    // Returns the normalized query, or null if the input is empty
    private static String normalize(String query) {
        if (query == null || query.trim().isEmpty()) {
            return null;
        }
        return query.trim().toLowerCase();
    }

    // Inserts a query, showing each comparison step and the final index
    public static boolean insert(String query) {
        String q = normalize(query);
        if (q == null) {
            System.out.println("Invalid input: empty query is not saved.");
            return false;
        }

        if (count == 0) {
            tree[1] = q;
            count = 1;
            lastIndex = 1;
            System.out.println("Inserted '" + q + "' as root at index 1.");
            return true;
        }

        int i = 1;
        while (i < MAX_SIZE && tree[i] != null) {
            int cmp = q.compareTo(tree[i]);
            if (cmp == 0) {
                System.out.println("Duplicate query '" + q + "' at index " + i + ", not saved.");
                return false;
            }
            String direction = (cmp < 0) ? "left" : "right";
            System.out.println("  Compare '" + q + "' with '" + tree[i] + "' (index " + i + ") -> go " + direction);
            i = (cmp < 0) ? 2 * i : 2 * i + 1;
        }

        if (i >= MAX_SIZE) {
            System.out.println("Capacity exceeded: array has no free index for '" + q + "'.");
            return false;
        }

        tree[i] = q;
        count++;
        lastIndex = Math.max(lastIndex, i);
        System.out.println("Inserted '" + q + "' at index " + i + ".");
        return true;
    }

    // Searches for a query, showing the number of comparisons
    public static boolean search(String query) {
        String q = normalize(query);
        if (q == null) {
            System.out.println("Invalid input: empty query.");
            return false;
        }

        int i = 1;
        int comparisons = 0;
        while (i < MAX_SIZE && tree[i] != null) {
            comparisons++;
            int cmp = q.compareTo(tree[i]);
            if (cmp == 0) {
                System.out.println("Found '" + q + "' at index " + i + " (" + comparisons + " comparisons).");
                return true;
            }
            i = (cmp < 0) ? 2 * i : 2 * i + 1;
        }
        System.out.println("'" + q + "' not found (" + comparisons + " comparisons).");
        return false;
    }

    // Prints the tree level by level, with the array index of every position
    public static void printStructure() {
        if (count == 0) {
            System.out.println("Tree is empty.");
            return;
        }
        System.out.println("Tree structure (array index -> value):");
        int level = 0;
        while ((1 << level) <= lastIndex) {
            System.out.print("  Level " + level + ": ");
            int start = 1 << level;
            int end = Math.min((1 << (level + 1)) - 1, lastIndex);
            for (int i = start; i <= end; i++) {
                String value = (tree[i] == null) ? "-" : tree[i];
                System.out.print("[" + i + "]=" + value + "  ");
            }
            System.out.println();
            level++;
        }
    }

    // In-order traversal: left, node, right. Gives the autocomplete list in alphabetical order.
    public static void inOrder() {
        System.out.print("Search history (sorted): ");
        inOrderRec(1);
        System.out.println();
    }

    private static void inOrderRec(int i) {
        if (i >= MAX_SIZE || tree[i] == null) return;
        inOrderRec(2 * i);
        System.out.print(tree[i] + " ");
        inOrderRec(2 * i + 1);
    }

    public static int size() {
        return count;
    }
}