package codelab.module6;

class MyBST {
    static class Node {
        int data;
        Node right, left;

        Node(int data) {
            this.data = data;
        }
    }

    Node root;

    public void insert (int data) {
        root = insertRec(root, data);
    }

    static Node insertRec(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    public boolean search(int data) {
        return searchRec(root, data);
    }

    static boolean searchRec(Node root, int data) {
        if (root == null) {
            return false;
        }
        if (root.data == data) {
            return true;
        }
        if (data < root.data) {
            return searchRec(root.left, data);
        }
        return searchRec(root.right, data);
    }

    public void delete(int data) {
        root = deleteRec(root, data);
    }

    static Node deleteRec(Node root, int data) {
        if (root == null) {
            return null;
        }

        if (data < root.data) {
            root.left = deleteRec(root.left, data);
        } else if (data > root.data) {
            root.right = deleteRec(root.right, data);
        } else {
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }
            Node successor = findMin(root.right);
            root.data = successor.data;
            root.right = deleteRec(root.right, successor.data);
        }
        return root;
    }

    static Node findMin(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }
}

public class BST {
    public static void main(String[] args) {
        MyBST bst = new MyBST();
        bst.insert(20);
        bst.insert(10);
        bst.insert(30);

        System.out.println(bst.search(20));
        bst.delete(20);
        System.out.println(bst.search(20));
        System.out.println(bst.search(10));
        System.out.println(bst.search(30));
    }
}