package co2_multiwaytrees;

import java.util.ArrayList;
import java.util.Collections;

public class BPlusTreeExpiry {

    private ArrayList<Integer> expiryData;

    public BPlusTreeExpiry() {

        expiryData =
                new ArrayList<>();
    }

    // Insert Expiry ID
    public void insert(int expiryId) {

        expiryData.add(expiryId);

        Collections.sort(
                expiryData);
    }

    // Display
    public void displayData() {

        System.out.print(
                "\nB+ Tree Expiry IDs: ");

        for (int id : expiryData) {

            System.out.print(
                    id + " ");
        }

        System.out.println();
    }

    // Range Query
    public void rangeSearch(
            int start,
            int end) {

        System.out.print(
                "\nExpiry IDs between "
                        + start
                        + " and "
                        + end
                        + ": ");

        for (int id :
                expiryData) {

            if (id >= start
                    && id <= end) {

                System.out.print(
                        id + " ");
            }
        }

        System.out.println();
    }
}