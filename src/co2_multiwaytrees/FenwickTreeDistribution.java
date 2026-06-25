package co2_multiwaytrees;

public class FenwickTreeDistribution {

    private int[] tree;
    private int size;

    public FenwickTreeDistribution(
            int size) {

        this.size = size;

        tree =
                new int[size + 1];
    }

    // Update Distribution
    public void update(
            int index,
            int value) {

        while (index <= size) {

            tree[index] += value;

            index +=
                    index & (-index);
        }
    }

    // Prefix Sum
    public int getPrefixSum(
            int index) {

        int sum = 0;

        while (index > 0) {

            sum += tree[index];

            index -=
                    index & (-index);
        }

        return sum;
    }

    // Range Sum
    public int getDistribution(
            int left,
            int right) {

        return getPrefixSum(right)
                - getPrefixSum(left - 1);
    }
}