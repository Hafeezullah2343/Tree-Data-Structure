class ArrayBinaryTree {

    int[] tree;
    int size;

    ArrayBinaryTree(int capacity) {
        tree = new int[capacity];
        size = 0;
    }

    void insert(int value) {
        if (size == tree.length) {
            System.out.println("Tree is full");
            return;
        }
        tree[size] = value;
        size++;
    }

    int getLeft(int i) {
        if (2 * i + 1 >= size) return -1;
        return tree[2 * i + 1];
    }

    // Get Right Child
    int getRight(int i) {
        if (2 * i + 2 >= size) return -1;
        return tree[2 * i + 2];
    }

    int getParent(int i) {
        if (i == 0) return -1;
        return tree[(i - 1) / 2];
    }

    void inorder(int i) {
        if (i >= size) return;

        inorder(2 * i + 1);
        System.out.print(tree[i] + " ");
        inorder(2 * i + 2);
    }

    // Preorder Traversal
    void preorder(int i) {
        if (i >= size) return;

        System.out.print(tree[i] + " ");
        preorder(2 * i + 1);
        preorder(2 * i + 2);
    }

    void postorder(int i) {
        if (i >= size) return;

        postorder(2 * i + 1);
        postorder(2 * i + 2);
        System.out.print(tree[i] + " ");
    }

    // Display Array
    void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(tree[i] + " ");
        }
        System.out.println();
    }

    // Main Method
    public static void main(String[] args) {

        ArrayBinaryTree bt = new ArrayBinaryTree(10);

        // Insert nodes
        bt.insert(10);
        bt.insert(20);
        bt.insert(30);
        bt.insert(40);
        bt.insert(50);
        bt.insert(60);

        System.out.print("Array: ");
        bt.display();

        System.out.println("Left child of index 1: " + bt.getLeft(1));
        System.out.println("Right child of index 1: " + bt.getRight(1));
        System.out.println("Parent of index 4: " + bt.getParent(4));

        System.out.print("Inorder: ");
        bt.inorder(0);

        System.out.print("\nPreorder: ");
        bt.preorder(0);

        System.out.print("\nPostorder: ");
        bt.postorder(0);
    }
}