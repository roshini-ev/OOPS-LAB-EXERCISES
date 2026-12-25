import java.util.LinkedList;
import java.util.Queue;

class TreeNode<T> {
    T data;
    TreeNode<T> left;
    TreeNode<T> right;

    public TreeNode(T data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

/**
 * Question 09: Binary Tree Traversals (DFS & BFS)
 * Implements generic TreeNode and BinaryTree with In-Order, Pre-Order, Post-Order, and Level-Order traversals.
 */
public class Main<T> {
    TreeNode<T> root;

    public Main() {
        this.root = null;
    }

    public void inOrderTraversal(TreeNode<T> node) {
        if (node == null) return;
        inOrderTraversal(node.left);
        System.out.print(node.data + " ");
        inOrderTraversal(node.right);
    }

    public void preOrderTraversal(TreeNode<T> node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preOrderTraversal(node.left);
        preOrderTraversal(node.right);
    }

    public void postOrderTraversal(TreeNode<T> node) {
        if (node == null) return;
        postOrderTraversal(node.left);
        postOrderTraversal(node.right);
        System.out.print(node.data + " ");
    }

    public void breadthFirstSearch() {
        if (root == null) return;
        Queue<TreeNode<T>> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode<T> current = queue.poll();
            System.out.print(current.data + " ");
            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
    }

    public static void main(String[] args) {
        Main<Integer> tree = new Main<>();
        tree.root = new TreeNode<>(1);
        tree.root.left = new TreeNode<>(2);
        tree.root.right = new TreeNode<>(3);
        tree.root.left.left = new TreeNode<>(4);
        tree.root.left.right = new TreeNode<>(5);

        System.out.print("DFS - In-Order Traversal: ");
        tree.inOrderTraversal(tree.root);
        System.out.println();

        System.out.print("DFS - Pre-Order Traversal: ");
        tree.preOrderTraversal(tree.root);
        System.out.println();

        System.out.print("DFS - Post-Order Traversal: ");
        tree.postOrderTraversal(tree.root);
        System.out.println();

        System.out.print("BFS - Level-Order Traversal: ");
        tree.breadthFirstSearch();
        System.out.println();

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name:Vivaka Roshini P");
        System.out.println("Reg.no:2117250020520");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }
}
