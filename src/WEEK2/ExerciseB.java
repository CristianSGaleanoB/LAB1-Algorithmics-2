package WEEK2;

import java.util.Scanner;


public class ExerciseB {

    static class Node{
        long value;
        int height;
        int size;
        Node left, right;
        // O(1)
        Node(long value){
            this.value = value;
            this.height = 1;
            this.size = 1;
        }
    }

    static Node root;
    static int k;
    // O(1)
    private static int height(Node node ) { return node == null ? 0 : node.height;}
    // O(1)
    private static int size(Node node ) { return node == null ? 0 : node.size;}
    // O(1)
    private static void updateNode(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
        node.size =  1 + size(node.left) + size(node.right);
    }
    // O(1)
    private static int getBalance(Node node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }
    // O(1)
    private static Node rotateRight(Node node) {
        Node newRoot = node.left;
        Node right = newRoot.right;

        newRoot.right = node;
        node.left = right;

        updateNode(node);
        updateNode(newRoot);
        return newRoot;
    }
    // O(1)
    private static Node rotateLeft(Node node) {
        Node newRoot = node.right;
        Node left = newRoot.left;
        
        newRoot.left = node;
        node.right = left;
        
        updateNode(node);
        updateNode(newRoot);
        return newRoot;
    }
    // O(1)
    private static Node rebalance(Node node) {
        updateNode(node);
        int balance = getBalance(node);

        if (balance > 1){
            if (getBalance(node.left ) < 0 ){
                node.left = rotateLeft(node.left);
            }
            return  rotateRight(node);
        }

        if  (balance < -1){
            if (getBalance(node.right ) > 0 ) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }

        return  node;
    }
    // O(log k)
    public static void insert(long value){
        if (size(root) < k){
            root = insertRecursive(root, value);
        } else {
            long currentMin = getMinValue(root);

            if (value > currentMin){
                delete(currentMin);
                root = insertRecursive(root, value);
            }
        }
    }
    // O(log k)
    private static Node insertRecursive(Node node, long value) {
        if (node == null) {
            return new Node(value);
        }

        if ( value < node.value) {
            node.left =  insertRecursive(node.left,  value);
        } else {
            node.right = insertRecursive(node.right, value);
        }

        return rebalance(node);
    }
    // O(log k)
    public static void delete( long value){
        root = deleteRecursive(root,  value);
    }
    // O(log k)
    private static Node deleteRecursive(Node node, long  value){
        if (node == null) return node;

        if ( value < node.value) {
            node.left = deleteRecursive(node.left,  value);
        }else if ( value > node.value) {
            node.right = deleteRecursive(node.right,  value);
        }else {
            if (node.left == null || node.right == null){
                Node temp = node.left != null ? node.left : node.right;

                if (temp ==  null){
                    node = null;
                } else node = temp;
            } else {
                Node temp = minValue(node.right);
                node.value = temp.value;

                node.right = deleteRecursive(node.right, temp.value);
            }
        }

        if (node == null) return node;

        return rebalance(node);

    }
    // O(log k)
    private static long getMinValue(Node node){
        Node current = node;
        while (current.left != null){
            current = current.left;
        }
        return current.value;
    }
    // O(log k)
    private static Node minValue(Node node){
        Node current = node;
        while (current.left != null){
            current = current.left;
        }

        return current;
    }
    // O(n * log k)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()) {
            int n = sc.nextInt();
            int k_limit = sc.nextInt();

            root = null;
            k = k_limit;

            for (int i = 0; i < n; i++) {
                String op = sc.next();

                if (op.equals("I")) {
                    long val = sc.nextLong();
                    insert(val);
                } else if (op.equals("Q")) {
                    System.out.println(getMinValue(root));
                }
            }
        }
        sc.close();
    }
}

//Big O = O(n * log k) -> Logarítmica
