class DepthNode {
    int data;
    DepthNode left, right;
    DepthNode(int d) { data = d; left = right = null; }
}

public class DepthOfTree {
    DepthNode root;

    int maxDepth(DepthNode node) {
        if (node == null) return 0;
        int leftDepth = maxDepth(node.left);
        int rightDepth = maxDepth(node.right);
        return Math.max(leftDepth, rightDepth) + 1;
    }

    public static void main(String[] args) {
        DepthOfTree tree = new DepthOfTree();
        tree.root = new DepthNode(1);
        tree.root.left = new DepthNode(2);
        tree.root.right = new DepthNode(3);
        tree.root.left.left = new DepthNode(4);
        tree.root.left.right = new DepthNode(5);

        System.out.println("Maximum Depth: " + tree.maxDepth(tree.root));
    }
}