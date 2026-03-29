class BalanceNode{

    int data;
    BalanceNode left;
    BalanceNode right;

    BalanceNode(int data){
        this.data = data;
        left = right = null;
    }
}

public class BalanceTree {

    public boolean isBalance(BalanceNode root){
        return checkHieght(root) != -1;
    }
    public int checkHieght(BalanceNode root){

        if(root == null){
            return 0;
        }
        int left =  checkHieght(root.left);
        if(left == -1){
            return -1;
        }
        int right = checkHieght(root.right);
        if(right == -1){
            return -1;
        }
        if(Math.abs(left - right) > 1){
            return -1;
        }
        return Math.max(left , right)+1;
    }

    public static void main(String[] args) {

    }
}
