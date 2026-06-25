package co2_multiwaytrees;

import model.Medicine;

public class BTreeMedicine {

    private static final int T = 3;

    class Node {

        int n;
        Medicine[] keys;
        Node[] child;
        boolean leaf;

        Node(boolean leaf) {

            this.leaf = leaf;
            this.keys = new Medicine[2 * T - 1];
            this.child = new Node[2 * T];
            this.n = 0;
        }
    }

    private Node root;

    public BTreeMedicine() {

        root = new Node(true);
    }

    // ---------------- SEARCH ----------------

    public Medicine search(int id) {

        return search(root, id);
    }

    private Medicine search(Node node,
                            int id) {

        int i = 0;

        while (i < node.n &&
                id > node.keys[i].getMedicineId()) {

            i++;
        }

        if (i < node.n &&
                node.keys[i].getMedicineId() == id) {

            return node.keys[i];
        }

        if (node.leaf)
            return null;

        return search(node.child[i], id);
    }

    // ---------------- INSERT ----------------

    public void insert(Medicine medicine) {

        Node r = root;

        if (r.n == 2 * T - 1) {

            Node s = new Node(false);

            root = s;

            s.child[0] = r;

            splitChild(s, 0, r);

            insertNonFull(s, medicine);
        }

        else {

            insertNonFull(r, medicine);
        }
    }
    
    private void insertNonFull(Node node,
            Medicine medicine) {

int i = node.n - 1;

if (node.leaf) {

while (i >= 0 &&
 medicine.getMedicineId()
         < node.keys[i].getMedicineId()) {

node.keys[i + 1] = node.keys[i];

i--;
}

node.keys[i + 1] = medicine;

node.n++;
}

else {

while (i >= 0 &&
 medicine.getMedicineId()
         < node.keys[i].getMedicineId()) {

i--;
}

i++;

if (node.child[i].n == 2 * T - 1) {

splitChild(node,
     i,
     node.child[i]);

if (medicine.getMedicineId()
     > node.keys[i].getMedicineId()) {

 i++;
}
}

insertNonFull(node.child[i],
 medicine);
}
}
    
    private void splitChild(Node parent,
            int index,
            Node fullNode) {

Node newNode =
new Node(fullNode.leaf);

newNode.n = T - 1;

for (int j = 0; j < T - 1; j++) {

newNode.keys[j] =
    fullNode.keys[j + T];
}

if (!fullNode.leaf) {

for (int j = 0; j < T; j++) {

newNode.child[j] =
        fullNode.child[j + T];
}
}

fullNode.n = T - 1;

for (int j = parent.n;
j >= index + 1;
j--) {

parent.child[j + 1] =
    parent.child[j];
}

parent.child[index + 1] =
newNode;

for (int j = parent.n - 1;
j >= index;
j--) {

parent.keys[j + 1] =
    parent.keys[j];
}

parent.keys[index] =
fullNode.keys[T - 1];

parent.n++;
}
    
    public void display() {

        display(root);
    }

    private void display(Node node) {

        int i;

        for (i = 0; i < node.n; i++) {

            if (!node.leaf)
                display(node.child[i]);

            node.keys[i].displayMedicine();
        }

        if (!node.leaf)
            display(node.child[i]);
    }
}