class PreNode {
    int data;
    PreNode left, right;

    PreNode(int data) {
        this.data = data;
        left = right = null;
    }
}

public class PreOrderedTraversal {
    PreNode root;

    void inOrder(PreNode node) {
        if(node == null) return;
        System.out.print(node.data + " ");
        inOrder(node.left);
        inOrder(node.right);
    }

    public static void main(String[] args) {
        PreOrderedTraversal tree = new PreOrderedTraversal();
        tree.root = new PreNode(4);
        tree.root.left = new PreNode(2);
        tree.root.right = new PreNode(6);
        tree.root.left.left = new PreNode(1);
        tree.root.left.right = new PreNode(3);
        tree.root.right.left = new PreNode(5);
        tree.root.right.right = new PreNode(7);

        System.out.print("In-Order Traversal: ");
        tree.inOrder(tree.root);
    }
}