package co1_trees;

import model.Medicine;

public class BSTMedicine {

    // Node Class
    class Node {

        Medicine medicine;
        Node left;
        Node right;

        public Node(Medicine medicine) {

            this.medicine = medicine;
            left = null;
            right = null;
        }
    }

    private Node root;

    // Insert Medicine
    public void insert(Medicine medicine) {

        root = insertNode(root, medicine);
    }

    private Node insertNode(Node root,
                            Medicine medicine) {

        if (root == null) {

            root = new Node(medicine);
            return root;
        }

        if (medicine.getMedicineId()
                < root.medicine.getMedicineId()) {

            root.left =
                    insertNode(
                            root.left,
                            medicine);
        }
        else {

            root.right =
                    insertNode(
                            root.right,
                            medicine);
        }

        return root;
    }

    // Search Medicine
    public void searchMedicine(int id) {

        Node result =
                search(root, id);

        if (result != null) {

            System.out.println(
                    "\nMedicine Found:");

            result.medicine
                    .displayMedicine();
        }
        else {

            System.out.println(
                    "\nMedicine Not Found");
        }
    }

    private Node search(Node root,
                        int id) {

        if (root == null
                || root.medicine
                .getMedicineId() == id) {

            return root;
        }

        if (id <
                root.medicine
                        .getMedicineId()) {

            return search(
                    root.left,
                    id);
        }

        return search(
                root.right,
                id);
    }

    // Inorder Traversal
    public void displayMedicines() {

        System.out.println(
                "\nMedicine Catalog:");

        inorder(root);
    }

    private void inorder(Node root) {

        if (root != null) {

            inorder(root.left);

            root.medicine
                    .displayMedicine();

            inorder(root.right);
        }
    }
}