class ChildNode{

    int data;
    ChildNode left;
    ChildNode right;

    ChildNode(int data){

        this.data =  data;
        left = null;
        right = null;

    }

}
public class DeleteChildrenNode {

    public static ChildNode deleteChileNode(ChildNode root , int key){

        if(root == null) return null;
        if (key < root.data){
            root.left = deleteChileNode(root.left, key);
        }
        if (key > root.data){
            root.right = deleteChileNode(root.right, key);
        }
        if(root.left == null && root.right == null){
            return null;
        }
        return root;
    }

    public static void display(ChildNode root){
        if(root == null) return;
        display(root.left);
        System.out.print(root.data + " ");
        display(root.right);
    }

    public static void main(String[] args) {
        ChildNode root = new ChildNode(10);
        root.left = new ChildNode(5);
        root.right = new ChildNode(15);

        display(root);
        root =  deleteChileNode(root, 5);
        System.out.println();
        display(root);
    }
}
