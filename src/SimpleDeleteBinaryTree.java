class SimpleNode {
    int data;
    SimpleNode left, right;

    SimpleNode(int data) {
        this.data = data;
        left = right = null;
    }
}

public class SimpleDeleteBinaryTree {

    public static SimpleNode deleteNode(SimpleNode root, int key) {
        if (root == null)
            return null;

        if (root.data == key)
            return null;

        root.left = deleteNode(root.left, key);
        root.right = deleteNode(root.right, key);

        return root;
    }
    public static void inorder(SimpleNode root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {
        SimpleNode root = new SimpleNode(1);
        root.left = new SimpleNode(2);
        root.right = new SimpleNode(3);
        root.left.left = new SimpleNode(4);
        root.left.right = new SimpleNode(5);

        System.out.println("Before deletion:");
        inorder(root);

        root = deleteNode(root, 2);

        System.out.println("\nAfter deletion of 2:");
        inorder(root);
    }
}