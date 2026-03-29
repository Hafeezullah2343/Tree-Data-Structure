class MaxNode {
    int val;
    MaxNode left, right;

    MaxNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class MaxBinaryTree {


        public MaxNode constructMaximumBinaryTree(int[] nums) {
            return buildTree(nums, 0, nums.length - 1);
        }

        private MaxNode buildTree(int[] arr, int start, int end) {
            if (start > end) return null;
            int maxIndex = findMax(arr, start, end);
            MaxNode node = new MaxNode(arr[maxIndex]);
            node.left = buildTree(arr, start, maxIndex - 1);
            node.right = buildTree(arr, maxIndex + 1, end);
            return node;
        }

        private int findMax(int[] arr, int start, int end) {
            int maxIndex = start;
            for (int i = start + 1; i <= end; i++) {
                if (arr[i] > arr[maxIndex]) maxIndex = i;
            }
            return maxIndex;
        }


    public void printPreorder(MaxNode root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        printPreorder(root.left);
        printPreorder(root.right);
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 1, 6, 0, 5};

        MaxBinaryTree obj = new MaxBinaryTree();
        MaxNode root = obj.constructMaximumBinaryTree(nums);
        System.out.println("Preorder traversal of Maximum Binary Tree:");
        obj.printPreorder(root);
    }
}