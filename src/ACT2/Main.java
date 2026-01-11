package ACT2;

import java.util.Scanner;

public class Main {
    // O(n^2)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int n = sc.nextInt();

            Tree tree = new Tree();
            for (int i = 0; i < n; i++) {
                int val = sc.nextInt();
                tree.Insert(val);
            }

            System.out.println(tree.IsBalanced());
        }

        sc.close();
    }
}


class TreeNode
{
    int val;
    TreeNode left, right;
    // O(1)
    TreeNode(int x)
    {
        val = x;
        left = right = null;
    }
}

class Tree
{
    TreeNode head;
    // O(1)
    Tree(){
        head = null;
    }

    // O(h)
    void Insert(int val){
        head = insert(head, val);
    }

    // O(h)
    private TreeNode insert(TreeNode root, int value){
        if(root == null){
            return new TreeNode(value);
        }

        if (value < root.val){
            root.left = insert(root.left, value);
        }else if(value >= root.val){
            root.right = insert(root.right, value);
        }
        return root;
    }

    // O(n)
    private int checkDepth(TreeNode node){
        if (node == null){
            return 0;
        }

        int leftDepth = checkDepth(node.left);
        if (leftDepth == -1) return -1;

        int rightDepth = checkDepth(node.right);
        if (rightDepth == -1) return -1;


        int result = Math.abs(leftDepth - rightDepth);

        if (result > 1){
            return -1;
        }

        return 1 + Math.max(leftDepth, rightDepth);
    }

    // O(n)
    int IsBalanced(){
        if(checkDepth(head) == -1){
            return 0;
        }else {
            return 1;
        }
    }
}

//Big O = O(n^2) -> Cuadrática
