package demo.module6;

import java.util.*;

public class Huffman {
    private static final int BITS_PER_CHAR = 8;   // original encoding assumed 8 bits per character

    static class Node {
        char ch;             // meaningful only for leaves
        int freq;
        int order;           // creation order, used as tie-breaker for deterministic output
        Node left, right;

        Node(char ch, int freq, int order) {
            this.ch = ch;
            this.freq = freq;
            this.order = order;
        }

        Node(int freq, Node left, Node right, int order) {
            this.freq = freq;
            this.left = left;
            this.right = right;
            this.order = order;
        }

        boolean isLeaf() {
            return left == null && right == null;
        }
    }

    private final Map<Character, Integer> frequencies = new HashMap<>();
    private final Map<Character, String> codes = new HashMap<>();
    private Node root;

    // Full pipeline: frequencies -> tree -> codes -> compression result
    public void compress(String message) {
        if (message == null || message.trim().isEmpty()) {
            System.out.println("Invalid input: message is empty, nothing to compress.");
            return;
        }
        frequencies.clear();
        codes.clear();

        countFrequencies(message);
        buildTree();
        generateCodes();
        printCompression(message);
    }

    // Step 1: count each character
    private void countFrequencies(String message) {
        for (char c : message.toCharArray()) {
            frequencies.put(c, frequencies.getOrDefault(c, 0) + 1);
        }
        System.out.println("=== Step 1: Character frequencies ===");
        List<Character> sorted = new ArrayList<>(frequencies.keySet());
        Collections.sort(sorted);
        for (char c : sorted) {
            System.out.println("  '" + c + "' : " + frequencies.get(c));
        }
        System.out.println();
    }

    // Step 2: build the Huffman tree, always merging the two lowest-frequency nodes
    private void buildTree() {
        PriorityQueue<Node> queue = new PriorityQueue<>(
                Comparator.<Node>comparingInt(n -> n.freq).thenComparingInt(n -> n.order));
        int order = 0;

        List<Character> sorted = new ArrayList<>(frequencies.keySet());
        Collections.sort(sorted);
        for (char c : sorted) {
            queue.add(new Node(c, frequencies.get(c), order++));
        }

        System.out.println("=== Step 2: Building the Huffman tree ===");
        if (queue.size() == 1) {
            root = queue.poll();
            System.out.println("  Only one unique character, no merge needed.\n");
            return;
        }

        int step = 1;
        while (queue.size() > 1) {
            Node left = queue.poll();
            Node right = queue.poll();
            Node parent = new Node(left.freq + right.freq, left, right, order++);
            System.out.println("  Merge " + step + ": " + label(left) + " (" + left.freq + ")"
                    + " + " + label(right) + " (" + right.freq + ")"
                    + " = " + label(parent) + " (" + parent.freq + ")");
            queue.add(parent);
            step++;
        }
        root = queue.poll();
        System.out.println();
        System.out.println("Tree structure:");
        printTree(root, "  ");
        System.out.println();
    }

    // Label of a node: leaves show their character, internal nodes show the characters they contain
    private String label(Node n) {
        StringBuilder sb = new StringBuilder();
        collectLeaves(n, sb);
        return sb.toString();
    }

    private void collectLeaves(Node n, StringBuilder sb) {
        if (n == null) return;
        if (n.isLeaf()) {
            sb.append(n.ch);
            return;
        }
        collectLeaves(n.left, sb);
        collectLeaves(n.right, sb);
    }

    // Tree printed with indentation: L = left branch (0), R = right branch (1)
    private void printTree(Node n, String indent) {
        if (n.isLeaf()) {
            System.out.println(indent + "'" + n.ch + "' (freq " + n.freq + ")");
            return;
        }
        System.out.println(indent + "[" + label(n) + "] (freq " + n.freq + ")");
        printTree(n.left, indent + "  L-");
        printTree(n.right, indent + "  R-");
    }

    // Step 3: traverse the tree, left = 0 and right = 1
    private void generateCodes() {
        if (root.isLeaf()) {
            codes.put(root.ch, "0");   // single-character message gets code "0"
        } else {
            assignCodes(root, "");
        }

        System.out.println("=== Step 3: Huffman codes ===");
        List<Character> sorted = new ArrayList<>(codes.keySet());
        Collections.sort(sorted);
        System.out.println("  Char | Freq | Code");
        for (char c : sorted) {
            System.out.println("  '" + c + "'  | " + String.format("%4d", frequencies.get(c))
                    + " | " + codes.get(c));
        }
        System.out.println();
    }

    private void assignCodes(Node node, String code) {
        if (node.isLeaf()) {
            codes.put(node.ch, code);
            return;
        }
        assignCodes(node.left, code + "0");
        assignCodes(node.right, code + "1");
    }

    // Step 4: compare original size with compressed size
    private void printCompression(String message) {
        int originalBits = message.length() * BITS_PER_CHAR;
        int compressedBits = 0;
        for (char c : message.toCharArray()) {
            compressedBits += codes.get(c).length();
        }

        System.out.println("=== Step 4: Compression result ===");
        System.out.println("  Original size   : " + originalBits + " bits ("
                + message.length() + " chars x " + BITS_PER_CHAR + " bits)");
        System.out.println("  Compressed size : " + compressedBits + " bits");
        double saved = 100.0 * (originalBits - compressedBits) / originalBits;
        System.out.printf("  Space saved     : %.2f%%%n", saved);
        System.out.println();
    }
}