import java.util.*;

class PrintNode {
    int data;
    PrintNode left;
    PrintNode right;
}
class PrintBinaryTree {

    public List<List<String>> printTree(PrintNode root) {
        int height = getHeight(root);
        int width = (int) Math.pow(2, height) - 1;
        List<List<String>> res = new ArrayList<>();

        for (int i = 0; i < height; i++) {
            List<String> row = new ArrayList<>();
            for (int j = 0; j < width; j++) {
                row.add("");
            }
            res.add(row);
        }

        fill(res, root, 0, 0, width - 1);
        return res;
    }

    private int getHeight(PrintNode node) {
        if (node == null) return 0;
        return 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }

    private void fill(List<List<String>> res, PrintNode node, int row, int left, int right) {
        if (node == null) return;
        int mid = left + (right - left) / 2;
        res.get(row).set(mid, Integer.toString(node.data));
        fill(res, node.left, row + 1, left, mid - 1);
        fill(res, node.right, row + 1, mid + 1, right);
    }

}