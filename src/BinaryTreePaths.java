import java.util.ArrayList;
import java.util.List;

class PathNode{

    int val;
    PathNode left;
    PathNode right;

    PathNode(int val){
        this.val = val;
         left = null;
         right = null;
    }
}

public class BinaryTreePaths {

    public List<String> binaryTreePaths(PathNode root) {
        List<String> result = new ArrayList<>();
         findPaths(root , "",result);
         return result;
    }

    public void findPaths(PathNode root , String path , List<String> paths){
        if (root == null) return;
        if(path.isEmpty()){
            path = String.valueOf(root.val);
        }else {
            path = path + "->" + root.val;
        }
        if(root.left == null && root.right == null){
            paths.add(path);
        }
        findPaths(root.left,path,paths);
        findPaths(root.right,path,paths);
    }

    public static void inOrdered(PathNode root){
        if(root == null) return;
        inOrdered(root.left);
        System.out.print(root.val + " ");
        inOrdered(root.right);
    }

    public static void main(String[] args) {

        PathNode root = new PathNode(1);
        root.left = new PathNode(2);
        root.right = new PathNode(3);
        root.left.left = new PathNode(4);
        root.left.right = new PathNode(5);

        BinaryTreePaths btp = new BinaryTreePaths();
        List<String> result = btp.binaryTreePaths(root);
        System.out.println(result);
    }
}
