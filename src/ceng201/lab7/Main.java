package ceng201.lab7;

public class Main {
    public static void main(String[] args) {
        BST bst = new BST();

        // Örnek ekleme (istersen slayttaki değerlere göre değiştir)
        int[] values = {15, 6, 4, 5, 7, 23, 71, 50};
        for (int v : values) bst.insert(v);

        System.out.println("--- TRAVERSALS ---");
        System.out.print("Preorder : "); bst.preorder();
        System.out.print("Inorder  : "); bst.inorder();
        System.out.print("Postorder: "); bst.postorder();

        System.out.println("\n--- SEARCH ---");
        System.out.println("Search 23 (Expected: true) : " + bst.search(23));
        System.out.println("Search 99 (Expected: false): " + bst.search(99));

        System.out.println("\n--- REMOVE ---");
        bst.remove(23);
        System.out.println("After removing 23:");
        System.out.print("Inorder  : "); bst.inorder();
    }
}
