import java.util.LinkedList;
import java.util.Queue;

class LevelNode{

    int data;
    LevelNode left;
    LevelNode right;

    LevelNode(int data) {

        this.data = data;
        left = null;
        right = null;

    }
}

public class LevelOrderedTraversal {

    public static void level(LevelNode root){
        if(root == null) return;
        Queue<LevelNode> queue = new LinkedList<LevelNode>();
        queue.add(root);

        while(!queue.isEmpty()){
            LevelNode node = queue.remove();
            System.out.print(node.data + " ");
            if(node.left != null)
                queue.add(node.left);
            if(node.right != null)
                queue.add(node.right);
        }
    }

    public static void main(String[] args) {
        LevelNode root = new LevelNode(1);
        root.left = new LevelNode(2);
        root.right = new LevelNode(3);
        root.left.left = new LevelNode(4);
        root.left.right = new LevelNode(5);
        root.right.left = new LevelNode(6);
        root.right.right = new LevelNode(7);

        level(root);
    }
}