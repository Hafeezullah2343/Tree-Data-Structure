import java.util.LinkedList;
import java.util.Queue;

class InsertNode{

    int data;
    InsertNode left;
    InsertNode right;

    InsertNode(int data){
        this.data = data;
        left = right = null;
    }
}

public class InsertionInTree {

    public static InsertNode insertNewNode(InsertNode root,int data){

        if(root == null){
            return new InsertNode(data);
        }

        Queue<InsertNode> queue = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()){
            InsertNode temp =  queue.remove();
            if(temp.left == null){
                temp.left = new InsertNode(data);
                return root;
            }else {
                queue.add(temp.left);
            }

            if(temp.right == null){
                temp.right = new InsertNode(data);
                return root;
            }else {
                queue.add(temp.right);
            }
        }
        return root;
    }

    public static void levelOrder(InsertNode root){
        Queue<InsertNode> queue = new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            InsertNode temp = queue.remove();
            System.out.print(temp.data + " ");
            if(temp.left != null){
                queue.add(temp.left);
            }
            if(temp.right != null){
                queue.add(temp.right);
            }
        }
    }


    public static void main(String[] args) {
        InsertNode root = new InsertNode(1);
        root.left = new InsertNode(2);
        root.right = new InsertNode(3);
        root.left.left = new InsertNode(4);

        root = insertNewNode(root , 40);
        levelOrder(root);
    }
}