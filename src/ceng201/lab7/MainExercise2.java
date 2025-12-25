package ceng201.lab7;

import java.util.Scanner;

public class MainExercise2 {
    public static void main(String[] args) {

        BST tree = new BST();

        int[] data = {50, 30, 70, 20, 40, 60, 80, 35, 45, 65};

        // (A) Build BST
        for (int v : data) tree.insert(v);

        System.out.println("BST (Inorder) after initial insert:");
        tree.inorder(); // sorted output

        // (B) Insert a data entered from the user
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter a number to insert into the BST: ");
        int userNum = sc.nextInt();

        tree.insert(userNum);
        System.out.println("BST (Inorder) after inserting " + userNum + ":");
        tree.inorder();

        // (C) Search 45
        System.out.println("\nSearch 45: " + (tree.search(45) ? "FOUND" : "NOT FOUND"));

        // (D) Delete node 30 (two children)
        tree.remove(30);
        System.out.println("\nBST (Inorder) after deleting 30:");
        tree.inorder();

        // İstersen kontrol için preorder da bas:
        System.out.println("BST (Preorder) after deleting 30:");
        tree.preorder();
    }
}
