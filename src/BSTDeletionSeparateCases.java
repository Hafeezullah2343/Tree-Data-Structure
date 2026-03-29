class NodeInsertBST {
    int data;
    NodeInsertBST left, right;

    NodeInsertBST(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BSTDeletionSeparateCases {

    static NodeInsertBST minValueNode(NodeInsertBST root) {
        NodeInsertBST current = root;
        while (current.left != null)
            current = current.left;
        return current;
    }

    static NodeInsertBST deleteNode(NodeInsertBST root, int key) {
        if (root == null)
            return null;

        if (key < root.data) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.data) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null && root.right == null) {
                System.out.println("Deleting leaf node: " + root.data);
                return null;
            } else if (root.left == null) {
                System.out.println("Deleting node with only right child: " + root.data);
                return root.right;
            } else if (root.right == null) {
                System.out.println("Deleting node with only left child: " + root.data);
                return root.left;
            } else {
                System.out.println("Deleting node with two children: " + root.data);
                NodeInsertBST successor = minValueNode(root.right); // Inorder successor
                root.data = successor.data;                         // Replace value
                root.right = deleteNode(root.right, successor.data); // Delete successor
            }
        }

        return root;
    }

    static void inorder(NodeInsertBST root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        NodeInsertBST root = new NodeInsertBST(5);
        root.left = new NodeInsertBST(3);
        root.right = new NodeInsertBST(7);
        root.left.left = new NodeInsertBST(2);
        root.left.right = new NodeInsertBST(4);
        root.right.left = new NodeInsertBST(6);
        root.right.right = new NodeInsertBST(8);

        System.out.println("BST Inorder before deletion:");
        inorder(root); // 2 3 4 5 6 7 8
        System.out.println();
    }
}
        