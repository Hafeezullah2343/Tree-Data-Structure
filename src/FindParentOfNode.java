class ParentNode {

    int data;
    ParentNode left;
    ParentNode right;

    ParentNode(int data) {

        this.data = data;
        left = null;
        right = null;

    }
}


public class FindParentOfNode {

    public static int findParent(ParentNode root,int target){

        if(root == null){
            return -1;
        }
        if(root.data == target){
            return root.data;
        }
        if(root.left != null && root.left.data == target){
            return root.data;
        }
        if(root.right != null && root.right.data == target){
            return root.data;
        }

        int left = findParent(root.left,target);
        if(left!=-1){
            return left;
        }
        return findParent(root.right,target);
    }

    public static void main(String[] args) {

        ParentNode root = new ParentNode(10);
        root.left = new ParentNode(5);
        root.right = new ParentNode(15);

        System.out.println(findParent(root,15));
    }
}
