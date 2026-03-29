class PostNode {
    int data;
    PostNode left, right;

    PostNode(int data) {
        this.data = data;
        left = right = null;
    }
}

public class PostOrdered {
    PostNode root;

    void inOrder(PostNode node) {
        if(node == null) return;
        inOrder(node.left);
        inOrder(node.right);
        System.out.print(node.data + " ");
    }

    public static void main(String[] args) {
        PostOrdered tree = new PostOrdered();
        tree.root = new PostNode(4);
        tree.root.left = new PostNode(2);
        tree.root.right = new PostNode(6);
        tree.root.left.left = new PostNode(1);
        tree.root.left.right = new PostNode(3);
        tree.root.right.left = new PostNode(5);
        tree.root.right.right = new PostNode(7);

        System.out.print("In-Order Traversal: ");
        tree.inOrder(tree.root);
    }
}