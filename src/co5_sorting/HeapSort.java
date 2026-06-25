package co5_sorting;

import java.util.ArrayList;
import model.Medicine;

public class HeapSort {

    public void sort(ArrayList<Medicine> list) {

        int n = list.size();

        // Build Max Heap
        for (int i = n / 2 - 1; i >= 0; i--) {

            heapify(list, n, i);
        }

        // Extract Elements
        for (int i = n - 1; i > 0; i--) {

            Medicine temp = list.get(0);
            list.set(0, list.get(i));
            list.set(i, temp);

            heapify(list, i, 0);
        }
    }

    private void heapify(ArrayList<Medicine> list,
                         int n,
                         int i) {

        int largest = i;

        int left = 2 * i + 1;

        int right = 2 * i + 2;

        if (left < n &&
                list.get(left).getMedicineId() >
                        list.get(largest).getMedicineId()) {

            largest = left;
        }

        if (right < n &&
                list.get(right).getMedicineId() >
                        list.get(largest).getMedicineId()) {

            largest = right;
        }

        if (largest != i) {

            Medicine temp = list.get(i);

            list.set(i, list.get(largest));

            list.set(largest, temp);

            heapify(list, n, largest);
        }
    }

    public void display(ArrayList<Medicine> list) {

        System.out.println("\nHeap Sort Result\n");

        for (Medicine medicine : list) {

            medicine.displayMedicine();
        }
    }
}