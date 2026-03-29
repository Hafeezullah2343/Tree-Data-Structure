import com.sun.source.tree.Tree;

class OneChildNode{

    int data;
    OneChildNode left;
    OneChildNode right;

    OneChildNode(int data){
        this.data = data;
        left=null;
        right=null;
    }
}


public class DeleteChileWithOneNode {

    public static OneChildNode oneChildNode(OneChildNode root, int value) {
        if (root == null) {
            return null;
        }

        if (value < root.data) {
            root.left = oneChildNode(root.left, value);
        }
        else if (value > root.data) {
            root.right = oneChildNode(root.right, value);
        }
        else {
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }
        }

        return root;
    }

    public static void display(OneChildNode root){
        if (root == null) return;

        display(root.left);
        System.out.print(root.data + " ");
        display(root.right);
    }

    public static void main(String[] args) {
        OneChildNode root = new OneChildNode(10);
        root.left = new OneChildNode(5);
        root.right = new OneChildNode(15);
        root.left.left = new OneChildNode(2);

        display(root);
        System.out.println();
        root = oneChildNode(root, 5);
        display(root);


    }
}
