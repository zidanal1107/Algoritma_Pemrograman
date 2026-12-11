package codelab.module6;

import java.util.*;

class HuffmanCoding {

    static class Node {
        char ch;
        int freq;
        Node left, right;

        Node(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }

        Node(int freq, Node left, Node right) {
            this.freq = freq;
            this.left = left;
            this.right = right;
        }
    }

    static void printCodes(Node root, String code) {
        // Daun: node tanpa anak berisi karakter
        if (root.left == null && root.right == null) {
            System.out.println(root.ch + " = " + code);
            return;
        }

        printCodes(root.left, code + "0");    // cabang kiri diberi bit 0
        printCodes(root.right, code + "1");   // cabang kanan diberi bit 1
    }
}

public class Huffman {
    public static void main(String[] args) {

        String text = "AAABCABCBD";

        Map<Character, Integer> frequency = new HashMap<>();

        for (char c : text.toCharArray()) {
            frequency.put(
                    c,
                    frequency.getOrDefault(c, 0) + 1
            );
        }

        PriorityQueue<HuffmanCoding.Node> queue =
                new PriorityQueue<>(
                        Comparator.comparingInt(n -> n.freq)
                );

        for (var entry : frequency.entrySet()) {
            queue.add(
                    new HuffmanCoding.Node(entry.getKey(), entry.getValue())
            );
        }

        while (queue.size() > 1) {

            HuffmanCoding.Node left = queue.poll();
            HuffmanCoding.Node right = queue.poll();

            HuffmanCoding.Node parent = new HuffmanCoding.Node(
                    left.freq + right.freq,
                    left,
                    right
            );

            queue.add(parent);
        }

        HuffmanCoding.Node root = queue.poll();

        System.out.println("Huffman Codes:");

        HuffmanCoding.printCodes(root, "");
    }
}