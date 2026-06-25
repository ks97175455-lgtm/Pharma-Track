package co2_multiwaytrees;

public class SegmentTreeDemand {

    private int[] tree;
    private int size;

    public SegmentTreeDemand(int[] demand) {

        size = demand.length;

        tree =
                new int[2 * size];

        buildTree(demand);
    }

    // Build Tree
    private void buildTree(
            int[] demand) {

        for (int i = 0;
             i < size;
             i++) {

            tree[size + i] =
                    demand[i];
        }

        for (int i = size - 1;
             i > 0;
             i--) {

            tree[i] =
                    tree[2 * i]
                    + tree[2 * i + 1];
        }
    }

    // Range Sum Query
    public int getDemand(
            int left,
            int right) {

        left += size;
        right += size;

        int sum = 0;

        while (left <= right) {

            if (left % 2 == 1) {

                sum += tree[left];
                left++;
            }

            if (right % 2 == 0) {

                sum += tree[right];
                right--;
            }

            left /= 2;
            right /= 2;
        }

        return sum;
    }
}