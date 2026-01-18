package WEEK2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Main {

    static class Node{
        int priority;
        int clientCode;
        int height;
        Node left, right;
        // O(1)
        Node(int priority, int clientCode){
            this.priority = priority;
            this.clientCode = clientCode;
            this.height = 1;
        }
    }

    static Node root;
    // O(1)
    private int height(Node node ) { return node == null ? 0 : node.height;}
    // O(1)
    private void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }
    // O(1)
    private int getBalance(Node node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }
    // O(1)
    private Node rotateRight(Node node) {
        Node newRoot = node.left;
        Node right = newRoot.right;

        newRoot.right = node;
        node.left = right;

        updateHeight(node);
        updateHeight(newRoot);
        return newRoot;
    }
    // O(1)
    private Node rotateLeft(Node node) {
        Node newRoot = node.right;
        Node left = newRoot.left;
        newRoot.left = node;
        node.right = left;
        updateHeight(node);
        updateHeight(newRoot);
        return newRoot;
    }
    // O(1)
    private Node rebalance(Node node) {
        updateHeight(node);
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
    // O(log N)
    public void insert( int priority, int clientCode){
        root = insertClient(root, priority, clientCode);
    }
    // O(log N)
    private Node insertClient(Node node, int priority, int clientCode) {
        if (node == null) {
            return new Node(priority, clientCode);
        }

        if (priority < node.priority) {
            node.left =  insertClient(node.left, priority, clientCode);
        } else if (priority > node.priority) {
            node.right = insertClient(node.right, priority, clientCode);
        } else return node;

        return rebalance(node);
    }
    // O(log N)
    public void delete( int priority){
        root = deleteClient(root, priority);
    }
    // O(log N)
    private Node deleteClient(Node node, int priority){
        if (node == null) return node;

        if (priority < node.priority) {
            node.left = deleteClient(node.left, priority);
        }else if (priority > node.priority) {
            node.right = deleteClient(node.right, priority);
        }else {
            if (node.left == null || node.right == null){
                Node temp = node.left != null ? node.left : node.right;

                if (temp ==  null){
                    node = null;
                } else {
                    node = temp;
                }
            } else {
                Node temp = minValue(node.right);
                node.priority = temp.priority;
                node.clientCode = temp.clientCode;

                node.right = deleteClient(node.right, temp.priority);
            }
        }

        if (node == null) return node;

        return rebalance(node);

    }
    // O(log N)
    private Node minValue(Node node){
        Node current = node;
        while (current.left != null){
            current = current.left;
        }

        return current;
    }
    // O(log N)
    public int serveMax(){
        if (root == null) return 0;

        Node maxNode = root;
        while (maxNode.right != null){
            maxNode = maxNode.right;
        }

        int clientCodeToReturn = maxNode.clientCode;
        delete(maxNode.priority);
        return clientCodeToReturn;
    }
    // O(log N)
    public int serveMin(){
        if (root == null) return 0;
        Node minNode = root;
        while (minNode.left != null){
            minNode = minNode.left;
        }
        int clientCodeToReturn = minNode.clientCode;
        delete(minNode.priority);
        return clientCodeToReturn;
    }
    // O(M * log N)
    public static void main(String[] args) throws IOException {
        Main bank = new Main();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        String line;
        while ((line = br.readLine()) != null && !line.isEmpty()) {
            String[] parts = line.trim().split("\\s+");

            if (parts.length == 0) continue;

            int op = Integer.parseInt(parts[0]);

            if (op == 0) {
                break;
            } else if (op == 1) {
                int code = Integer.parseInt(parts[1]);
                int priority = Integer.parseInt(parts[2]);
                bank.insert(priority, code);
            } else if (op == 2) {
                out.println(bank.serveMax());
            } else if (op == 3) {
                out.println(bank.serveMin());
            }
        }

        out.flush();
        out.close();
        br.close();
    }

}

//Big O = O(M * log N) -> Logarítmica
