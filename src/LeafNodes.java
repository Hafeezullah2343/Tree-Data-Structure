
class LeafNode {
    int data;
    NodeLevel left;
    NodeLevel right;

    LeafNode(int data) {
        this.data = data;
        left = right = null;
    }
}

public class LeafNodes {

    public static void printLeafNodes(NodeLevel root) {
        if (root == null) return;

        if (root.left == null && root.right == null){
            System.out.print(root.data+" ");
        }
        if (root.left != null) {
            printLeafNodes(root.left);
        }
        if (root.right != null) {
            printLeafNodes(root.right);
        }
    }

    public static void main(String[] args) {
        NodeLevel root = new NodeLevel(1);
        root.left = new NodeLevel(2);
        root.right = new NodeLevel(3);
        root.left.left = new NodeLevel(4);


        printLeafNodes(root);
    }
}
