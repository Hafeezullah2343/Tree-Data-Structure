class InvertNode{

    int data;
    InvertNode left,right;

    InvertNode(int data){
        this.data = data;
        left = right = null;
    }
}

public class InvertBinaryTree {

    public static InvertNode invert(InvertNode root){
        if(root == null)
            return null;

        InvertNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invert(root.left);
        invert(root.right);

        return root;
    }

    public static void display(InvertNode root){
        if(root == null)
            return;
        display(root.left);
        System.out.print(root.data+" ");
        display(root.right);
    }

    public static void main(String[] args) {

        InvertNode root = new InvertNode(1);
        root.left = new InvertNode(2);
        root.right = new InvertNode(3);

        display(root);
        System.out.println();
        InvertNode root1 = invert(root);
        display(root1);

    }
}
