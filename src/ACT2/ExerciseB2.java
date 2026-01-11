package ACT2;

import java.util.*;

public class ExerciseB2 {

    static class TreeNode {
        int val;
        TreeNode left, right;
        // O(1)
        TreeNode(int x) {
            val = x;
            left = right = null;
        }
    }

    static class Tree {
        TreeNode head;
        // O(1)
        Tree() { head = null; }
        
        // O(N)
        void buildPerfectTree(int totalNodes) {
            if (totalNodes == 0) return;

            head = new TreeNode(0); // Valor temporal
            Queue<TreeNode> queue = new LinkedList<>();
            queue.add(head);

            int count = 1;
            while (count < totalNodes) {
                TreeNode current = queue.poll();

                current.left = new TreeNode(0);
                queue.add(current.left);
                count++;

                if (count < totalNodes) {
                    current.right = new TreeNode(0);
                    queue.add(current.right);
                    count++;
                }
            }
        }

        // O(N)
        void labelTreeBackwards(int totalNodes) {
            if (head == null) return;

            List<TreeNode> nodesList = new ArrayList<>();
            Queue<TreeNode> queue = new LinkedList<>();
            queue.add(head);

            while (!queue.isEmpty()) {
                TreeNode current = queue.poll();
                nodesList.add(current);
                if (current.left != null) queue.add(current.left);
                if (current.right != null) queue.add(current.right);
            }

            int label = 1;
            for (int i = nodesList.size() - 1; i >= 0; i--) {
                nodesList.get(i).val = label;
                label++;
            }
        }

        // O(H)
        int traversePath(String path) {
            TreeNode current = head;
            for (int i = 0; i < path.length(); i++) {
                char c = path.charAt(i);
                if (c == 'L') current = current.left;
                else if (c == 'R') current = current.right;
            }
            return current.val;
        }
    }

    // O(2^H) si H <= 10, de lo contrario O(H)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextLine()) {
            String line = sc.nextLine();

            int H = 0;
            String path = "";

            int spaceIndex = line.indexOf(' ');
            if (spaceIndex == -1) {
                H = Integer.parseInt(line);
            } else {
                H = Integer.parseInt(line.substring(0, spaceIndex));
                path = line.substring(spaceIndex).trim();
            }

            if (H <= 10) {
                Tree myTree = new Tree();
                int totalNodes = (1 << (H + 1)) - 1; // 2^(H+1) - 1

                myTree.buildPerfectTree(totalNodes);
                myTree.labelTreeBackwards(totalNodes);

                System.out.println(myTree.traversePath(path));

            } else {
                int index = 1;
                for (int i = 0; i < path.length(); i++) {
                    char c = path.charAt(i);
                    if (c == 'L') index *= 2;
                    else if (c == 'R') index = (index * 2) + 1;
                }

                int totalNodes = (1 << (H + 1)) - 1;
                int label = totalNodes + 1 - index;

                System.out.println(label);
            }
        }
        sc.close();
    }
}

//Big O = O(2^H) si H <= 10 -> Exponencial, de lo contrario O(H) -> Lineal