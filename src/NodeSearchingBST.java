class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int value) {
        data = value;
        left = right = null;
    }
}

public class NodeSearchingBST {

    TreeNode root;

    boolean search(TreeNode node, int target) {
        if (node == null) return false;

        if (node.data == target) return true;

        if (target < node.data)
            return search(node.left, target);   // go left
        else
            return search(node.right, target);  // go right
    }

    public static void main(String[] args) {
        NodeSearchingBST tree = new NodeSearchingBST();

        // Create BST
        tree.root = new TreeNode(10);
        tree.root.left = new TreeNode(5);
        tree.root.right = new TreeNode(15);
        tree.root.left.left = new TreeNode(2);
        tree.root.left.right = new TreeNode(7);
        tree.root.right.right = new TreeNode(20);

        System.out.println("Find 7: " + tree.search(tree.root, 7));
        System.out.println("Find 12: " + tree.search(tree.root, 12));
    }
}