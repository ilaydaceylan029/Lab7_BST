package ceng201.lab7;

public class BST {
    Node root;

    public BST() {
        root = null;
    }

    // INSERT
    public void insert(int key) {
        root = insertRec(root, key);
    }

    private Node insertRec(Node node, int key) {
        if (node == null) return new Node(key);

        if (key < node.key) node.left = insertRec(node.left, key);
        else if (key > node.key) node.right = insertRec(node.right, key);
        // equal keys ignored (optional)
        return node;
    }

    // SEARCH
    public boolean search(int key) {
        return searchRec(root, key) != null;
    }

    private Node searchRec(Node node, int key) {
        if (node == null || node.key == key) return node;
        if (key < node.key) return searchRec(node.left, key);
        return searchRec(node.right, key);
    }

    // REMOVE
    public void remove(int key) {
        root = removeRec(root, key);
    }

    private Node removeRec(Node node, int key) {
        if (node == null) return null;

        if (key < node.key) {
            node.left = removeRec(node.left, key);
        } else if (key > node.key) {
            node.right = removeRec(node.right, key);
        } else {
            // Case 1-2: 0 or 1 child
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            // Case 3: 2 children -> replace with inorder successor (min of right)
            Node successor = minNode(node.right);
            node.key = successor.key;
            node.right = removeRec(node.right, successor.key);
        }
        return node;
    }

    private Node minNode(Node node) {
        Node cur = node;
        while (cur.left != null) cur = cur.left;
        return cur;
    }

    // TRAVERSALS
    public void preorder() {
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node node) {
        if (node == null) return;
        System.out.print(node.key + " ");
        preorderRec(node.left);
        preorderRec(node.right);
    }

    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node node) {
        if (node == null) return;
        inorderRec(node.left);
        System.out.print(node.key + " ");
        inorderRec(node.right);
    }

    public void postorder() {
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node node) {
        if (node == null) return;
        postorderRec(node.left);
        postorderRec(node.right);
        System.out.print(node.key + " ");
    }
}
