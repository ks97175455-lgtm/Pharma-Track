package co1_trees;

import model.Medicine;

public class AVLMedicine {

    class Node {

        Medicine medicine;
        Node left;
        Node right;
        int height;

        public Node(Medicine medicine) {
            this.medicine = medicine;
            height = 1;
        }
    }

    private Node root;

    // Height
    private int height(Node node) {
        return (node == null) ? 0 : node.height;
    }

    // Maximum
    private int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // Balance Factor
    private int getBalance(Node node) {

        if (node == null)
            return 0;

        return height(node.left)
                - height(node.right);
    }

    // Right Rotation
    private Node rightRotate(Node y) {

        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height =
                max(height(y.left),
                        height(y.right))
                        + 1;

        x.height =
                max(height(x.left),
                        height(x.right))
                        + 1;

        return x;
    }

    // Left Rotation
    private Node leftRotate(Node x) {

        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height =
                max(height(x.left),
                        height(x.right))
                        + 1;

        y.height =
                max(height(y.left),
                        height(y.right))
                        + 1;

        return y;
    }

    // Insert
    public void insert(Medicine medicine) {

        root = insert(root, medicine);
    }

    private Node insert(Node node,
                        Medicine medicine) {

        if (node == null)
            return new Node(medicine);

        if (medicine.getMedicineId()
                < node.medicine.getMedicineId()) {

            node.left =
                    insert(node.left,
                            medicine);
        }

        else if (medicine.getMedicineId()
                > node.medicine.getMedicineId()) {

            node.right =
                    insert(node.right,
                            medicine);
        }

        else
            return node;

        node.height =
                1 +
                        max(height(node.left),
                                height(node.right));

        int balance =
                getBalance(node);

        // LL
        if (balance > 1 &&
                medicine.getMedicineId()
                        < node.left.medicine.getMedicineId())

            return rightRotate(node);

        // RR
        if (balance < -1 &&
                medicine.getMedicineId()
                        > node.right.medicine.getMedicineId())

            return leftRotate(node);

        // LR
        if (balance > 1 &&
                medicine.getMedicineId()
                        > node.left.medicine.getMedicineId()) {

            node.left =
                    leftRotate(node.left);

            return rightRotate(node);
        }

        // RL
        if (balance < -1 &&
                medicine.getMedicineId()
                        < node.right.medicine.getMedicineId()) {

            node.right =
                    rightRotate(node.right);

            return leftRotate(node);
        }

        return node;
    }

    // Search
    public void searchMedicine(int id) {

        Node result =
                search(root, id);

        if (result != null) {

            System.out.println(
                    "\nMedicine Found");

            result.medicine.displayMedicine();
        }

        else {

            System.out.println(
                    "\nMedicine Not Found");
        }
    }

    private Node search(Node root,
                        int id) {

        if (root == null ||
                root.medicine.getMedicineId() == id)

            return root;

        if (id <
                root.medicine.getMedicineId())

            return search(root.left,
                    id);

        return search(root.right,
                id);
    }

    // Display
    public void displayMedicines() {

        System.out.println(
                "\nAVL Medicine Catalog");

        inorder(root);
    }

    private void inorder(Node root) {

        if (root != null) {

            inorder(root.left);

            root.medicine.displayMedicine();

            inorder(root.right);
        }
    }
}