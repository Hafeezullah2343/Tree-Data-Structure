class SameNode{
    int data;
    SameNode left;
    SameNode right;

    SameNode(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class SameTree {
    public static boolean isSameTree(SameNode root1, SameNode root2){
        if(root1 == null && root2 == null){
            return true;
        }
        if(root1 == null || root2 == null){
            return false;
        }
        if(root1.data != root2.data){
            return false;
        }
        return isSameTree(root1.left, root2.left) && isSameTree(root1.right, root2.right);
    }

    public static void main(String[] args) {
        SameNode root1 = new SameNode(1);
        root1.left = new SameNode(2);
        root1.right = new SameNode(3);

        SameNode root2 = new SameNode(1);
        root2.left = new SameNode(2);
        root2.right = new SameNode(3);

        System.out.println(isSameTree(root1,root2));


    }
}
