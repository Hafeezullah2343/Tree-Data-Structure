
class NodeLevel{

    int data;
    NodeLevel left;
    NodeLevel right;

    NodeLevel(int data){
        this.data=data;
        left = null;
        right = null;
    }
}

public class LevelOfNode {

   static int getLevel(NodeLevel node , int target , int level){
        if(node == null){
            return -1;
        }
        if(node.data ==  target){
            return level;
        }

        int left = getLevel(node.left,target,level + 1);
        if(left != -1){
            return left;
        }
        return getLevel(node.right,target,level + 1);
    }

    public static void main(String[] args) {

        NodeLevel root = new NodeLevel(1);
        root.left = new NodeLevel(2);
        root.right = new NodeLevel(3);
        root.left.left = new NodeLevel(4);
        root.left.right = new NodeLevel(5);
        System.out.println(getLevel(root,4,1));
    }
}
