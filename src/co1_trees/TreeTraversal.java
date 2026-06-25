package co1_trees;

public class TreeTraversal {

    class Node {

        int medicineId;
        String medicineName;

        Node left;
        Node right;

        public Node(int medicineId,
                    String medicineName) {

            this.medicineId =
                    medicineId;

            this.medicineName =
                    medicineName;
        }
    }

    private Node root;

    // Insert
    public void insert(int medicineId,
                       String medicineName) {

        root = insertNode(
                root,
                medicineId,
                medicineName);
    }

    private Node insertNode(Node root,
                            int medicineId,
                            String medicineName) {

        if (root == null) {

            return new Node(
                    medicineId,
                    medicineName);
        }

        if (medicineId
                < root.medicineId) {

            root.left =
                    insertNode(
                            root.left,
                            medicineId,
                            medicineName);
        }

        else {

            root.right =
                    insertNode(
                            root.right,
                            medicineId,
                            medicineName);
        }

        return root;
    }

    // Inorder
    public void inorderTraversal() {

        System.out.print(
                "\nInorder Traversal: ");

        inorder(root);

        System.out.println();
    }

    private void inorder(Node node) {

        if (node != null) {

            inorder(node.left);

            System.out.print(
                    node.medicineId + " ");

            inorder(node.right);
        }
    }

    // Preorder
    public void preorderTraversal() {

        System.out.print(
                "\nPreorder Traversal: ");

        preorder(root);

        System.out.println();
    }

    private void preorder(Node node) {

        if (node != null) {

            System.out.print(
                    node.medicineId + " ");

            preorder(node.left);

            preorder(node.right);
        }
    }

    // Postorder
    public void postorderTraversal() {

        System.out.print(
                "\nPostorder Traversal: ");

        postorder(root);

        System.out.println();
    }

    private void postorder(Node node) {

        if (node != null) {

            postorder(node.left);

            postorder(node.right);

            System.out.print(
                    node.medicineId + " ");
        }
    }
}