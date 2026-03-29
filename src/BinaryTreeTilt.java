import java.util.ArrayList;

class TiltNode{
    int tilt;
    TiltNode left;
    TiltNode right;

    TiltNode(int tilt){
        this.tilt=tilt;
        left=null;
        right=null;
    }
}

public class BinaryTreeTilt {

    int totalTilt;
    public  int findTilt(TiltNode root){
        tiltLeft(root);
        return totalTilt;
    }

    public  int tiltLeft(TiltNode root){
        if(root==null){
            return 0;
        }
        int left=tiltLeft(root.left);
        int right=tiltLeft(root.right);
        int tilt=Math.abs(left-right);
        totalTilt = totalTilt+ tilt;
        return root.tilt +  left + right;
    }

    public static void main(String[] args) {

    }
}
